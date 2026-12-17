# Ubuntu Server Administration

## Overview

This section documents the deployment and administration of Ubuntu Server within the Proxmox virtualized environment.

## Objectives

- Install Ubuntu Server as a virtual machine.
- Configure Linux users and permissions.
- Understand Linux filesystem navigation.
- Configure SSH remote administration.
- Install and manage software packages.
- Monitor system resources and services.

## Environment

| Component | Configuration |
|---|---|
| Hypervisor | Proxmox VE |
| Operating System | Ubuntu Server 24.04 LTS |
| CPU | 2 cores |
| Memory | 4 GB |
| Storage | 40 GB |
| Network | VirtIO / vmbr0 |

## Documentation

- [Installation and infrastructure record](installation.md) — Ubuntu deployment, network verification, SSH, QEMU Guest Agent, baseline checks, and the Proxmox snapshot.
- [Linux administration basics](linux-administration-basics.md) — APT, system checks, disk space, SSH, systemd services, and next learning objectives.

## Current Milestone

Ubuntu Server is running as a Proxmox virtual machine. The SSH service is active and enabled at boot, a remote SSH login from macOS was completed, package updates and baseline system checks were completed, and the QEMU Guest Agent and Proxmox baseline snapshot were verified. Linux filesystem and administration topics remain in progress.
