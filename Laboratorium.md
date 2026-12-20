# NotesApplication · What happens when I hit Send?

[Back to my lab](README.md) · [Troubleshooting](Lab-operations.md)

I’m calling it a notes app, so you’d figure I could type out a whole note. I went back through the Java code and the database table after recording Episode One. Right now I can give it a title. That’s it. PostgreSQL gives it an ID.

## What I can test before starting Docker

The [repository build](NotesApplication/README.md) now includes [three controller tests](NotesApplication/src/test/java/com/mycompany/notesapplication/NoteControllerTest.java). They use a JDBC substitute to check validation, parameter binding and missing records. The earlier source reviews and skipped tests below describe the original Windows project. The WSL launcher still reads that project separately.

## How I’d check one note

In a disposable database, I’d send `POST /notes` with this JSON.

```json
{"title":"Did this survive a restart?"}
```

I’m looking for `201` and an empty response. So where’s the ID? I have to run `GET /notes` and find my title in the list. There’s no separate GET for one note in the code I reviewed.

I’d write down that ID, stop the stack, keep the volume and start the same stack again. Then I’d check for the same ID and title before editing or deleting anything. Otherwise I’m guessing about what actually got saved.

## Episode One, chapter 14 · What the code says

| Request | Behavior in NoteController |
| --- | --- |
| GET /notes | Lists IDs and titles in ascending ID order |
| POST /notes | Inserts a title and returns 201 |
| PUT /notes/{id} | Changes the title and returns 204, or 404 for a missing ID |
| DELETE /notes/{id} | Deletes one row and returns 204, or 404 for a missing ID |

Create and update reject missing, blank or over-200-character titles with 400. The Java 21 Spring Boot controller passes values to JDBC using SQL parameters. The schema requires a non-null title.

## Chapter 15 — Which service is reachable?

Compose waits for the PostgreSQL 16 health check before starting the app. A volume holds database data. Only the app publishes host ports. The earlier loopback test remains useful history, but the reviewed configuration also specifies a LAN binding. Check that the host owns the configured address before assuming the API can start or accept LAN traffic.

These findings come from pom.xml, NoteController.java, schema.sql and compose.yaml. They describe source behavior. That source review did not start services. The subsequent WSL test is documented below.

See [the lab field guide](Lab-operations.md) for the VM baseline, network troubleshooting and a repeatable API check.

## Which copy am I looking at?

I found NotesApplication in two places, so I compared the HomeLab mirror with the Windows project my launcher reads. Nine files matched byte for byte, including both Java files, the database schema and the smoke test. The test source folder was empty.

So what does `Test-NotesLab.cmd` actually check? It looks for a healthy database, checks that the app is listening on loopback at port 8080, then expects HTTP 200 from `GET /notes`. It won’t start the stack or create a note. I reviewed the script over SSH. The results below are from an earlier run.

## What I actually checked in WSL

I edit the project on Windows. The development launcher stages the original Windows source, Maven descriptor and Docker build files in a dedicated Linux environment. It leaves the original environment file behind. The development stack uses its own Compose configuration and PostgreSQL database. In this run the application listened on loopback and the database had no published host port. The earlier LAN binding describes a different configuration.

1. Check engine and Compose versions, then inspect the existing service state.
2. Start the foreground build and keep its SSH session open. Rebuild after changing source files because the staged copy does not update automatically.
3. From a second session, wait for database health and verify the application binding. Run the read-only smoke test. It passed twice and GET /notes returned HTTP 200 without displaying record contents.
4. When finished, stop the services and retain the volume. Check status again after any connection interruption.

The list handler queries PostgreSQL, so this result exercises the read path. It leaves write behavior, record contents, authorization and persistence across restarts unverified. I also want to test title validation without touching the database.

## Alternative exercise for a disposable lab

The Maven stage packages the Java 21 application. A separate runtime stage launches the JAR under a non-root identity. The build skips tests. Verify behavior separately.

1. Review host bindings and supply local development settings outside source control. Use synthetic records and an isolated database volume.
2. From the application directory, use `docker compose up --build`. Check `docker compose ps` for database health and app status. If startup fails, review the two service logs separately.
3. Set the Postman environment to the approved test endpoint. The full collection includes list, create, update and delete. The smaller local collection omits delete. Use the [test sequence](Lab-operations.md#repeatable-application-check) and retain only sanitized results.
4. Stop the stack with `docker compose down`. Retain the volume for a persistence check. Confirm a synthetic record survives restart before drawing conclusions about durable storage.

### Exposure and identity exercises

Compare the intended client boundary with the published application ports. Database access should stay inside the Compose network. Document whether the test instance enforces the intended identity policy for reads and writes before using real data. Input validation and parameterized SQL address different concerns from access control.

## Other lab tools

A separate Windows launcher checks local model-service readiness. A connection monitor displays current sessions and relies on a configured launcher path. Verify the path independently when moving the scripts. The model service is separate from the Notes API and the Ubuntu guest.

## NetBeans preflight · 2026-12-19

The read-only mirror shows two Java classes. NotesApplication starts Spring Boot. NoteController handles HTTP, validates titles and calls JdbcTemplate directly. NewNote carries input and Note represents a result row. POST and PUT repeat the same title checks. No Java tests were visible in the mirror.

Before running anything, select JDK 21 in NetBeans and use the Maven goal `package -DskipTests` on the original project. Check for BUILD SUCCESS and the packaged JAR. This verifies packaging only. The initial shell lookup did not find Maven. The later packaging checks below resolved that question.

Keep startup separate. The JDBC host is the Compose service db on port 5432. A Windows JVM needs a reachable database endpoint. SQL initialization is set to always and can create the notes table at startup. Confirm the intended test database and configuration before running.

### Packaging result

The earlier shell check missed the Maven distribution bundled with NetBeans. On an isolated macOS copy of the project descriptor and source tree, Maven 3.9.11 used JDK 25 to compile two source files with the Java 21 release target. Spring Boot 3.5.16 repackaged the application and its dependencies into an executable JAR. The build succeeded. The copied inputs still matched the read-only mirror after packaging.

Tests were skipped. No test sources appeared in the reviewed tree. This Mac build alone did not verify the Windows build or runtime. The controller provides list, create, update and delete operations. A single-record read endpoint and application-level authorization were not evident in the reviewed source. Confirm the intended access policy before exposing the service.

### Windows build verification

The original Windows project subsequently passed Maven packaging with the NetBeans distribution of Maven 3.9.16 and JDK 26.0.2. The compiler used release 21. The application entry point had class-file major version 65. Archive inspection confirmed both application classes, both nested records and the PostgreSQL JDBC driver. The source and Maven descriptor hashes matched before and after packaging. Tests were skipped. No application or database was started during this review.

Next, verify the intended runtime configuration, add isolated tests for validation and missing records, consolidate repeated title checks, and agree on authorization and single-record reads. A database-backed test and deployment remain separate milestones.
