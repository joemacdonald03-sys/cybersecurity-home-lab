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

The intended configuration allows Ubuntu to communicate with the home network through the Proxmox host's physical Ethernet connection.

## 5. Verification

The following checks will be completed:

- Confirm successful Ubuntu boot.
- Verify IP address assignment.
- Verify internet connectivity.
- Configure SSH remote access.
- Install the QEMU Guest Agent.

## 6. Lessons Learned

This deployment introduced several infrastructure concepts:

- Virtual machine creation and resource allocation.
- Proxmox storage architecture.
- ISO image management.
- Linux operating system installation.
- Virtual networking and network bridges.

## 7. Future Improvements

- Configure SSH key authentication.
- Establish remote administration.
- Install Docker.
- Configure system monitoring.
- Integrate Ubuntu into the cybersecurity home lab.

## 8. Project Status

Ubuntu Server installation completed. Initial system configuration and verification are ongoing.
