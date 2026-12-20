# My cybersecurity home lab

So I’m on my Mac, I SSH into Windows, and now I’m running Docker in Linux. Where’s my app actually running?

That’s why I started writing this stuff down. I have Ubuntu Server on Proxmox, and I also have Linux running through WSL on my Windows machine. Right now, NotesApplication runs in WSL. I still have to get it running on the Ubuntu VM.

## What I’m working on

I’m using a little notes app to follow one request all the way through the lab. I send `GET /notes`, Spring Boot asks PostgreSQL for the notes, and I get a response back. Cool. Now if I close everything out and bring it back up, is my note still there? That’s the next thing I want to check.

## Build NotesApplication

The [Java 21 project](NotesApplication/README.md) is included in the [root Maven build](pom.xml). Run `mvn -B clean verify` from the repository root to test and package the app without starting PostgreSQL. The Windows project remains the development source. This repository contains a reviewed snapshot.

## Where I keep my notes

| What I’m trying to figure out | Where I wrote it down |
| --- | --- |
| What happens when I save a note? | [NotesApplication and Docker](Laboratorium.md) |
| Which machine am I actually on? | [Lab setup and troubleshooting](Lab-operations.md) |
| How do I get in and move files both ways? | [SSH and SFTP](SSH-and-SFTP.md) |
| Can these machines talk to each other? | [Networking](Networking.md) |
| What do I check before changing the VM? | [Linux and snapshots](Virtualization.md) |
| I got a 404. What do the logs tell me? | [Monitoring and triage](Monitoring.md) |

## Project Roadmap

| Phase | Area | Status |
|---|---|---|
| 1 | Proxmox Installation | Complete |
| 2 | Ubuntu Server Deployment | Complete |
| 3 | Linux Administration | In Progress |
| 4 | Network Infrastructure | In progress — routing and connectivity documented |
| 5 | Docker and Containers | In progress — WSL smoke test passed, Ubuntu VM deployment pending |
| 6 | Windows Server and Active Directory | Planned |
| 7 | Security Monitoring and SIEM | Planned |
| 8 | Security Investigations | Practice cases documented |

## My Ubuntu setup

I can SSH into the VM from my Mac. I documented the updates, the QEMU Guest Agent and the baseline snapshot so I have a starting point to go back to.

- [Ubuntu Server documentation](02-ubuntu-linux/README.md)
- [Installation and infrastructure record](02-ubuntu-linux/installation.md)
- [Linux administration basics](02-ubuntu-linux/linux-administration-basics.md)

I’m also considering a Raspberry Pi for network services. Everything here is for practice on systems I’m authorized to use. I keep the device inventory and raw logs private.
