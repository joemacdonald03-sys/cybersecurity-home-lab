# Cybersecurity Home Lab

## Laboratorium field guides

| Guide | What it covers |
| --- | --- |
| [Lab operations](Lab-operations.md) | System boundaries, troubleshooting history and a repeatable application check |
| [Virtualization and Linux](Virtualization.md) | Guest health, permissions, packages, snapshots and recovery |
| [SSH and SFTP](SSH-and-SFTP.md) | Connect from either computer and verify Markdown delivery |
| [Network operations](Networking.md) | Logical topology, addressing, Windows and Linux diagnostics |
| [Notes API and Docker](Laboratorium.md) | Spring Boot, PostgreSQL, Postman and corrections to the study recording |
| [Monitoring and triage](Monitoring.md) | HTTP case study, log correlation and SOC exercises |

The guides distinguish historical observations, source review and proposed tests. Device inventories, raw logs, recordings and environment-specific configuration stay outside this repository.

## Project Overview

This repository documents the development of a hands-on cybersecurity home lab designed to explore virtualization, Linux administration, networking, system administration, and security monitoring.

The objective is to develop practical technical skills through building, configuring, maintaining, and monitoring a virtualized infrastructure.

## Infrastructure

The environment is being developed using the following technologies:

- **Proxmox VE:** Virtualization and infrastructure management.
- **Ubuntu Server:** Linux administration and server management.
- **Docker:** Containerization and application deployment.
- **Windows Server:** Enterprise system administration and Active Directory.
- **Raspberry Pi:** Potential network services and monitoring integration.

## Project Roadmap

| Phase | Area | Status |
|---|---|---|
| 1 | Proxmox Installation | Complete |
| 2 | Ubuntu Server Deployment | Complete |
| 3 | Linux Administration | In Progress |
| 4 | Network Infrastructure | In progress — routing and connectivity documented |
| 5 | Docker and Containers | In progress — Windows project reviewed, Ubuntu deployment pending |
| 6 | Windows Server and Active Directory | Planned |
| 7 | Security Monitoring and SIEM | Planned |
| 8 | Security Investigations | Practice cases documented |

## Learning Objectives

- Develop Linux system administration skills.
- Understand networking protocols and infrastructure.
- Deploy and manage virtual machines.
- Build and maintain containerized applications.
- Understand enterprise authentication and access management.
- Configure centralized security monitoring.
- Practice security event investigation and incident documentation.

## Documentation

Each project phase will contain technical documentation covering:

- Project objectives
- Infrastructure and configurations
- Installation procedures
- Tools and technologies
- Troubleshooting
- Results and lessons learned

### Ubuntu Server

Ubuntu Server is deployed on Proxmox. SSH remote administration from macOS, package updates, baseline system checks, the QEMU Guest Agent, and a Proxmox baseline snapshot have been documented. Linux administration learning is continuing.

- [Ubuntu Server documentation](02-ubuntu-linux/README.md)
- [Installation and infrastructure record](02-ubuntu-linux/installation.md)
- [Linux administration basics](02-ubuntu-linux/linux-administration-basics.md)

## Disclaimer

This repository is intended for educational purposes and authorized cybersecurity practice within controlled environments.
