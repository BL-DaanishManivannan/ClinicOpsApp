# ClinicOps

## Project Overview

ClinicOps is a console-based clinic management application for TownClinic.

The application replaces paper-based records and manages the complete lifecycle of a patient visit:

* Doctor onboarding
* Doctor scheduling
* Patient registration
* Appointment booking
* Audit logging
* Data persistence

---

# System Actors

## Clinic Administrator

Responsibilities:

* Manage doctors
* Bulk upload doctors
* View audit logs
* Manage persistent data

---

## Front Desk Executive

Responsibilities:

* Register patients
* Search doctors
* Book appointments
* View patient records

---

# Project Setup

## Repository Setup

Create GitHub repository:

```text id="zazk36"
ClinicOps
```

Required:

```text id="k0k1vb"
README.md
.gitignore
```

Initial Commit:

```text id="bwkh6i"
Initial project setup
```

---

# UC0: Project Bootstrap

## Goal

Create the initial application structure.

## Files

```text id="o3ahv0"
ClinicApp.java
ScannerHelper.java
AdminMenu.java
FrontDeskMenu.java
```

## Requirements

* Display welcome message
* Main menu loop
* Exit functionality
* Placeholder menus

## Commit

```text id="1ztg3k"
UC0: Setup ClinicOps project structure
```

---

# UC1: Console Menu System

## Goal

Role-based menu navigation.

## Main Menu

```text id="uqm9xv"
1. Admin
2. Front Desk Executive
3. Exit
```

## Admin Menu

```text id="zhqotv"
1. Doctor Entry
2. Bulk Entry
3. Audit Logs
4. Logout
```

## Front Desk Menu

```text id="pkmcbn"
1. Register Patient
2. Book Appointment
3. Logout
```

## Concepts

* Switch-case
* Menu loops
* RBAC
* Input validation

## Commit

```text id="gnmr92"
UC1: Implement console menu system
```

---

# UC2: Doctor Registration

## Goal

Register doctors manually.

## Doctor Fields

```text id="0mjlwm"
Name
Specialization
Experience
Shift
```

## Requirements

* Register 3 doctors
* Validate experience as integer
* Prevent empty input
* Display doctors list

## Admin Menu Update

```text id="rjexv2"
1. Doctor Entry
2. Bulk Entry
3. Audit Logs
4. Display Doctors
5. Logout
```

## Files Modified

```text id="84lxy8"
AdminMenu.java
ScannerHelper.java
```

## Commit

```text id="7ivc22"
UC2: Implement doctor registration
```

---

# UC3: Doctor Entity Refactor

## Goal

Replace primitive variables with objects.

## New File

```text id="vkn4x4"
Doctor.java
```

## Doctor Attributes

```text id="4c5nlt"
id
name
specialization
experience
shift
```

## Requirements

* Auto-generate IDs

Example:

```text id="m9s86r"
D0001
D0002
D0003
```

* Store doctors in ArrayList
* Implement toString()
* Display all doctors

## Concepts

* OOP
* Encapsulation
* Constructors
* ArrayList

## Commit

```text id="bgrf1l"
UC3: Refactor doctor management using Doctor class
```

---

# UC4: Enums for Shift & Specialization

## Goal

Prevent invalid values.

## New Files

```text id="pv8sq5"
Shift.java
Specialization.java
```

## Shift Enum

```text id="jlwmgn"
MORNING
EVENING
BOTH
```

## Specialization Enum

```text id="3o0s4o"
GENERAL_PHYSICIAN
INTERNAL_MEDICINE
ENDOCRINOLOGIST
CARDIOLOGIST
CHILD_SPECIALIST
GYNAECOLOGIST
```

## Requirements

* Doctor uses enums instead of String
* Generic enum selector helper
* Menu-driven enum selection

## Commit

```text id="f6h4n6"
UC4: Implement enums for shift and specialization
```

---

# UC5: Bulk Doctor Import

## Goal

Import doctors from CSV.

## New File

```text id="3ajynf"
FileHandler.java
```

## CSV Format

```csv id="hygwqj"
Name,Specialization,Experience,Shift
```

## Requirements

* Read CSV line-by-line
* Convert rows to Doctor objects
* Validate enum values
* Add all doctors to doctor list
* Update ID counter

## Concepts

* File I/O
* BufferedReader
* CSV Parsing
* Try-With-Resources

## Commit

```text id="r0t7a4"
UC5: Implement bulk doctor import from CSV
```

---

# UC6: OpenCSV Enhancement (Optional)

## Goal

Improve CSV import robustness.

## Requirements

* Skip invalid records
* Continue processing valid rows
* Duplicate detection

Duplicate Key:

```text id="9m3pjq"
Doctor Name
+
Experience
+
Specialization
```

## Commit

```text id="r4ljw9"
UC6: Improve bulk import using OpenCSV
```

---

# UC7: Patient Registration

## Goal

Register patients.

## New File

```text id="v23k63"
Patient.java
```

## Patient Attributes

```text id="uw6cc3"
id
name
gender
age
mobileNumber
```

## Requirements

* Auto-generate patient IDs

Example:

```text id="0x9w0t"
P0001
P0002
```

* Validate Indian mobile number
* View all patients

## Files Modified

```text id="qyy9z2"
Patient.java
FrontDeskMenu.java
ScannerHelper.java
```

## Concepts

* Regex validation
* OOP
* Data storage

## Commit

```text id="dx2a9v"
UC7: Implement patient registration
```

---

# Remaining User Stories

The document continues beyond UC7 and introduces:

```text id="3upq9i"
Appointment Booking
Doctor Search by Specialization
Slot Management (30-minute intervals)
Audit Logging
Persistence
Reporting
```

These should be extracted into separate UCs following the same pattern when implemented.

---

# Recommended Implementation Order

```text id="cs1a74"
UC0  Project Setup
UC1  Menu System
UC2  Doctor Registration
UC3  Doctor Entity Refactor
UC4  Enums
UC5  Bulk Import
UC6  OpenCSV Enhancement (Optional)
UC7  Patient Registration
UC8  Doctor Search
UC9  Appointment Booking
UC10 Slot Management
UC11 Audit Logging
UC12 Persistence
UC13 Reporting
```

## Final Commit

```text id="72p8w6"
Final: Complete ClinicOps implementation
```
