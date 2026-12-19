# Connecting macOS and Windows over SSH and SFTP

[Field guides](README.md) · [Network operations](Networking.md)

| Starting point | Goal | Access |
| --- | --- | --- |
| Mac Terminal | Develop and check services on Windows | SSH shell as a standard Windows user |
| Windows PowerShell | Read guides and submit Markdown updates | SFTP only, inside an exchange directory |

Each computer initiates its own connection. The Mac imports approved files locally. Neither the SFTP account nor the importer publishes to GitHub.

## Prepare the two endpoints

1. On the trusted LAN, record each address and host key fingerprint privately. Keep the SSH ports off the public internet.
2. On Windows, enable OpenSSH Server, start the SSH service and limit inbound access to the intended LAN clients. Use a standard development account with project-specific permissions.
3. On macOS, enable Remote Login for selected users. Preserve existing users. Restrict a dedicated transfer account to public key authentication, the approved source and internal SFTP. Disable forwarding and terminal access for that account.
4. Use a root-owned confinement directory with separate read-only guides and writable submissions. Keep the vault outside it. A local importer must be configured separately to move approved notes into the vault.
5. Give each direction a separate client identity. Keep private keys on their originating clients. Install only public keys on the destination. Verify each server fingerprint against its local console before trusting it. Stop on a mismatch.

## Mac to Windows

Replace every uppercase placeholder with a private setting. From Terminal, check the account before opening an interactive session.

```bash
ssh WINDOWS_USER@WINDOWS_HOST whoami
ssh WINDOWS_USER@WINDOWS_HOST
```

Run `hostname` on Windows and confirm the intended computer. Use `exit` to return to the Mac. A successful login confirms authentication. Check project permissions and application status separately. In this lab the container runtime lives in WSL, so a missing Windows Docker command alone does not establish a runtime failure.

## Windows to Mac

In PowerShell, start in the folder containing the reviewed note. The dedicated client configuration supplies the destination, identity and trusted host key.

```powershell
sftp -F "PATH_TO_CLIENT_CONFIG" TRANSFER_ALIAS
```

At the SFTP prompt, inspect both sides before uploading. Replace the example names with approved values.

```text
lpwd
pwd
ls /GUIDES
ls /SUBMISSIONS
get /GUIDES/REFERENCE.md
put APPROVED.md /SUBMISSIONS/APPROVED.md
bye
```

Use a clean local folder for downloads. Compare existing versions before uploading because a transfer can overwrite a staged copy. Submit plain Markdown without credentials, logs or active content.

## Verify delivery and troubleshoot

| Observation | Next check |
| --- | --- |
| Connection times out | Confirm LAN addresses, awake hosts, SSH service and firewall scope. |
| Login denied | Check the account, client identity and source restriction. |
| Shell denied on the transfer account | Expected. Use SFTP. |
| Upload succeeds but the note is missing | Check the owner session, importer status, allowed names, size and edit conflicts. |
| The vault copy changed locally | Preserve both versions and merge manually before resubmitting. |

The original lab test confirmed a Windows shell, a guide download and an imported note with matching hashes. The transfer account could neither run a shell nor write to the guide directory. Repeat these checks after configuration changes.

## Publishing a public guide

Write a separate summary of the workflow. Review the entire diff for addresses, device names, account names, fingerprints, local paths, screenshots and credentials. Commit only reviewed documentation. Keep the vault and the exchange directory outside the repository.
