# WEBDEV2 Week 18 Release-Readiness Audit (Ongoing Assessment 6)

*Note: This document records Ongoing Assessment 6 (release-readiness and documentation verification), separate from the final exam rubric.*

## 1. Contributor & Ownership Declaration

- **Sole Contributor:** Jan Liam E. Arias (`2510499`, Git author `Jan Liam Arias <100700937+Grudge10@users.noreply.github.com>`)
- **Repository & Branches Verified:**
  - `webdev2`: cumulative frozen milestone branches `week13`, `week14`, `week15`, `week16`, `week17`, and `finals` (`/` root).
  - `infoman1`: `week13/`–`week18/` (`week18/release/` matches `webdev2` JPA entities under `ddl-auto=validate`).

## 2. Requirement-to-Document and Video Timestamp Map

| Requirement | Code / Database Artifact | Document / Evidence | Video Timestamp |
|---|---|---|---|
| Domain schema, 3NF, keys, `CHECK` constraints | `infoman1/week18/release/01_schema.sql`, `02_seed.sql` | `infoman1/week13/lecture.md`, `infoman1/week16/evidence/verification_output.txt` | `<PENDING_TIMESTAMP>` |
| Joined report view & `ON` vs `WHERE` analysis | `pet_appointment_report` (`03_views.sql`) | `infoman1/week13/views.sql`, `infoman1/week16/verification.sql` | `<PENDING_TIMESTAMP>` |
| Two-resource browser CRUD + relationship selectors | `PetController`, `OwnerController`, `app.js` | `docs/week14/checkpoint.md`, `API.md` | `<PENDING_TIMESTAMP>` |
| Atomic booking workflow, rollback & savepoint | `AppointmentService.bookAppointment`, `infoman1/week14/transactions.sql` | `Week16MysqlTransactionTests.java`, `infoman1/week14/evidence/` | `<PENDING_TIMESTAMP>` |
| `BCrypt` login, CSRF rotation, `READER`/`MANAGER` & DB privileges | `SecurityConfig`, `AuthController`, `04_access_control.sql` | `docs/week15/security_tests.md`, `infoman1/week15/evidence/` | `<PENDING_TIMESTAMP>` |
| Clean packaged build, backup/restore & restart persistence | `target/webdev2-0.0.1-SNAPSHOT.jar`, `infoman1/week18/release/backup.sql` | `docs/week18/setup.md`, `docs/week17/uat.md`, `infoman1/week17/restore_report.md` | `<PENDING_TIMESTAMP>` |

## 3. Readiness & Video Playback Checklist

- [x] `application.properties` and `application-example.properties` use placeholders only; no `.env`, DB passwords, or session cookies committed
- [x] `./mvnw clean verify` passed `18/18` (`0` failures, `0` skipped) on `finals`
- [x] Setup guide, API guide, user guide, and restore steps verified end-to-end
- [ ] Screen walkthrough recorded & uploaded to YouTube as **Unlisted** (`<PENDING_UNLISTED_YOUTUBE_URL>`)
- [ ] Playback, audio clarity, and code readability verified in a signed-out/private browser window (`<PENDING_CHECK>`)

## 4. Known Limitations

Can only be deployed locally on a single host (http://localhost:8080) at present. Requires an HTTPS proxy with `COOKIE_SECURE=true` for public hosting; `COOKIE_SECURE=false` is required for local HTTP-only hosting. Initial staff accounts are manually created from `APP_SEED_*` environment variables. A harmless warning is currently raised from missing `classpath:/templates/` as `spring-boot-starter-thymeleaf` has not been removed from `pom.xml` even though `static/index.html` is used.
