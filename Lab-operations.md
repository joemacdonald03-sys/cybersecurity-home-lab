# Laboratorium field guide

## How the pieces fit

The web lab and the NotesApplication side project have separate checks. The [monitoring guest](Virtualization.md#monitoring-guest-readiness) runs on Hyper-V.

| Question | Path | Evidence |
| --- | --- | --- |
| Can I administer the guest? | Mac → lab network → Proxmox bridge → Ubuntu virtual adapter → SSH | A Mac login was reported during setup. The guest agent was active and a baseline snapshot appeared in Proxmox. |
| Can I reach the web server? | Client → SSH tunnel → guest → container | NGINX logged requests for both existing and missing resources. |
| Can I use the notes service? | Client → host port → Spring Boot → internal Compose network → PostgreSQL | The WSL development stack passed a database health check and a list request during the recorded session. |
| Can I inspect the source? | Mac → SMB → Windows project folder | A read-only mount and source comparison succeeded. This works independently of Docker. |

## Before running a command

Check the machine and account with `hostname` and `whoami` in a shell. After opening SSH or entering WSL, repeat the checks. Keep the results private.

For a Git review, confirm the project root with `git rev-parse --show-toplevel`. Run `git status --short`, then compare `git diff` for unstaged edits with `git diff --cached` for staged edits. Inspect untracked files separately because neither diff shows their contents.

## From a failed connection to a usable test

During Proxmox setup, an unreachable gateway led to a detour through wireless drivers and offline packages. A successful management login from another computer narrowed the problem to the original client path. A later wired lab setup used a dedicated router. A DHCP reservation depends on the identity the server sees. Compare the active lease with the intended client before relying on a stable address.

The API test followed a similar pattern. A connection that initially timed out later succeeded. A JSON 404 showed that an HTTP server answered. The controller then supplied the missing route, GET /notes. A working TCP connection alone cannot confirm that the application can query its database.

| Observation | Next check |
| --- | --- |
| Management page opens but guest login fails | Check the guest address, bridge membership and SSH service from the VM console. |
| The API works locally but the second client times out | Compare the host adapter with the published interface and review the active firewall profile. |
| HTTP responds but the route fails | Compare the method and path with the controller. Distinguish an unknown path from a missing record. |
| The list request fails on the server | Check database health, schema initialization and application logs. |

## Docker study notes

The lab covered package repositories and signing keys, background services, container lifecycle, port publishing and log rotation. An image supplies the files used to create a container. Starting an existing container reuses that instance. Publishing a port determines how clients reach the service. Reading recent logs confirms that events are available, but the rotation policy still needs verification.

## Check NGINX after startup

Use this checklist on the next run. The earlier web test did not verify automatic startup after a reboot.

1. Confirm the guest is running. In the guest, check the Docker service and list all containers, including stopped ones.
2. If the web container is running, skip the start command. If it keeps restarting, read recent logs. If it is missing, confirm the Docker context before creating anything.
3. Check the published port and intended access scope. Run `nginx -t` inside the container to validate the configuration files. Test HTTP in the guest before opening the tunnel.
4. Follow the logs while sending a GET request from the client. Match the method, path, time and status using the [monitoring exercise](Monitoring.md). A headers-only HEAD request will appear under a different method.

After an intentional configuration edit, reload only if validation succeeds. Check the logs and repeat the request to confirm the change took effect.

## Side project · NotesApplication checks

The build uses Maven and Java 21. The runtime image runs the JAR as a non-root user. The original Windows image build skips tests, so a successful build needs a separate functional check. Spring initializes the schema on startup. The table creation statement preserves an existing table.

In a disposable test environment, start with the list request and save the existing IDs. Create a uniquely titled test note, list again and identify its new ID. Update that ID, confirm the new title and delete only that test record. Confirm the original list is intact. A blank title should return 400. See [the endpoint table](Laboratorium.md) for expected responses.

## Optional Notes API monitoring exercise

Build a baseline from a normal list request. Record the time, method, route, response code and the matching application log event if available. Compare it with a request for an undefined path. Write a short triage note explaining which layer answered, what remains uncertain and what evidence would resolve it. Keep raw traffic and logs private. Centralized alerting remains a future exercise.

## Roadmap clarification

The Ubuntu installation record covers package updates, baseline checks, SSH and guest integration. Linux administration practice continues. The Docker milestone has two parts. The Windows project built and ran as a two-service stack in WSL. The Ubuntu guest ran NGINX in Docker. That exercise did not establish a Notes API deployment on Ubuntu. Neither Windows Server domain services nor centralized monitoring can be inferred from the presence of a Windows development machine.
