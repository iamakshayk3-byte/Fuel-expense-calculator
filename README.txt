GOUKAILASA FARM PRO - Android app (APK)
=======================================
The whole app is in app/src/main/assets/index.html. It works fully offline;
records are saved on the phone. Use Settings > Download backup every week and
keep the backup file safe (WhatsApp it to yourself or a partner).

Two ways to get the APK file:

A) With Android Studio on a computer (about 15 minutes first time)
   1. Install Android Studio (free) from developer.android.com/studio
   2. File > Open > choose this GoukailasaFarmPro folder. Wait for it to sync.
   3. Build > Build App Bundle(s) / APK(s) > Build APK(s)
   4. Click "locate": app-debug.apk is your app. Send it to your phone and install
      (allow "install unknown apps" when the phone asks).

B) Without installing anything, using a free GitHub account
   1. Create a new repository on github.com and upload everything in this folder
      (including the hidden .github folder).
   2. Open the "Actions" tab; the "Build APK" job runs by itself (about 5 minutes).
   3. Open the finished run and download "Goukailasa-Farm-Pro-APK". Unzip it to
      get app-debug.apk and install it on the phone.

To update the app later: replace app/src/main/assets/index.html with the new
version, raise versionCode in app/build.gradle by 1, and build again. Installing
the new APK over the old one keeps your records.

Ask Claude (live answers) works only when the app is opened inside Claude.
In the APK, the Doctor tab uses its built-in offline problem finder and guides.
