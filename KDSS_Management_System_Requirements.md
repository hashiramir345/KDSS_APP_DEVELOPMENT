**KDSS MANAGEMENT SYSTEM**

Mobile Application – Change Requests & Functional Requirements

_Prepared as a consolidated requirements document_

# 1. Mobile Application Change Requests

The following changes are required on the mobile application's login screen and portal navigation interface.

## 1.1 Update the Parent Portal Icon

- On the login screen, the Parent Portal icon currently uses a rectangular shape.
- Replace the rectangular shape with the same icon-container shape, size, style, and visual treatment used for the Student, Teacher, and Admin portals.
- Ensure that all four portal icons are consistent, aligned, and visually balanced.

## 1.2 Move Online Admission to the Login Screen

- Display the Online Admission button on the main login screen so that new applicants and parents can access it easily.
- Remove the Online Admission button from all other portals and internal portal screens where it is currently displayed.
- The Online Admission option should remain accessible without requiring an existing user account to log in.

## 1.3 Remove Portal Icons from Internal Screens

- Remove the portal-selection icons from the Student, Teacher, Admin, and Parent portal screens after a user has entered a portal.
- Keep portal selection available only where it is needed on the login screen.
- Do not remove the navigation icons or feature icons used for normal portal functions; this request applies only to the portal-selection icons.

# 2. Student Portal

Purpose: The Student Portal should provide students with access to their own academic information, learning resources, attendance, assignments, and school updates.

| **Feature**       | **Function / Description**                                                                    |
| ----------------- | --------------------------------------------------------------------------------------------- |
| Dashboard         | Display the total number of enrolled subjects, attendance summary, and upcoming examinations. |
| My Profile        | Display the student's name, photograph, class, and roll number.                               |
| Attendance        | Allow the student to view their daily attendance record.                                      |
| My Subjects       | Display the subjects in which the student is enrolled.                                        |
| Timetable         | Display the daily and weekly class timetable.                                                 |
| Assignments       | Allow students to view assignments and submit their work.                                     |
| Exam Results      | Display examination marks, grades, and percentage.                                            |
| Study Material    | Provide access to notes, PDF files, and lecture materials.                                    |
| Notifications     | Display school announcements and important updates.                                           |
| Fee Status        | Display paid fees, pending fees, and relevant fee information.                                |
| Leave Application | Allow students to submit leave applications.                                                  |
| Online Quiz       | Provide chapter-wise quizzes for practice and assessment.                                     |
| Library           | Display issued books and their due dates.                                                     |

## 2.1 Student Portal – Restricted Functions

- Students must not be able to view other students' private records.
- Students must not have access to teachers' salary information.
- Students must not be able to access administrative settings.
- Students must not be able to create, edit, or delete student records.
- Students must not be able to view other students' examination marks.

# 3. Teacher Portal

Purpose: The Teacher Portal should support teaching activities, class management, attendance recording, assignment assessment, and communication with parents.

| **Feature**           | **Function / Description**                                                                            |
| --------------------- | ----------------------------------------------------------------------------------------------------- |
| Dashboard             | Display the teacher's assigned classes, total students, and pending tasks.                            |
| My Profile            | Display the teacher's personal and professional information.                                          |
| My Classes            | Display the classes assigned to the teacher.                                                          |
| My Subjects           | Display the subjects assigned to the teacher.                                                         |
| Attendance Management | Allow teachers to record attendance for their assigned students and classes.                          |
| Assignment Management | Allow teachers to create assignments and review student submissions.                                  |
| Marks Management      | Allow teachers to enter marks for their assigned students and subjects.                               |
| Exam Management       | Allow teachers to manage examination marks and related academic information within their permissions. |
| Timetable             | Display the teacher's teaching schedule.                                                              |
| Study Material        | Allow teachers to upload notes, PDFs, and other learning materials.                                   |
| Student Performance   | Allow teachers to review the academic progress of their assigned students.                            |
| Leave Application     | Allow teachers to submit leave applications.                                                          |
| Notifications         | Display school updates and relevant notifications.                                                    |
| Parent Communication  | Allow teachers to communicate with the parents or guardians of their assigned students.               |

