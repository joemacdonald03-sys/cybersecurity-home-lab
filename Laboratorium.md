# Laboratorium · Episode One source notes

## Chapter 14 — What a note contains

The current API stores a generated ID and a title. The narration mentions additional content, but neither the request record nor the database table defines a body field. For a future recording, use “You provide a title. PostgreSQL assigns the note an ID.”

A sample request body for POST /notes is `{"title":"Review VM snapshots"}`. A successful response has no body. Use GET /notes to see the assigned ID.

| Request | Behavior in NoteController |
| --- | --- |
| GET /notes | Lists IDs and titles in ascending ID order |
| POST /notes | Inserts a title and returns 201 |
| PUT /notes/{id} | Changes the title and returns 204, or 404 for a missing ID |
| DELETE /notes/{id} | Deletes one row and returns 204, or 404 for a missing ID |

Create and update reject missing, blank or over-200-character titles with 400. The Java 21 Spring Boot controller passes values to JDBC using SQL parameters. The schema requires a non-null title.

## Chapter 15 — Which service is reachable?

Compose waits for the PostgreSQL 16 health check before starting the app. A volume holds database data. Only the app publishes host ports. The earlier loopback test remains useful history, but the reviewed configuration also specifies a LAN binding. Check that the host owns the configured address before assuming the API can start or accept LAN traffic.

These findings come from pom.xml, NoteController.java, schema.sql and compose.yaml. They describe source behavior. No services were started or tested.

See [the lab field guide](Lab-operations.md) for the VM baseline, network troubleshooting and a repeatable API check.

## Build and run in a disposable lab

The Maven stage packages the Java 21 application. A separate runtime stage launches the JAR under a non-root identity. The build skips tests. Verify behavior separately.

1. Review host bindings and supply local development settings outside source control. Use synthetic records and an isolated database volume.
2. From the application directory, use `docker compose up --build`. Check `docker compose ps` for database health and app status. If startup fails, review the two service logs separately.
3. Set the Postman environment to the approved test endpoint. The full collection includes list, create, update and delete. The smaller local collection omits delete. Use the [test sequence](Lab-operations.md#repeatable-application-check) and retain only sanitized results.
4. Stop the stack with `docker compose down`. Retain the volume for a persistence check. Confirm a synthetic record survives restart before drawing conclusions about durable storage.

### Exposure and identity exercises

Compare the intended client boundary with the published application ports. Database access should stay inside the Compose network. Document whether the test instance enforces the intended identity policy for reads and writes before using real data. Input validation and parameterized SQL address different concerns from access control.

## Other lab tools

A separate Windows launcher checks local model-service readiness. A connection monitor displays current sessions and relies on a configured launcher path. Verify the path independently when moving the scripts. The model service is separate from the Notes API and the Ubuntu guest.
