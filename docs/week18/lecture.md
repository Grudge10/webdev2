# WEBDEV2 Week 18 Final Architecture & Technical Defense Notes

**Name:** Jan Liam E. Arias  
**Student ID:** 2510499  
**Branch:** `finals`  

## 1. Full-Stack Architecture and Request Contract

![Vet Clinic Full-Stack Architecture](architecture.png)

Request Handling/Flow (GET/PUT/POST): A request is sent when a form in `src/main/resources/static/app.js` is submitted. The `request()` function is called, adding the `X-CSRF-TOKEN` header from browser memory (generated from the `GET /api/auth/csrf` endpoint) and the `HttpOnly` session cookie. The request is passed to Tomcat (through Spring Security's `SecurityFilterChain`), and then to the `@RestController` (`PetController`, `OwnerController`, `AppointmentController`). JSON request bodies are mapped to corresponding Request DTOs (`CreatePetRequest`, `OwnerRequest`, and `BookAppointmentRequest`) via the `@Valid` annotation. Once validated, data is passed to `@Service` classes annotated with `@Transactional`. Data is read/written from JPA entities via `JpaRepository` using bound parameters on MySQL `8.4.13`. The results are mapped to Response DTOs (`PetDTO`, `OwnerDTO`, `AppointmentDTO`).

Semantic HTTP Responses and Error Handling: `201` responses include a `Location` header. `DELETE` requests return a `204 No Content`. `PUT` requests replace all fields in an updatable resource. `PATCH` requests update non-null values. Validation errors, not found, conflicts, and data integrity errors are all caught by `GlobalExceptionHandler` and converted to consistent `ErrorResponse` JSON. Stack trace information is not exposed.

## 2. Authentication, Authorization, CSRF, and Database Identity

Authentication & Hashing: Users can be authenticated by `AuthController` using `AuthenticationManager` and `ClinicUserDetailsService`, verifying hashed passwords with `BCryptPasswordEncoder` (`clinic_account.password_hash`). After authentication, the `SecurityContext` is saved in the `HttpSessionSecurityContextRepository`. On `POST /api/auth/logout`, the session is cleared.

Role Access Control & CSRF Protection: While UI components are hidden for usability, `SecurityConfig` strictly enforces access control between `READER`s and `MANAGER`s at `/api/**` endpoints. CSRF tokens in sessions are regenerated on login (`AuthController.login`). If the request is anonymous or forbidden, a JSON `401`/`403` response is given.

Database Identities: The application connects to MySQL using the limited user `vetclinic_app@localhost`, which only has `SELECT`, `INSERT`, `UPDATE`, and `DELETE` privileges. Schema migrations are owned by `root@localhost` (`infoman1/week18/release/`). Spring Boot is configured with `spring.jpa.hibernate.ddl-auto=validate`.

## 3. Business Rules, Concurrency Control, and Atomic Boundary

Invariants: `veterinarian.available_slots >= 0`. Each appointment reduces a vet's available slots by `1`. No two appointments for the same pet can be made on the same day (`uq_appointment_pet_date`).

Transactions & Concurrent Requests: `AppointmentService.bookAppointment()` is annotated with `@Transactional`. Before checking if a pet exists, checking for duplicate dates, and saving, the method calls `veterinarianRepository.decrementSlotIfAvailable(vetId)`, which performs the SQL query `UPDATE veterinarian SET available_slots = available_slots - 1 WHERE id = :id AND available_slots > 0`. Thus, if any exceptions occur after Write #1, the available slots for the vet in MySQL will be rolled back. The condition `available_slots > 0` in the `WHERE` clause ensures that multiple concurrent requests cannot cause an overbooking.

## 4. Testing, Root-Cause Repair, and Design Tradeoff

Unit Tests: Using Mockito (`ClinicServiceUnitTests`), `4` test cases were used to quickly verify logic without requiring DB locking. Integration tests using `MockMvc` (`8` + `1` test cases) verified filters and CSRF protection. Non-`@Transactional` tests (`2` transaction boundary cases with MySQL and `3` CRUD/seeder tests) verified correct InnoDB commit/rollback in `vetclinic_f4_test`. UAT via browsers verified correct form submission, wrapping at size `375x812`, and persistence upon page reload.

Root Cause Analysis: Clean schema validation in `vetclinic_f4_test` identified leftover `prelim`/`week9` entities (`Task`, `Department`, `Student`, `User`). These had no equivalent table in `infoman1`. Removal of outdated lab files meant that Hibernate `ddl-auto=validate` matched exactly with `infoman1` SQL. Fixes were made in `PetService` for incorrect handling of the `?sort=` query parameter (`500 -> 400` error code), `NoResourceFoundException` (`500 -> 404` error code), hidden styling on `#user-panel`, and stale state on `#pet-detail`.

Trade-off: By hosting vanilla JS directly within the Spring Boot JAR (`API_BASE = ""`), cookie handling for sessions and CSRF was made simpler. This avoided the cost of external hosting. However, deployment of a separate static content CDN could not be done independently until an HTTPS proxy is implemented.
