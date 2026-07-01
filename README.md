# QAGenie Backend

Single Spring Boot 3.3 / Java 21 application, backing the QAGenie test-automation
onboarding platform. One deployable, packages split by feature so each domain
stays isolated and easy to later extract into its own service if needed.

## Package layout

```
com.qagenie.backend
├── common/exception      shared ApiError, GlobalExceptionHandler, exceptions
├── user/                 accounts that onboard applications
├── application/          onboarded Applications, uploaded specs (swagger/DOM), parsed Endpoints
├── scenario/              FeatureFiles + Scenarios (+ fields/validations) — the core linking table
├── testdata/              Datasets + DatasetRecords used to drive Scenario Outline Examples
├── flow/                  TestFlows, chained FlowSteps, field mappings between steps
└── execution/             TestSuites, Executions, ExecutionSteps (run results)
```

Each package follows the same internal shape: `entity/ repository/ dto/ service/ controller/`.

Cross-package calls (e.g. `scenario` reading an `Endpoint` to generate Gherkin) go straight
through the target package's repository/service — no HTTP hop, since everything runs in one JVM.
If a package is ever split out into its own microservice, replace that direct call with a
REST client and drop the corresponding foreign key in the migration.

## Database

Single Oracle schema, versioned with Flyway (`src/main/resources/db/migration/V1__init.sql`).
All cross-domain relationships (e.g. `scenarios.endpoint_id → endpoints`) are real foreign keys,
since everything lives in one database now.

## Running locally

```bash
# 1. Start Oracle + the app together
docker compose up --build

# The app comes up on http://localhost:8080
# Swagger UI: http://localhost:8080/swagger-ui.html
```

Or run against your own Oracle instance:

```bash
export DB_HOST=localhost DB_PORT=1521 DB_SERVICE=FREEPDB1 DB_USER=qagenie DB_PASSWORD=change_me
mvn spring-boot:run
```

## Typical flow through the API

1. `POST /api/users` — create an account
2. `POST /api/applications` — onboard an application
3. `POST /api/specs` (multipart) — upload a swagger/DOM file for that application
4. `POST /api/endpoints` — parsed endpoints (in a real system, a background parser
   would read the uploaded spec and populate these automatically)
5. `POST /api/feature-files` — create a `.feature` file container for the app
6. `POST /api/scenarios` — create a scenario, linked to that feature file (+ optional endpoint/dataset, fields, validations)
7. `POST /api/scenarios/{id}/generate-gherkin` — render the Gherkin block for the scenario
8. `POST /api/datasets` and `POST /api/datasets/{id}/records` — add data-driven records
9. `POST /api/flows` + `POST /api/flows/{flowId}/steps` — chain scenarios into a multi-step flow
10. `POST /api/suites` — group scenarios for batch execution
11. `POST /api/executions` → `POST /api/executions/{id}/steps` (repeat) → `POST /api/executions/{id}/finish`

## Notes / things to harden before production

- `UserService` stores `password` as-is — wire in `BCryptPasswordEncoder` and real auth (Spring Security + JWT).
- `AppSpecService` stores uploaded files on local disk (`/tmp/qagenie-specs`) — swap for S3/GCS/Blob storage.
- No authentication/authorization is enforced on any endpoint yet.
- Spec parsing (`app_specs.parse_status`) is manual (`mark-parsed` / `mark-failed`) — hook up an
  actual swagger/DOM parser that populates `endpoints` automatically.
