# KDSS Kahuta — Project Submission (v2.1)

Native Android school portal • Java and XML • package `com.kdss.portal`.

## Open and build
1. Extract this ZIP and open `KDSS_Kahuta` (the folder containing `settings.gradle.kts`) using Android Studio > File > Open.
2. Set the Gradle JDK to JDK 17. Install Android SDK Platform 35 and Android SDK Build-Tools using SDK Manager. Allow Maven dependency downloads.
3. This project uses Android Gradle Plugin 8.7.3 and Gradle 8.9. The supplied source archive did not contain Gradle wrapper scripts/JAR. If needed, select an installed Gradle 8.9 distribution in Android Studio, or use a locally installed Gradle 8.9 and run `gradle wrapper --gradle-version 8.9` from the project directory.
4. Sync Gradle, then choose Build > Generate App Bundles or APKs > Generate APKs (menu wording may vary by Android Studio version). Alternatively, run `gradlew.bat assembleDebug` on Windows after creating the wrapper.
5. The APK will be located at `app/build/outputs/apk/debug/app-debug.apk` after a successful build. Install on a device that permits installation of locally built applications.

## Project evaluation accounts
These are local project-only accounts, not real school accounts. Do not use real school credentials or confidential student information.

| Role | Campus ID | Password |
|---|---|---|
| Student | STU-101 | student123 |
| Parent | parent | parent123 |
| Teacher | TCH-201 | teacher123 |
| Admin | ADM-001 | admin123 |
| Guest | Not required | Not required |

For the approved attendance/dashboard view, select Student and use the Student credentials. Guest access intentionally excludes private academic records.

## Design and functionality
- Approved reference dashboard: unified rounded navy header, original school logo, white global search, greeting, gold-accented slogan, circular attendance ring, responsive shortcut grid, rounded bottom navigation with selected-tab highlight.
- Search across permitted local modules, notices, events and subjects, with history and direct navigation.
- Native Android activity back stack, AndroidX back callback for unsaved changes, pull-to-refresh and swipeable directory tabs. Enable gesture navigation in Android system settings to test edge swipes.
- Local attendance records, consistent term/calendar totals, exam results, resources and timed quiz.
- Local message and admission drafts, notice and event publishing on the device, image document picker, and text export/share.
- Existing legacy staff/student tools and original branding retained. AI remains disabled without a school-authorized server.

## Technical scope and limitations
This is the revised submission source, not an APK that has been compiled and tested in this environment. No live school backend or production accounts were supplied. The existing local accounts and illustrative school records are retained for academic evaluation only; client-side role filtering is not a production security boundary. Local drafts are not transmitted, and published content remains on the device. Real authentication, server-enforced authorization, live chat, push notifications, school-approved content, official PDFs, complete administrative CRUD, and verified school contact details require additional implementation/configuration. Do not deploy with real student data. Earlier voice messages could not be reliably transcribed; the confirmed global search and system Back requirements are implemented in source.

The Android SDK and Gradle are unavailable in the current environment. Android compilation, runtime rendering, native gesture behavior, installation and 16 KB page-size compatibility have not been verified. No native libraries were intentionally added; verify the final APK and any transitive native libraries on a compatible device. See `VERIFICATION.md` for exact checks.
