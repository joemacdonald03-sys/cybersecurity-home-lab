# Network operations and troubleshooting

[Lab index](README.md) · [Case history](Lab-operations.md) · [Triage](Monitoring.md)

## Logical map

```text
Management client ── lab network ── hypervisor bridge ── Ubuntu guest
Test client ── published application port ── Java API ── internal database
Documentation client ── read-only file share ── source files
```

These are three independent paths. The database connection is made by the API. A reviewer can read the project while the application is offline. The diagram omits actual device identities and physical layout.

## Trace a forwarded web request

The browser connects to a listener on the client’s loopback interface. SSH carries the request across the virtual switch to the guest. The SSH server opens a connection on the guest’s own loopback interface, where Docker forwards traffic to NGINX. The response returns through the tunnel.

If the guest can reach the page but the browser cannot, check which process owns the client listener and where the tunnel ends. Two machines can use the same port number for different services.

### Isolate a tunnel failure

1. Test HTTP inside the guest and check the container log for the request. If it fails there, check the container state and published port first.
2. Keep the SSH forward open in one terminal. A quiet session can be normal. If the local port is busy, select a free client port and use it in the next step. Keep the guest destination unchanged.
3. Send a request from a second client terminal. Compare the response with the web server log. Opening the local listener alone does not verify the full path.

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

## Reading a packet from the outside in

For a practice exercise, select a TCP connection in an authorized lab capture. Start with the packet list, then expand the headers for one frame.

| Layer | What to look at | What it tells you |
| --- | --- | --- |
| Ethernet | Source, destination and EtherType | Which interfaces exchanged the frame on this link and what it carried. For an off-subnet destination, the next hop may be the gateway. |
| IPv4 | Destination, TTL and protocol | Where the packet is headed, how many forwarding hops remain and which transport protocol follows. Protocol 6 means TCP and 17 means UDP. |
| TCP | Ports, flags, sequence and acknowledgment numbers | Which endpoints are communicating and how the receiver tracks bytes in the stream. |
| Application | Request method and response status, when visible | Which operation the client requested and how the service responded. |

Follow the SYN, SYN-ACK and ACK in order. A completed handshake establishes TCP connectivity. To decide whether the application handled a request, check the response or correlate the timing with a service log. See [the 404 case study](Monitoring.md) for an example.

## Tool boundaries

Use router records and endpoint observations first. For authorized lab inventory, compare a saved Zenmap result with the expected service list and document disagreements. Wireshark observes traffic visible to its capture interface. A web debugging proxy sees requests routed through it. Keep proxy trust confined to a disposable test profile and remove it after the exercise. Retain inventories, proxy histories and packet captures privately.

## Documentation transfer over SFTP

Development commands and documentation transfers use separate SSH identities. The documentation account can read selected guide copies and submit Markdown to a confined exchange directory. A local importer checks supported filenames and content, then holds conflicting changes for review. Existing personal files remain outside the transfer area.

At the SFTP prompt, use `lpwd` and `lls` to check the local destination. Use `pwd` and `ls` to inspect the remote directory. Choose an unused local filename before downloading to avoid overwriting a previous copy. Check for a pending upload before replacing a staged file.

A guide download and a note upload were verified by comparing file hashes at both ends. The imported note reached the synced vault. Shell execution, browsing outside the exchange and directory creation in the read-only area were denied. The content filter also held a benign reminder during testing, so a successful upload still needs an import check. Publication requires separate review.
