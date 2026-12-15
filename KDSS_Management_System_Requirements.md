# KDSS Management System

### Mobile Application: Change Requests & Functional Requirements

**Define. Restrict. Build. Verify.**

A consolidated requirements document covering login-screen change requests, the four role-based portals (Student, Teacher, Admin, Parent), the role permission matrix, advanced features, and the recommended architecture.

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Portals](https://img.shields.io/badge/Portals-4-0A2540)
![Access](https://img.shields.io/badge/Access-Role--Based-blue)
![Security](https://img.shields.io/badge/Authorization-Server--Side-critical)
![Document](https://img.shields.io/badge/Document-Requirements-lightgrey)

---

## Table of Contents

1. [Mobile Application Change Requests](#1-mobile-application-change-requests)
2. [Student Portal](#2-student-portal)
3. [Teacher Portal](#3-teacher-portal)
4. [Admin Portal](#4-admin-portal)
5. [Parent Portal](#5-parent-portal)
6. [Role-Based Functionality Matrix](#6-role-based-functionality-matrix)
7. [Additional Advanced Features](#7-additional-advanced-features)
8. [Recommended System Architecture](#8-recommended-system-architecture)
9. [Overall Acceptance Criteria](#9-overall-acceptance-criteria)

---

## 1. Mobile Application Change Requests

The following changes are required on the login screen and portal navigation interface.

### 1.1 Update the Parent Portal Icon

- On the login screen, the Parent Portal icon currently uses a rectangular shape.
- Replace it with the same icon-container shape, size, style, and visual treatment used for the Student, Teacher, and Admin portals.
- Ensure all four portal icons are consistent, aligned, and visually balanced.

### 1.2 Move Online Admission to the Login Screen

- Display the Online Admission button on the main login screen so new applicants and parents can access it easily.
- Remove the Online Admission button from all other portals and internal portal screens where it is currently displayed.
- Online Admission should remain accessible without requiring an existing user account to log in.

### 1.3 Remove Portal Icons from Internal Screens

- Remove the portal-selection icons from the Student, Teacher, Admin, and Parent portal screens after a user has entered a portal.
- Keep portal selection available only where needed on the login screen.
- Do **not** remove the navigation icons or feature icons used for normal portal functions. This applies only to the portal-selection icons.

---

## 2. Student Portal

**Purpose:** Give students access to their own academic information, learning resources, attendance, assignments, and school updates.

| Feature | Function / Description |
|---|---|
| Dashboard | Display total enrolled subjects, attendance summary, and upcoming examinations |
| My Profile | Display the student's name, photograph, class, and roll number |
| Attendance | View daily attendance record |
| My Subjects | Display enrolled subjects |
| Timetable | Display daily and weekly class timetable |
| Assignments | View assignments and submit work |
| Exam Results | Display marks, grades, and percentage |
| Study Material | Access notes, PDF files, and lecture materials |
| Notifications | Display school announcements and important updates |
| Fee Status | Display paid fees, pending fees, and relevant fee information |
| Leave Application | Submit leave applications |
| Online Quiz | Chapter-wise quizzes for practice and assessment |
| Library | Display issued books and due dates |

### 2.1 Restricted Functions

- Must not view other students' private records.
- Must not access teachers' salary information.
- Must not access administrative settings.
- Must not create, edit, or delete student records.
- Must not view other students' examination marks.

---

## 3. Teacher Portal

**Purpose:** Support teaching activities, class management, attendance recording, assignment assessment, and communication with parents.

| Feature | Function / Description |
|---|---|
| Dashboard | Display assigned classes, total students, and pending tasks |
| My Profile | Display personal and professional information |
| My Classes | Display assigned classes |
| My Subjects | Display assigned subjects |
| Attendance Management | Record attendance for assigned students and classes |
| Assignment Management | Create assignments and review student submissions |
| Marks Management | Enter marks for assigned students and subjects |
| Exam Management | Manage examination marks and related academic information within permissions |
| Timetable | Display the teaching schedule |
| Study Material | Upload notes, PDFs, and other learning materials |
| Student Performance | Review academic progress of assigned students |
| Leave Application | Submit leave applications |
| Notifications | Display school updates and relevant notifications |
| Parent Communication | Communicate with parents or guardians of assigned students |

### 3.1 Restricted Functions

- Must not create or manage administrator accounts.
- Must not access the school's complete financial settings.
- Must not edit teacher or staff salary information.
- Must not access another teacher's private information.
- Must not change school-wide system settings.

---

## 4. Admin Portal

**Purpose:** The central control area of the School Management System. Authorized administrators manage academic, operational, financial, and user-management activities.

| Feature | Function / Description |
|---|---|
| Dashboard | Display key statistics: total students, teachers, and classes |
| Student Management | Add, view, update, and deactivate or delete student records per the data-retention policy |
| Teacher Management | Add and manage teacher accounts and records |
| Parent Management | Create and manage parent/guardian accounts and linked students |
| Class Management | Create and manage classes, grades, and sections |
| Subject Management | Add subjects and assign them to classes and teachers |
| Attendance Management | Monitor and manage attendance records |
| Fee Management | Manage fee structures, payments, outstanding dues, and receipts |
| Salary Management | Manage teacher and staff salary records with restricted financial permissions |
| Exam Management | Create examinations and manage schedules |
| Result Management | Manage, review, and publish student results |
| Timetable Management | Create and manage class and teacher timetables |
| Notice Board | Publish school announcements and notices |
| Admission Management | Review and manage new admission applications |
| Staff Management | Manage non-teaching staff records |
| Reports | Generate academic, attendance, and financial reports per access permissions |
| Library Management | Manage books, issue records, returns, and due dates |
| Transport Management | Manage transport routes, vehicles, and related information |
| User Roles | Assign roles and configure access permissions |
| System Settings | Configure school-wide application and system settings |

### 4.1 Security and Control Requirements

- Passwords must never be stored in plain text. Use secure authentication and password hashing where applicable.
- Full administrator access must not be assigned to every staff member. Use role-based access control.
- Permanent deletion of important records must require a confirmation step and follow an appropriate backup or retention policy.
- Sensitive reports and financial information must only be visible to authorized users.
- Administrative actions should be recorded in an audit log where appropriate.

---

## 5. Parent Portal

**Purpose:** Help parents and guardians monitor their own children's academic progress, attendance, fees, homework, and school activities.

| Feature | Function / Description |
|---|---|
| Dashboard | Overview of the linked child's academic performance and important updates |
| Child Profile | Display the student's basic information |
| Attendance | View the child's daily attendance record |
| Results | Display the child's examination marks and grades |
| Fee Details | Display paid fees, pending dues, and payment information |
| Fee Challan | View or download fee challans |
| Timetable | Display the child's class schedule |
| Homework | View homework assigned to the child |
| Assignment Status | Display the child's assignment submission status |
| Notifications | Display school announcements and important updates |
| Leave Application | Submit leave requests for the child |
| Teacher Communication | Communicate with the child's teachers through an authorized channel |
| Progress Report | Display academic progress and performance reports |
| Events | Display school events, activities, and important dates |
| Transport Tracking | Provide bus/transport information, where available |

### 5.1 Restricted Functions

- Must not view other students' records.
- Must not access teachers' salary information.
- Must not access administrative settings.
- Must not view other parents' personal information.
- Must not directly edit or change student marks.

---

## 6. Role-Based Functionality Matrix

Access should be limited to the user's authorized records and assigned responsibilities.

| Functionality | Student | Teacher | Admin | Parent |
|---|:---:|:---:|:---:|:---:|
| View Attendance | Yes | Yes | Yes | Yes |
| Mark Attendance | No | Yes | Yes | No |
| View Results | Yes | Yes | Yes | Yes |
| Enter Marks | No | Yes | Yes | No |
| Manage Students | No | Limited | Yes | No |
| Manage Teachers | No | No | Yes | No |
| View Fee Information | Yes | No | Yes | Yes |
| Manage Fees | No | No | Yes | No |
| Submit Assignments | Yes | No | No | No |
| Create Assignments | No | Yes | No | No |

> **Note:** "Limited" means teachers may access or manage only the students and classes assigned to them. "Yes" does not override other role-based restrictions.

---

## 7. Additional Advanced Features

### 7.1 AI-Based Performance Analysis

- Analyze students' examination results and attendance records.
- Identify subjects or topics where a student may need additional support.
- Provide understandable performance summaries to authorized students, teachers, parents, and administrators.
- AI-generated insights should support teachers and must not independently make high-impact academic decisions.

### 7.2 Push Notifications

- Send notifications about attendance updates, homework, assignments, fee reminders, examinations, and school announcements.
- Deliver notifications only to the relevant users and linked parent accounts.

### 7.3 Digital Student ID

- Generate a unique digital identity card for each student.
- Include a QR code linked to the student's authorized school record.
- Protect the QR code so it does not expose private student information to unauthorized people.

### 7.4 AI School Assistant

- Provide an AI-powered assistant to answer common school-related questions from students and parents.
- Use approved school information such as schedules, notices, policies, and general guidance.
- Do not expose private student, parent, teacher, or financial records through the assistant.

---

## 8. Recommended System Architecture

A shared backend and central database, presenting separate portals according to each user's role.

| Layer | Components / Responsibilities |
|---|---|
| Mobile Application | Student, Teacher, Admin, and Parent Portals |
| Authentication | Secure login, account verification, session management, and role identification |
| Backend / API | Business logic, data validation, role-based permissions, and communication between the app and database |
| Central Database | Student, teacher, parent, class, subject, attendance, fee, examination, result, and other school records |

### 8.1 Architecture and Access Principles

- All portals use the same central database through the backend or approved secure services.
- After login, the system identifies the user's role and opens the correct portal.
- Role-based access control ensures users can access only the information and functions they are authorized to use.
- Sensitive operations are validated by the backend, not protected only by hiding buttons in the mobile app.
- Maintain appropriate backups, error handling, and audit records for important administrative actions.

---

## 9. Overall Acceptance Criteria

- [ ] All four portal icons on the login screen have a consistent shape and visual style.
- [ ] The Parent Portal icon no longer appears as a rectangle if the other portal icons use a different shared shape.
- [ ] The Online Admission button is available on the login screen and removed from other portal screens.
- [ ] Portal-selection icons are not repeated inside the individual portal screens.
- [ ] Each portal displays only the features relevant to its role.
- [ ] Restricted functions and sensitive information are protected through server-side role-based permissions.
- [ ] The role-permission matrix and the four portal feature lists are implemented and tested.

---

**KDSS Management System**
*Consolidated Change Requests & Functional Requirements.*
