# Quick Start: Get APK Without Java

Since your Mac doesn't have Java installed, here are 3 fast ways to get a working APK:

## Option 1: Install Java via Homebrew (5 minutes)

```bash
# Install Homebrew (if not installed)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Install OpenJDK 17
brew install openjdk@17

# Link it
sudo ln -sfn /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk \
  /Library/Java/JavaVirtualMachines/openjdk-17.jdk

# Verify
java -version

# Build APK
cd /Users/karthikeyan.a/Documents/KAirplay/android-tv-airplay-receiver
./gradlew :app:assembleDebug

# Copy to Desktop
cp app/build/outputs/apk/debug/app-debug.apk ~/Desktop/KAirPlay-Receiver.apk
```

Now copy `~/Desktop/KAirPlay-Receiver.apk` to USB drive.

---

## Option 2: Use Android Studio (GUI, beginner-friendly)

1. Download: https://developer.android.com/studio
2. Install (includes JDK automatically)
3. Open Android Studio
4. File > Open > Select: `/Users/karthikeyan.a/Documents/KAirplay/android-tv-airplay-receiver`
5. Wait for Gradle sync (downloads dependencies - may take 10 min first time)
6. Build > Build Bundle(s) / APK(s) > Build APK(s)
7. When done, click "locate" link
8. APK is at: `app/build/outputs/apk/debug/app-debug.apk`
9. Copy to USB

---

## Option 3: Use GitHub Actions (Cloud build, no local setup)

If you want to push this to GitHub, I can add a workflow that auto-builds APK in cloud.

---

## Install APK on TV (Once You Have It)

### Method A: USB Drive
1. Copy APK to USB drive
2. Plug USB into Android TV
3. Settings > Apps > Security & Restrictions > Unknown Sources > ON
4. Install file manager: "X-plore File Manager" or "File Commander" from Play Store
5. Open file manager > USB > tap APK file > Install

### Method B: ADB Wireless
1. On TV: Settings > Device Preferences > About > Build (tap 7 times for Developer Mode)
2. Settings > Developer Options > USB Debugging > ON
3. Settings > Developer Options > Network Debugging > ON
4. Note TV's IP address (Settings > Network)
5. On Mac:
   ```bash
   adb connect <TV_IP>:5555
   adb install ~/Desktop/KAirPlay-Receiver.apk
   ```

### Method C: Direct Download
Upload APK to Google Drive/Dropbox, open browser on TV, download + install.

---

## After Installation

1. Open "KAirPlay Receiver" from TV Apps
2. You should see "Ready for AirPlay" screen
3. On iPhone (same WiFi): Control Center > Screen Mirroring
4. Your TV name should appear in the list

---

## Recommendation

**Fastest:** Option 1 (Homebrew + Java) - takes 5-10 minutes total
**Easiest:** Option 2 (Android Studio) - takes 15-20 minutes but GUI-based
**No install:** Option 3 (GitHub Actions) - but requires GitHub account
