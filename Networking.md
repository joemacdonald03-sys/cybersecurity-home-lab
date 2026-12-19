# Network operations and troubleshooting

[Lab index](README.md) · [Case history](Lab-operations.md) · [Triage](Monitoring.md)

## Logical map

```text
Management client ── lab network ── hypervisor bridge ── Ubuntu guest
Test client ── published application port ── Java API ── internal database
Documentation client ── read-only file share ── source files
```

These are three independent paths. The database connection is made by the API. A reviewer can read the project while the application is offline. The diagram omits actual device identities and physical layout.

## Build a baseline

Record a role, connection type, expected service, last observation and confidence for each asset in a private inventory. Match router leases with local adapter information. A cached neighbor entry or an old lease alone cannot establish that a device is currently online.

| Layer | Windows observation | Linux observation | Interpretation |
| --- | --- | --- | --- |
| Link | `Get-NetAdapter` | `ip link` | Identify the active interface, including virtual adapters. |
| Address | `Get-NetIPConfiguration` | `ip -br address` | Compare the address and prefix with the intended network. |
| Route | `Get-NetRoute` | `ip route` | Check the selected path, especially with a VPN active. |
| Neighbors | `Get-NetNeighbor` | `ip neigh` | Check recent local resolution. ARP applies to IPv4, NDP to IPv6. |
| Name | `Resolve-DnsName <lab-name>` | `getent hosts <lab-name>` | Compare resolution with the intended destination. |
| Listener | `Get-NetTCPConnection -State Listen` | `ss -lnt` | Identify whether the service listens on loopback or another interface. |

## What changed during the lab

The project moved from troubleshooting a missing gateway response to using a dedicated wired lab network. A second client reached the management interface. That result narrowed the investigation before more wireless packages were installed. A later file-sharing session also depended on which adapter carried traffic.

DHCP supplies configuration for a lease period. A reservation maps a client identity to a predictable lease. A manually assigned address lives on the endpoint. Confirm a reservation after renewal and compare the identity actually sent by the guest with the router entry.

A prefix determines which destinations are local. A gateway forwards off-link traffic. NAT can translate addresses, while firewall policy determines which connections are allowed. Review the selected network profile, Wi-Fi security mode and guest isolation before interpreting an application timeout.

## Tool boundaries

Use router records and endpoint observations first. For authorized lab inventory, compare a saved Zenmap result with the expected service list and document disagreements. Wireshark observes traffic visible to its capture interface. A web debugging proxy sees requests routed through it. Keep proxy trust confined to a disposable test profile and remove it after the exercise. Retain inventories, proxy histories and packet captures privately.
