# Ubuntu Server Installation

## 1. Project Overview

This project documents the installation of Ubuntu Server 24.04 LTS as a virtual machine within a Proxmox VE environment.

The purpose of this deployment is to establish a Linux server for learning system administration, networking, remote access, application deployment, and cybersecurity fundamentals.

## 2. Infrastructure Configuration

| Component | Configuration |
|---|---|
| Hypervisor | Proxmox VE |
| Operating System | Ubuntu Server 24.04 LTS |
| Virtual CPU | 2 cores |
| Memory | 4 GB RAM |
| Virtual Disk | 40 GB |
| Network Adapter | VirtIO |
| Network Bridge | vmbr0 |
| Storage | Proxmox local-lvm |

## 3. Installation Process

### Step 1 - Download Ubuntu Server

Downloaded the Ubuntu Server 24.04 LTS ISO from the official Ubuntu website.

### Step 2 - Upload ISO to Proxmox

Uploaded the installation ISO to the Proxmox local storage repository.

### Step 3 - Create Virtual Machine

Created a new virtual machine named Ubuntu-Server and configured its CPU, memory, storage, and network settings.

### Step 4 - Install Operating System

Booted the virtual machine using the Ubuntu Server ISO and completed the operating system installation.

### Step 5 - Initial Configuration

- Created an administrator user account.
- Configured the server hostname.
- Selected the virtual disk for installation.
- Completed the initial Ubuntu configuration.

## 4. Network Configuration

The virtual machine uses the VirtIO network adapter connected through the Proxmox vmbr0 bridge.

- Hostname: ubuntu-server
- Interface: ens18 (alternative name: enp0s18)
- IPv4: DHCP-assigned private LAN address. The specific address is omitted from this public repository.
- Default route: through the home gateway. Its address is omitted from this public repository.

## 5. Verification

Completed:

- [x] Ubuntu booted and a login shell was accessed.
- [x] Network interface and DHCP address assignment verified.
- [x] Default route through the home gateway verified.
- [x] OpenSSH server is installed; the ssh service is active and enabled at boot for home LAN administration.
- [x] QEMU Guest Agent package is installed and its service is active.
- [x] Created Proxmox snapshot ubuntu-ssh-qemu-agent-baseline with RAM capture disabled.

Remaining:

- [ ] Verify internet connectivity.
- [ ] Configure SSH key authentication.

## 6. Lessons Learned

This deployment introduced several infrastructure concepts:

- Virtual machine creation and resource allocation.
- Proxmox storage architecture.
- ISO image management.
- Linux operating system installation.
- Virtual networking and network bridges.
- SSH remote administration and the QEMU Guest Agent.

## 7. Future Improvements

- Configure SSH key authentication.
- Install Docker.
- Configure system monitoring.
- Integrate Ubuntu into the cybersecurity home lab.

## 8. Project Status

Ubuntu Server installation is complete. Network interface, DHCP address assignment, and default route have been verified. SSH is active and enabled, and the QEMU Guest Agent package and service are verified. Internet connectivity remains to be tested.

## 9. Administration Milestone

- The OpenSSH server was already installed. The ssh service is active and enabled at boot, listening on TCP port 22.
- The QEMU Guest Agent is installed and active. Its systemd unit is static, so it is started by the system rather than enabled directly.
- The baseline snapshot is named ubuntu-ssh-qemu-agent-baseline.
- From the Mac, connect with ssh labadmin@UBUNTU_LAN_IP using Ubuntu's current DHCP address.
# Ubuntu Server Installation

## 1. Project Overview

This project documents the installation of Ubuntu Server 24.04 LTS as a virtual machine within a Proxmox VE environment.

The purpose of this deployment is to establish a Linux server for learning system administration, networking, remote access, application deployment, and cybersecurity fundamentals.

## 2. Infrastructure Configuration

| Component | Configuration |
|---|---|
| Hypervisor | Proxmox VE |
| Operating System | Ubuntu Server 24.04 LTS |
| Virtual CPU | 2 cores |
| Memory | 4 GB RAM |
| Virtual Disk | 40 GB |
| Network Adapter | VirtIO |
| Network Bridge | vmbr0 |
| Storage | Proxmox local-lvm |

## 3. Installation Process

### Step 1 - Download Ubuntu Server

Downloaded the Ubuntu Server 24.04 LTS ISO from the official Ubuntu website.

### Step 2 - Upload ISO to Proxmox

Uploaded the installation ISO to the Proxmox local storage repository.

### Step 3 - Create Virtual Machine
