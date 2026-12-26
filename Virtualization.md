# Virtualization and Linux operations

[Lab index](README.md) · [Installation record](02-ubuntu-linux/installation.md) · [Linux basics](02-ubuntu-linux/linux-administration-basics.md)

## Follow the management path

Proxmox manages the physical host. The guest has its own kernel, virtual disk and network adapter. The bridge connects the adapter to a network. Opening the hypervisor dashboard proves that the management path works from that client. The guest can still have a missing route or a stopped SSH service.

The installation record documents a successful Mac SSH session, a running QEMU guest agent and a saved VM baseline. The agent lets the host query guest state. SSH provides a separate administrative session.

## Read the storage baseline

Before Docker installation, the guest had unused space in its LVM volume group. That space was separate from the free space inside the root filesystem. Compare the volume group’s available capacity with filesystem usage before planning an expansion. The baseline records a measurement only.

## Repeat the baseline check

Use the guest console if remote access is unavailable. Keep command output local.

| Check | Read-only command | What to look for |
| --- | --- | --- |
| System identity | `cat /etc/os-release` | Expected distribution and release |
| Storage | `df -h` | Space for logs and package operations |
| Network | `ip -br address` and `ip route` | Active guest interface and expected default route |
| Services | `systemctl is-active ssh qemu-guest-agent` | Both units active |
| Startup problems | `systemctl --failed` | Investigate failed units before changing the baseline |
| Recent SSH events | `journalctl -u ssh --since today` | Match a session to its timestamp and outcome |

From the Mac, use `ssh <user>@<guest>` after checking the host fingerprint through the guest console. If a familiar fingerprint changes, establish whether the guest was rebuilt before accepting a replacement.

## Administration study loop

1. Identify the current account with `id`. Inspect ownership and permissions with `ls -ld` on a practice directory. Explain who can list, enter or modify it.
2. Navigate from the home directory to configuration under `/etc`, variable data under `/var` and service logs under `/var/log`. Compare a relative path with an absolute path using `pwd`.
3. Review package candidates with `apt list --upgradable`. Refreshing package metadata and installing an upgrade are separate operations. Record the versions and service state before and after an approved maintenance window.
4. Compare a running process with its service unit. A process ID can change after a restart. Use the unit and time window to find related events.

## Recovery exercise

Record the guest state and a synthetic test file before a change. Keep an independent backup. Restore to an isolated guest, compare the file and service state, and check that the restored guest cannot conflict with the original. The recorded snapshot establishes a recovery point. A successful restore still needs to be demonstrated.

## Other platforms under consideration

The UTM study plan uses a disposable guest for isolated networking practice. Match the installer architecture to the Mac and document the virtual network mode. The Raspberry Pi plan starts with a supported OS image, a known lease, verified SSH and a recovery copy of the storage. Neither project establishes a deployed monitoring service.

## Monitoring guest readiness

After the host restarted, SSH access returned and the Hyper-V services were running. The initial guest list was empty. The existing web lab runs separately.

The first automated image comparison failed for an unresolved reason. A direct SHA-256 comparison matched the published Ubuntu checksum. The subsequent build record confirms that the Ubuntu guest was installed, updated and reached through the host over SSH.

The last verified path used the Hyper-V Default Switch and a second SSH session from the Windows host. External switch creation and connectivity after the attempted change are unconfirmed.

A checkpoint predates the attempted network change. Recovery has not been tested. A guest checkpoint cannot restore host networking. Confirm host and guest connectivity separately before relying on the new network path.

Wazuh installation, dashboard access and event ingestion remain unverified. The [first investigation](Monitoring.md) is planned after enrollment.
