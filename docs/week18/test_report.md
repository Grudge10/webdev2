# WEBDEV2 Week 18 Final Test Report (Finals)

**Tested Branch:** `finals`  
**Build & Test Command (set `JAVA_HOME` if JDK 17+ is not default):**
```bash
DB_USERNAME=vetclinic_app DB_PASSWORD='<LOCAL_APP_PASSWORD>' ./mvnw clean verify
```
**Database Target (`test` profile):** MySQL `8.4.13` disposable `vetclinic_f4_test` as `vetclinic_app@localhost` (`ddl-auto=validate`)  
**Execution Date:** 2026-11-28  

| Test Suite | Tests Run | Failures | Errors | Skipped | Focus |
|---|---|---|---|---|---|
| `Webdev2ApplicationTests` | 3 | 0 | 0 | 0 | Pet & Owner CRUD, `409` delete guard, booking commit/rollback, unowned pet restart preservation |
| `ClinicServiceUnitTests` | 4 | 0 | 0 | 0 | Mocked delete conflicts, 0-slot vet, duplicate date, sort guard |
| `Week15SecurityTests` | 1 | 0 | 0 | 0 | Anonymous `401`, wrong pass `401`, `READER` `403`, missing CSRF `403`, `MANAGER` CRUD, logout `401` |
| `Week16MysqlTransactionTests` | 2 | 0 | 0 | 0 | Non-`@Transactional` MySQL commit and post-first-write rollback |
| `Week16ApiSecurityTests` | 8 | 0 | 0 | 0 | `/api/health`, `401`/`403`/`400` (invalid sort & non-numeric ID)/`404`/`409`, valid `MANAGER` CRUD |
| **Total** | **18** | **0** | **0** | **0** | **Packaged `target/webdev2-0.0.1-SNAPSHOT.jar` (`BUILD SUCCESS`)** |

See raw output in [evidence/final_verify_output.txt](evidence/final_verify_output.txt) and prior browser/restore UAT logs in [Week 16 UAT](../week16/test_matrix.md) and [Week 17 UAT](../week17/uat.md).

## Remaining Limitations

Can only be deployed locally on a single host (http://localhost:8080) at present. Requires an HTTPS proxy with `COOKIE_SECURE=true` for public hosting; `COOKIE_SECURE=false` is required for local HTTP-only hosting. Initial staff accounts are manually created from `APP_SEED_*` environment variables. A harmless warning is currently raised from missing `classpath:/templates/` as `spring-boot-starter-thymeleaf` has not been removed from `pom.xml` even though `static/index.html` is used.
