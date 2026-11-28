# Architecture

Communication: JSON envelopes over WebSocket (port 8765). mDNS discovery via bonjour. TLS for remote.

Modules:
- Protocol: shared/src/protocol.ts
- Windows main process: windows/electron/main.ts (WebSocket server + IPC)
- Windows renderer: windows/src/ (React + MD3)
- Android: android/app/src/... (Compose + OkHttp)

Security: pairing requires explicit accept. ADB optional, disabled by default. Update artifacts from GitHub Releases.