## 3.1 Teacher Portal – Restricted Functions

- Teachers must not be able to create or manage administrator accounts.
- Teachers must not have access to the school's complete financial settings.
- Teachers must not be able to edit teacher or staff salary information.
- Teachers must not be able to access another teacher's private information.
- Teachers must not be able to change school-wide system settings.

# 4. Admin Portal

Purpose: The Admin Portal is the central control area of the School Management System. Authorized administrators should be able to manage the school's academic, operational, financial, and user-management activities.

| **Feature**           | **Function / Description**                                                                                   |
| --------------------- | ------------------------------------------------------------------------------------------------------------ |
| Dashboard             | Display key school statistics, including total students, teachers, and classes.                              |
| Student Management    | Add, view, update, and deactivate or delete student records according to the school's data-retention policy. |
| Teacher Management    | Add and manage teacher accounts and records.                                                                 |
| Parent Management     | Create and manage parent or guardian accounts and their linked students.                                     |
| Class Management      | Create and manage classes, grades, and sections.                                                             |
| Subject Management    | Add subjects and assign them to relevant classes and teachers.                                               |
| Attendance Management | Monitor and manage school attendance records.                                                                |
| Fee Management        | Manage fee structures, payments, outstanding dues, and receipts.                                             |
| Salary Management     | Manage teacher and staff salary records with restricted financial permissions.                               |
| Exam Management       | Create examinations and manage examination schedules.                                                        |
| Result Management     | Manage, review, and publish student results.                                                                 |
| Timetable Management  | Create and manage class and teacher timetables.                                                              |
| Notice Board          | Publish school announcements and notices.                                                                    |
| Admission Management  | Review and manage new student admission applications.                                                        |
| Staff Management      | Manage non-teaching staff records.                                                                           |
| Reports               | Generate academic, attendance, and financial reports according to access permissions.                        |
| Library Management    | Manage library books, issue records, returns, and due dates.                                                 |
| Transport Management  | Manage school transport routes, vehicles, and related information.                                           |
| User Roles            | Assign roles and configure access permissions for system users.                                              |
| System Settings       | Configure school-wide application and system settings.                                                       |

## 4.1 Admin Portal – Security and Control Requirements

- Passwords must never be stored in plain text. Use secure authentication and password hashing where applicable.
- Full administrator access must not be assigned to every staff member. Use role-based access control.
- Permanent deletion of important records must require a confirmation step and should follow an appropriate backup or retention policy.
- Sensitive reports and financial information must only be visible to authorized users.
- Administrative actions should be recorded in an audit log where appropriate.

# 5. Parent Portal

Purpose: The Parent Portal should help parents and guardians monitor their own children's academic progress, attendance, fees, homework, and school activities.

| **Feature**           | **Function / Description**                                                            |
| --------------------- | ------------------------------------------------------------------------------------- |
| Dashboard             | Display an overview of the linked child's academic performance and important updates. |
| Child Profile         | Display the student's basic information.                                              |
| Attendance            | Allow parents to view the child's daily attendance record.                            |
| Results               | Display the child's examination marks and grades.                                     |
| Fee Details           | Display paid fees, pending dues, and payment information.                             |
| Fee Challan           | Allow parents to view or download fee challans.                                       |
| Timetable             | Display the child's class schedule.                                                   |
| Homework              | Allow parents to view homework assigned to the child.                                 |
| Assignment Status     | Display the child's assignment submission status.                                     |
| Notifications         | Display school announcements and important updates.                                   |
| Leave Application     | Allow parents or guardians to submit leave requests for the child.                    |
| Teacher Communication | Allow parents to communicate with the child's teachers through an authorized channel. |
| Progress Report       | Display the child's academic progress and performance reports.                        |
| Events                | Display school events, activities, and important dates.                               |
| Transport Tracking    | Provide school bus or transport information, where this service is available.         |

