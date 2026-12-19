# Laboratorium field guide

## How the pieces fit

The lab has two application paths. Keeping them separate explains why a successful VM login says little about the Java project.

| Question | Path | Evidence |
| --- | --- | --- |
| Can I administer the guest? | Mac → lab network → Proxmox bridge → Ubuntu virtual adapter → SSH | A Mac login was reported during setup. The guest agent was active and a baseline snapshot appeared in Proxmox. |
| Can I use the notes service? | Client → host port → Spring Boot → internal Compose network → PostgreSQL | The application and database definitions are present. Current runtime status is unknown. |
| Can I inspect the source? | Mac → SMB → Windows project folder | A read-only mount and source comparison succeeded. This works independently of Docker. |

## From a failed connection to a usable test

During Proxmox setup, an unreachable gateway led to a detour through wireless drivers and offline packages. A successful management login from another computer narrowed the problem to the original client path. A later wired lab setup used a dedicated router. A DHCP reservation depends on the identity the server sees. Compare the active lease with the intended client before relying on a stable address.

The API test followed a similar pattern. A connection that initially timed out later succeeded. A JSON 404 showed that an HTTP server answered. The controller then supplied the missing route, GET /notes. A working TCP connection alone cannot confirm that the application can query its database.

| Observation | Next check |
| --- | --- |
| Management page opens but guest login fails | Check the guest address, bridge membership and SSH service from the VM console. |
| The API works locally but the second client times out | Compare the host adapter with the published interface and review the active firewall profile. |
| HTTP responds but the route fails | Compare the method and path with the controller. Distinguish an unknown path from a missing record. |
| The list request fails on the server | Check database health, schema initialization and application logs. |

## Repeatable application check

The build uses Maven and Java 21. The runtime image runs the JAR as a non-root user. The image build skips tests, so a successful build needs a separate functional check. Spring initializes the schema on startup. The table creation statement preserves an existing table.

In a disposable test environment, start with the list request and save the existing IDs. Create a uniquely titled test note, list again and identify its new ID. Update that ID, confirm the new title and delete only that test record. Confirm the original list is intact. A blank title should return 400. See [the endpoint table](Laboratorium.md) for expected responses.

## Next monitoring exercise

Build a baseline from a normal list request. Record the time, method, route, response code and the matching application log event if available. Compare it with a request for an undefined path. Write a short triage note explaining which layer answered, what remains uncertain and what evidence would resolve it. Keep raw traffic and logs private. Centralized alerting remains a future exercise.

## Roadmap clarification

The Ubuntu installation record covers package updates, baseline checks, SSH and guest integration. Linux administration practice continues. The Docker milestone has two parts. A Windows project already includes a working design for a two-service stack and historical HTTP tests. Deployment on the Ubuntu guest remains unverified. Neither Windows Server domain services nor centralized monitoring can be inferred from the presence of a Windows development machine.
