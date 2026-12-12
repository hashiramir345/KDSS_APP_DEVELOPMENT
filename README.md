# KDSS_APP_DEVELOPMENT
I Build for KDSS School for Andriod APP. That make sure to work frequently and faster work for Students.
# MOBILE APPLICATION DEVELOPMENT — PROJECT PROPOSAL
**KDSS Kahuta: Official School Management & Parent Portal App
Submitted By: Muhammad Hashir (BSCS)	Institution: Kahuta Institute of Computer Sciences (KICSIT)
Target Client: Khudadad Schooling System (KDSS), Kahuta	Reference Portal: https://www.kdsskahuta.com/**



# 1. PROBLEM STATEMENT
Khudadad Schooling System (KDSS) Kahuta manages admissions, exam updates, and smart syllabi via kdsskahuta.com. However, parents and students lack push notifications for urgent alerts, interactive academic self-assessment tools, direct teacher-parent messaging, a centralized archive of past-out alumni achievements, and an easy mobile portal for school administration to publish event photography directly from campus.
# 2. PROPOSED INTERACTIVE SOLUTION
I propose building a feature-rich, interactive native Android Mobile Application for KDSS Kahuta. Beyond digitizing online admissions and notices, the app introduces live attendance tracking, chapter-wise practice quizzes, real-time teacher-parent Q&A, a searchable Present & Alumni Student Directory, and an Admin Event Photo Upload Portal.
# 3. KEY MODULES & INTERACTIVE FEATURES
•	Present & Past-Out Alumni Directory: Searchable student database segmented into Current Classes and Past-Out Alumni batches, showcasing board results, roll numbers, and top achievers.
•	Admin Events & Photo Upload Portal: Dedicated principal/staff panel to upload photos from Annual Sports Day, Science Fairs, and Independence Day directly to the live Events Gallery.
•	Interactive Attendance & Result Tracker: Circular progress rings, color-coded monthly attendance calendars, and subject-wise exam result cards with roll-number lookup.
•	Smart Syllabus & Chapter MCQs Quiz: Class-wise downloadable smart syllabus PDFs (9th & 10th) paired with timed, interactive chapter MCQs quizzes offering instant scoring.
•	Teacher-Parent Live Q&A & Push Alerts: In-app inquiry chat box for parents alongside instant Firebase Cloud Messaging (FCM) push notifications, online admission, and career forms.
# 4. PROPOSED TECHNOLOGY STACK
Frontend & Interactive UI	Android Studio (Java / Kotlin), Material Design 3, RecyclerView Grids, Interactive Charts/Calendars
Backend & Cloud Storage	Google Firebase (Cloud Firestore for student/alumni records, Firebase Storage for event photos & PDFs)
Auth & Push Notifications	Firebase Authentication (Role-based Admin/Student login) & Firebase Cloud Messaging (FCM)
Testing & Deliverable	Verified on Android 10+ physical devices; delivered as signed APK/AAB with full source code
# 5. EXPECTED OUTCOME
This project delivers an authentic, production-ready mobile ecosystem for Khudadad Schooling System, Kahuta—preserving student and alumni legacies while strengthening daily engagement between teachers, parents, and students.

Student Signature: _______________________
Muhammad Hashir (BSCS – KICSIT)
	
Supervisor Approval: _______________________
Department of Computer Science



# till working in feature 
Like Student Portal , Teacher Portal , Admin Portal
and also work on build ai model coming soon......



KDSS Kahuta 3.1: Firebase & School Assistant

Native Android (Java/XML) school portal for Admin, Teacher, Student and Parent users, backed by Firebase Cloud Functions, Authentication and Firestore. Package: com.kdss.portal.

Status: source code for testing. This is not a certified production release and no prebuilt APK is included. Do not use it with real school data until integration, permission and device tests pass.

Contents
Features
Requirements
Android setup
Run with Firebase emulators
Connect the app to the emulators
App Check and Gemini
Staging and live deployment
User workflow
Troubleshooting
Documentation and remaining work
Features
Role-based login and dashboards with a navy, white and gold theme
Private records served only through authenticated Cloud Functions
Attendance, marks, assignments, fees, leave requests and messaging
Online admission and teacher applications
School Assistant with voice input and server-side chat history
Requirements
Tool	Version
Android Studio	with SDK Platform 35 and Build Tools
Gradle JDK (Android build)	17 (AGP 8.7.3, Gradle 8.9 wrapper)
Java on PATH (emulators)	21 or newer
Node.js	22
Firebase CLI	current release

Java source compatibility is 11.

Android setup
Clone the repository and open the folder containing settings.gradle.kts in Android Studio.
Set Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK to JDK 17.
Add your Firebase client config as app/google-services.json. Register the Android app com.kdss.portal and its signing fingerprints in that Firebase project.
Sync Gradle, then build:
powershell
.\gradlew.bat clean :app:assembleDebug :app:testDebugUnitTest