## 5.1 Parent Portal – Restricted Functions

- Parents must not be able to view other students' records.
- Parents must not have access to teachers' salary information.
- Parents must not be able to access administrative settings.
- Parents must not be able to view other parents' personal information.
- Parents must not be able to directly edit or change student marks.

# 6. Role-Based Functionality Matrix

The following matrix defines which portal roles may view or perform key operations. Access should be limited to the user's authorized records and assigned responsibilities.

| **Functionality**    | **Student** | **Teacher** | **Admin** | **Parent** |
| -------------------- | ----------- | ----------- | --------- | ---------- |
| View Attendance      | Yes         | Yes         | Yes       | Yes        |
| Mark Attendance      | No          | Yes         | Yes       | No         |
| View Results         | Yes         | Yes         | Yes       | Yes        |
| Enter Marks          | No          | Yes         | Yes       | No         |
| Manage Students      | No          | Limited     | Yes       | No         |
| Manage Teachers      | No          | No          | Yes       | No         |
| View Fee Information | Yes         | No          | Yes       | Yes        |
| Manage Fees          | No          | No          | Yes       | No         |
| Submit Assignments   | Yes         | No          | No        | No         |
| Create Assignments   | No          | Yes         | No        | No         |

**Note:** "Limited" means that teachers may access or manage only the students and classes assigned to them. "Yes" does not override other role-based restrictions.

# 7. Additional Advanced Features

## 7.1 AI-Based Performance Analysis

- Analyze students' examination results and attendance records.
- Identify subjects or topics in which a student may need additional support.
- Provide understandable performance summaries to authorized students, teachers, parents, and administrators.
- AI-generated insights should support teachers and should not independently make high-impact academic decisions.

## 7.2 Push Notifications

- Send notifications about attendance updates, homework, assignments, fee reminders, examinations, and school announcements.
- Deliver notifications only to the relevant users and linked parent accounts.

## 7.3 Digital Student ID

- Generate a unique digital identity card for each student.
- Include a QR code linked to the student's authorized school record.
- Protect the QR code so it does not expose private student information to unauthorized people.

## 7.4 AI School Assistant

- Provide an AI-powered assistant to answer common school-related questions from students and parents.
- Use approved school information, such as schedules, notices, policies, and general guidance.
- Do not expose private student, parent, teacher, or financial records through the assistant.

# 8. Recommended System Architecture

The application should use a shared backend and central database while presenting separate portals according to each user's role.

| **Layer**          | **Components / Responsibilities**                                                                                            |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------- |
| Mobile Application | Student Portal, Teacher Portal, Admin Portal, and Parent Portal.                                                             |
| Authentication     | Secure login, account verification, session management, and role identification.                                             |
| Backend / API      | Business logic, data validation, role-based permissions, and communication between the application and database.             |
| Central Database   | Store and organize student, teacher, parent, class, subject, attendance, fee, examination, result, and other school records. |

## 8.1 Architecture and Access Principles

- All portals should use the same central database through the backend or approved secure services.
- After login, the system should identify the user's role and open the correct portal.
- Role-based access control must ensure that users can access only the information and functions they are authorized to use.
- Sensitive operations should be validated by the backend, not protected only by hiding buttons in the mobile application.
- The system should maintain appropriate backups, error handling, and audit records for important administrative actions.

# 9. Overall Acceptance Criteria

1. All four portal icons on the login screen must have a consistent shape and visual style.
2. The Parent Portal icon must no longer appear as a rectangle if the other portal icons use a different shared shape.
3. The Online Admission button must be available on the login screen and removed from other portal screens.
4. Portal-selection icons must not be repeated inside the individual portal screens.
5. Each portal must display only the features relevant to its role.
6. Restricted functions and sensitive information must be protected through server-side role-based permissions.
7. The role-permission matrix and the four portal feature lists must be implemented and tested.