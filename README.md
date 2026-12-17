# Tunnel VPN — Android starter

This is a minimal Android starter project with a GitHub Actions workflow that builds a debug APK.

## Build on GitHub (phone-friendly)
1. Upload the **contents** of this ZIP into the root of your GitHub repository (the files `settings.gradle`, `build.gradle`, `app/`, and `.github/` should be at the repository root).
2. Open the repository's **Actions** tab.
3. Select **Build Tunnel VPN APK** and tap **Run workflow** (or wait for the push build).
4. Open the completed run and download the `TunnelVPN-debug-apk` artifact.

## Important
This is a starter UI and build pipeline, not a working VPN service. The Connect button is a demo. A real VPN requires a VPN server and implementation/configuration of a supported tunnel protocol. Do not treat this APK as providing VPN protection.
