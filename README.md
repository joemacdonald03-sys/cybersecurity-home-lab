# Cybersecurity home lab

I use this lab to practice IT support and security monitoring. When a page fails to load, I work backward from the browser to the tunnel, the container and the server log. My goal is to show which check narrowed down the problem and what I still need to verify.

## What I built

```text
Mac
├── SSH tunnel → Ubuntu Server on Proxmox → Docker → NGINX
└── SSH → Windows host → SSH → Ubuntu Server on Hyper-V
```

The Proxmox guest serves the test site. The Hyper-V guest is where I plan to run Wazuh. The last confirmed connection to that guest used the Hyper-V Default Switch through the Windows host.

## Troubleshooting notes

| Question | What I found |
| --- | --- |
| [Did the request reach the web server?](Monitoring.md) | I requested a page and a missing resource through the tunnel. Both appeared in the NGINX access log. |
| [Where did the connection fail?](Networking.md) | Testing from a second client helped isolate a management access problem. I also documented how to check each end of a tunnel. |
| [Did the file arrive intact?](Networking.md#documentation-transfer-over-sftp) | File hashes matched in both directions. A separate import check caught a valid note held for review. |
| [Is the monitoring VM ready?](Virtualization.md#monitoring-guest-readiness) | I installed and updated Ubuntu, connected over SSH and recorded a checkpoint. I still need to verify networking after a switch change. |

## What I’m working on next

I want to follow [one SSH login from the guest journal to Wazuh](Monitoring.md#planned-wazuh-exercise--trace-one-ssh-login). First I need to confirm the network path, install and verify Wazuh and enroll one endpoint. I’ll check event delivery and alert generation separately.

## Field guides

- [Ubuntu installation and baseline](02-ubuntu-linux/README.md) · [Linux administration](02-ubuntu-linux/linux-administration-basics.md)
- [Startup and Docker checks](Lab-operations.md) · [SSH and SFTP](SSH-and-SFTP.md)
- [LabWatch and remote access troubleshooting](Remote-support.md) · [Virtual machines and recovery](Virtualization.md)

## Side project · NotesApplication

I built a small [Java 21 notes API](NotesApplication/README.md) to practice Spring Boot and PostgreSQL in Docker on WSL. [Follow a request through the application](Laboratorium.md) or run `mvn -B clean verify` from the repository root to test the snapshot. The web and monitoring labs run independently of this app.

## Lab roadmap

| Phase | Area | Status |
|---|---|---|
| 1 | Proxmox Installation | Complete |
| 2 | Ubuntu Server Deployment | Complete |
| 3 | Linux Administration | In Progress |
| 4 | Network Infrastructure | In progress — routing and connectivity documented |
| 5 | Docker and Containers | NGINX tested on Ubuntu, Notes API tested in WSL |
| 6 | Windows Server and Active Directory | Planned |
| 7 | Security Monitoring and SIEM | Ubuntu guest verified, Wazuh and ingestion pending |
| 8 | Security Investigations | Practice cases documented |

I keep device inventories, credentials and raw logs out of these guides.