The APK is written to app/build/outputs/apk/debug/app-debug.apk. Run :app:lintDebug separately.

Run with Firebase emulators

Install dependencies and run the backend tests:

powershell
cd functions
npm ci
npm test
cd ..

Start the emulators and keep this window open:

powershell
firebase emulators:start --only "auth,firestore,functions"
Service	Port
Authentication	9099
Firestore	8080
Functions	5001
Emulator UI	4000
Seed test accounts

In a second PowerShell window, from the project folder:

powershell
$env:FIREBASE_AUTH_EMULATOR_HOST='127.0.0.1:9099'
$env:FIRESTORE_EMULATOR_HOST='127.0.0.1:8080'
$env:GCLOUD_PROJECT='kdss-school-management'
$env:KDSS_SEED_PASSWORD=Read-Host 'Temporary emulator password (12+ characters)'
node functions\seed-emulator.js
Remove-Item Env:KDSS_SEED_PASSWORD
Portal	Campus ID
Student	STU-101
Teacher	TCH-201
Parent	PARENT
Administrator	ADM-001

The seed script refuses to run against live Firebase. The student belongs to class C10A with subject MATH10, and the teacher and parent are linked. No academic records are created; enter test data through the app.

Emulator data is normally cleared when the emulators stop, so seed again after each restart.

Connect the app to the emulators

Debug builds use live Firebase unless kdssEmulatorHost is set in gradle.properties.

Android Studio emulator:

properties
kdssEmulatorHost=10.0.2.2

Physical phone over USB:

properties
kdssEmulatorHost=127.0.0.1
powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
9099,8080,5001 | ForEach-Object { & $adb reverse "tcp:$_" "tcp:$_" }
& $adb reverse --list

Sync Gradle and reinstall the app after changing the host. Repeat adb reverse after every USB reconnect.

Do not commit your kdssEmulatorHost value. Cleartext HTTP is enabled only in debug builds. Release builds always use live HTTPS.

App Check and Gemini
Debug builds use the Firebase debug App Check provider. Register the token shown in Logcat under App Check > Manage debug tokens and keep it private.
Release builds use Play Integrity. Register the real signing fingerprints and verify attestation.
App Check is enforced on every callable function.

For general assistant questions in local testing, create functions/.secret.local:

GEMINI_API_KEY=your_key_here

Restart the Functions emulator. Questions about records (attendance, fees and so on) are calculated on the server without a Gemini request. GEMINI_MODEL defaults to gemini-2.5-flash. Gemini quotas and charges depend on your account.

Staging and live deployment

Only after local tests pass. Back up any existing database and functions first, and use a separate staging project.

Enable Email/Password Auth, Firestore and App Check. Cloud Functions requires the Blaze plan.
Put AUTH_WEB_API_KEY (and optionally GEMINI_MODEL) in functions/.env.<project-id>.
Set the Gemini secret:
powershell
firebase functions:secrets:set GEMINI_API_KEY --project <staging-project-id>
Test, then deploy with authorization:
powershell
cd functions
npm ci
npm test
cd ..
firebase deploy --only "functions,firestore:rules" --project <staging-project-id>

The runtime service account needs Firebase Admin/Auth and Firestore permissions, including creating custom tokens. Never put Admin SDK credentials in the Android app.

Existing users need a users/{firebaseUid} document matching their Auth account, role and Campus ID. See docs/DATA_MODEL.md. The first admin must be created by an authorized Firebase operator.

User workflow
Role	Can do
Admin	Create classes and subjects, provision accounts, approve applications, manage account access
Teacher	Create assignments, mark attendance, enter draft marks, share resources, message linked parents
Student	View own records, submit work references, take the practice quiz
Parent	View linked children, request leave, communicate with teachers

All roles can use the School Assistant. The backend enforces role and relationship access.

Troubleshooting
Problem	Fix
PowerShell says running scripts is disabled	Use firebase.cmd and npm.cmd
Could not spawn java -version	Install JDK 21 or newer and reopen the terminal
Cannot find module 'firebase-functions'	Run npm ci in functions/
Login shows a deadline or INTERNAL error	Check the emulators are running and adb reverse --list shows all three ports
Cannot read properties of undefined (reading 'serverTimestamp')	Import FieldValue from firebase-admin/firestore instead of using admin.firestore.FieldValue

Function errors are written to firebase-debug.log and the emulator window.

Documentation and remaining work
VERIFICATION.md: checks performed
docs/REQUIREMENTS_STATUS.md: implemented and pending items
docs/DATA_MODEL.md: data schema and migration
docs/DEVICE_TEST_PLAN.md: acceptance tests

Still needing work: file attachments, multi-image gallery uploads, school-specific syllabus and quiz content, PDF fee challans, secure QR verification, push notifications (FCM), live transport tracking, migration of old device-only records, friendlier record selectors and full pagination.

Keep a backup of the old installation and source before migrating.
