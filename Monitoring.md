# Monitoring and incident triage

[Lab index](README.md) · [Notes API](Laboratorium.md) · [Network checks](Networking.md)

## What appeared in the web server log?

During a controlled test through an SSH tunnel, NGINX logged successful requests and requests for missing resources. The test explains the missing resources. A 404 alone says little about intent.

For the next run, request a known page and a deliberately missing path. Predict 200 and 404 respectively, then compare each response with the method, path, time and status in the access log. If an entry is missing, check the tunnel destination and log time window. Forwarding can change which peer the server sees, so confirm the client independently before attributing a request.

## Side project case — the Notes API returned 404

A test client initially timed out. A later TCP connection succeeded, and the HTTP response contained a JSON error. The controller review established that the list route is GET /notes. The earlier response established HTTP reachability but left database health unresolved. There was no evidence in that response alone of an intrusion.

## Reproduce the distinction

Use a disposable instance and synthetic data. Keep the client and time window constant. Record expected and observed results separately.

| Request | Prediction | Question answered |
| --- | --- | --- |
| GET /notes | 200 with an array | Can the application read the table? |
| GET /undefined-study-route | 404 | How does an unmapped route appear? |
| POST /notes with a blank title | 400 | Does validation reject the input? |
| PUT /notes/{id} with a valid title for a known absent ID | 404 | How does an empty update differ from a missing route? |

The table defines an exercise. It does not report a fresh test run.

## From observation to a case note

1. Define the observation window and time zone. Check clocks before correlating events.
2. Compare client status, application logs and service health. Where authorized, use Wireshark on the test endpoint to distinguish connection setup, retries and closure. Encrypted traffic can hide the HTTP details.
3. Compare a normal request with the unexpected event. Look for a deployment change, an incorrect path or a stopped dependency before assigning intent.
4. Record the affected role, scope, evidence, alternative explanations, confidence and next check. Preserve original evidence privately. Share a redacted timeline.
5. If a confirmed incident requires containment, identify the owner and recovery criteria. Validate service behavior after recovery and record the lesson.

## SOC learning plan

Start with Linux authentication events and application status codes. Normalize timestamps, event source, action and outcome. Correlate one known test with its log entry before adding alert rules. A future SIEM exercise should compare repeated failures with a normal baseline, then document false positives. Map behavior to MITRE ATT&CK only when observable evidence supports a technique. A product name or an error code alone is insufficient.

Central collection, alert tuning and recovery testing remain planned work.

## Planned Wazuh exercise — trace one SSH login

After enrollment, make one authorized login and record its time and time zone. Find the matching entry in the guest journal, then search the same interval for that source in Wazuh. Record separately whether the central view shows an event and whether a rule generated an alert. A successful login may produce no alert.

If only the local entry appears, check the agent, collection settings, time filter and selected view before concluding that collection failed. One SSH session can carry many web requests. Use the access log to identify a particular request, since timing alone cannot tie it to the login.
