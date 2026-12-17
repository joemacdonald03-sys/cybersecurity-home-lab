# Linux Administration Basics

This guide records the first Ubuntu Server administration tasks completed in the home lab. Commands are shown for an administrator account named `labadmin`; replace example values with the current values for your own VM. The private VM address is intentionally not recorded here.

## 1. Overview

Linux administration means keeping a server updated, identifying its state, managing services, checking storage, and understanding where configuration and logs live. Start with commands that report information. Use administrative commands such as `sudo` only when a task requires a system change.

## 2. APT package management

```bash
sudo apt update
sudo apt upgrade
```

- `sudo` runs a command with administrative privileges after authentication.
- `apt update` refreshes the local package index from configured repositories. It does not install upgrades by itself.
- `apt upgrade` installs available updates. Review the proposed package changes before confirming.

These commands were completed on the Ubuntu VM. Avoid adding `-y` while learning because it skips the confirmation prompt.

## 3. Identify the system

Run each command separately:

```bash
hostname
whoami
uptime
```

| Command | Purpose |
|---|---|
| `hostname` | Displays the configured server name. |
| `whoami` | Displays the account running the current shell. |
| `uptime` | Shows how long the system has been running and its load averages. |

## 4. Check disk space

```bash
df -h
```

`df` reports used and available space on mounted filesystems. `-h` formats sizes in readable units. This is a filesystem-level view; it does not show how much space each individual directory uses.

## 5. SSH remote administration

Open Terminal on macOS and connect to Ubuntu over the home LAN:

```bash
ssh labadmin@UBUNTU_LAN_IP
```

Replace `UBUNTU_LAN_IP` with the VM's current DHCP address. At the first connection, verify that the address belongs to the Ubuntu VM before trusting the SSH host key. Enter the Ubuntu account password when prompted; terminal input is not echoed. A prompt such as `labadmin@ubuntu-server:~$` indicates that commands are running on the Ubuntu VM. Use `exit` to close the remote session.

The OpenSSH server was already installed on this VM. The `ssh` service was started and configured to start at boot, and a remote login from macOS was verified. SSH key authentication is a future improvement.

## 6. Manage services with systemd

```bash
systemctl is-active ssh
systemctl status ssh
systemctl is-active qemu-guest-agent
systemctl status qemu-guest-agent
```

- `systemctl is-active SERVICE` gives a concise running-state result, such as `active`.
- `systemctl status SERVICE` shows more detail, including whether the service is running and enabled at boot. Press `q` to leave its status view if it opens in a pager.
- `active` describes the service's current state. `enabled` means it is configured to start automatically at boot; these are different properties.

Both SSH and the QEMU Guest Agent were verified active. SSH is enabled at boot. The QEMU Guest Agent unit is static on this system, so it is started by the system and should not be enabled directly with `systemctl enable`.

## 7. QEMU Guest Agent and Proxmox

The QEMU Guest Agent runs inside a virtual machine and lets Proxmox request guest information and coordinate certain VM operations. The package was already installed on Ubuntu, and its service was confirmed active. Proxmox also reported the VM's network information through the agent.

A Proxmox snapshot named `ubuntu-ssh-qemu-agent-baseline` was created and verified in the snapshot list. RAM capture was disabled. A snapshot is a convenient recovery point, not a replacement for a separate backup.

## 8. Basic verification procedure

After connecting over SSH, these read-only commands provide a quick system check:

```bash
hostname
whoami
uptime
df -h
systemctl is-active ssh
systemctl is-active qemu-guest-agent
```

Expected results include the Ubuntu hostname, the current account (`labadmin`), uptime and filesystem usage information, and `active` for both services.

## 9. Early filesystem exploration

These commands were used to inspect directories and permissions without changing system files:

```bash
pwd
ls -la /
ls -la "$HOME"
ls -la /var/log
ls -la /etc/ssh /etc/netplan
ls -ld /usr /opt /srv /mnt /tmp
```

- `pwd` prints the current directory.
- `ls -la` lists entries, including hidden names beginning with `.`, in a detailed format.
- `ls -ld PATH` shows the directory itself rather than listing its contents.

The exploration located user files under `/home`, configuration under `/etc`, logs under `/var/log`, installed software under `/usr`, optional software under `/opt`, service data under `/srv`, mount points under `/mnt`, and temporary files under `/tmp`. The final `t` in `/tmp` permissions (`drwxrwxrwt`) is the sticky bit, which protects users' files in a shared writable directory.

File permission practice and a complete understanding of the filesystem hierarchy are still learning objectives. Do not open or publish `/etc/shadow`, private SSH host keys, or unreviewed authentication logs.

## 10. Lessons learned

- Package-list refresh and package installation are separate APT operations.
- SSH provides remote shell access; its server service must be running and reachable on the LAN.
- A service can be active now without being enabled at boot.
- `df -h` checks filesystem capacity, while directory listings reveal names, owners, groups, and permissions.
- Proxmox integration through the QEMU Guest Agent and snapshots complements guest-level administration.
- Configuration, logs, private keys, and public keys have different purposes and access requirements.

## 11. Next learning objectives

- Understand the Linux filesystem hierarchy in more depth.
- Learn Linux users and groups.
- Practice interpreting and managing file permissions.
- Learn process management.
- Understand system logs and safe log review.
- Learn firewall fundamentals.
- Understand Linux networking.
- Configure SSH key authentication.
