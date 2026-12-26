# Remote access troubleshooting

[Lab index](README.md) · [Network checks](Networking.md)

## SSH worked, but Remote Desktop timed out

I could sign in to the Windows host from my Mac while a direct Remote Desktop connection timed out. That gave me a working management path and a second problem to investigate.

| Check | What it told me |
| --- | --- |
| Sign in over SSH | The host responded and accepted my account. Remote Desktop still needed its own test. |
| Try the local tunnel | SSH authentication succeeded, but the server denied forwarding. |
| Review the effective SSH policy | A global forwarding restriction took precedence over the more specific settings. |
| Limit the proposed exception to the local Remote Desktop service | I later reached the Hyper-V console in Windows App and continued the Ubuntu installation. The session record does not establish which connection profile was used. |

The original direct connection timeout remains a separate issue. I still need to test each connection profile individually.

## LabWatch on macOS

I use a Swift menu bar app to check SSH connections, SFTP sessions and mounted shares before opening another session. Version 1.2 added four SSH shortcuts to the dashboard and menu bar. Only the Windows host shortcut was configured during the recorded test. A shortcut can exist before its destination is ready.

## Handoff checklist

1. Record the starting machine, destination role and failing service.
2. Identify the last successful step and the first error. Keep private addresses and account names in the local record.
3. Retry the original task through the intended path. For a file transfer, compare hashes and check that the destination accepted the file.
4. Document any workaround separately from the unresolved cause.
