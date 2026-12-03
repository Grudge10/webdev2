# WEBDEV2 Week 18 Final Submission (Finals)

**Student Name:** Jan Liam E. Arias  
**Student ID:** 2510499  
**Contribution Declaration:** Sole individual author of backend, frontend, MySQL integration, tests, and documentation.  
**WEBDEV2 Repository:** https://github.com/Grudge10/webdev2  
**Final Branch:** `finals` (application root `/`)  
**Related INFOMAN1 Release Folder:** https://github.com/Grudge10/infoman1 (`week18/` and `week18/release/`)  
**Date Submitted:** 2026-11-22  

## Walkthrough Recording (To Be Filled After Screen Recording)

- **Unlisted YouTube Video URL:** `<PENDING_UNLISTED_YOUTUBE_URL>`
- **Signed-Out Playback Verified:** `<PENDING_PRIVATE_WINDOW_CHECK>`

| Timestamp | Section Covered | Linked Files / Screens |
|---|---|---|
| `<00:00>` | Project identity, Vet Clinic problem, branch `finals`, local topology | `docs/week18/setup.md`, `docs/week18/submission.md` |
| `<01:30>` | Request architecture trace (`app.js` -> Controller/DTO -> Service -> Repository -> MySQL) | `docs/week18/architecture.png`, `app.js`, `PetController.java`, `PetService.java` |
| `<03:30>` | Authenticated CRUD (`Owner` + `Pet`), relationship dropdown, filter/pagination, reload persistence | `http://localhost:8080/`, `index.html`, `OwnerController.java` |
| `<05:30>` | Negative cases (`400`/`404`/`409`), login/logout, `READER` `403`, CSRF missing-token `403`, direct `curl` | `SecurityConfig.java`, `AuthController.java`, `docs/week15/evidence/security_curl_output.txt` |
| `<07:30>` | Atomic booking (`veterinarian.available_slots` + `appointment`) commit & forced post-write rollback | `AppointmentService.java`, `VeterinarianRepository.java` |
| `<09:00>` | `./mvnw clean verify` (`18/18`), defect diagnosis, packaged JAR startup, and individual defense | `docs/week16/defects.md`, `docs/week18/evidence/final_verify_output.txt` |

## Key Documentation References

- [Setup & Deployment Guide](setup.md)
- [API Contract](../../API.md)
- [User Guide](../week17/user_guide.md)
- [Final Technical Defense Notes](lecture.md)
- [Final Test Report](test_report.md)
- [Release-Readiness Audit (Ongoing Assessment 6)](readiness.md)
