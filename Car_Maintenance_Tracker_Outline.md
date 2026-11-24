# Car Maintenance Tracker

Project Outline and Progress Update

Development milestone: 0.2  
Updated: November 23, 2026  
Status: Working prototype with service entry, service history, and local storage. GitHub publication is the next submission step.

## 1. Purpose and problem

The app addresses the difficulty of keeping vehicle maintenance information organized. Service dates, mileage, and costs can become scattered across receipts and notes, making previous work difficult to review. Car Maintenance Tracker provides one place to enter and retrieve these records.

The completed prototype supports maintenance records. Planned vehicle details and upcoming maintenance targets will extend that purpose as development continues.

## 2. Intended users and scope

The project is intended for an individual managing one vehicle. It uses simple forms and clearly labeled screens. The current version stores a single collection of maintenance records on the device. A vehicle profile and current-mileage field are still planned.

## 3. Features and current status

| Feature | Status |
| --- | --- |
| Home screen with navigation and saved-service count | Implemented |
| Add a service description, date, mileage, and cost | Implemented and manually checked in the emulator |
| View saved records in Service History | Implemented and manually checked in the emulator |
| Retain records after stopping and restarting the app | Confirmed in the emulator |
| Validate required fields, dates, mileage, and cost | Implemented; dedicated invalid-input tests remain |
| Save vehicle details and current mileage | Planned |
| Record upcoming maintenance dates or mileage targets | Planned |

## 4. Screens

| Screen | Current behavior |
| --- | --- |
| Home | Opens Add Service and Service History and displays a saved-service count. Vehicle details remain placeholders. |
| Add Service | Accepts maintenance details, validates the input, saves a record, and opens Service History. |
| Service History | Displays saved records with service date, mileage, and cost. Includes navigation to Home and Add Service. |
| Upcoming Maintenance | Planned. The home-screen button is currently disabled. |

## 5. Development tools and storage

- Android Studio: Project setup, development, building, and emulator testing.
- Kotlin: Application programming language.
- Jetpack Compose and Material 3: Screens, text fields, buttons, and navigation state.
- SQLite: Local service-record storage using SQLiteOpenHelper. Database operations run on a background IO thread.
- GitHub Classroom: Planned location for the complete Android Studio project and README.
- GitHub Wiki: Planned publication location for this outline.
- Testing: Development checks in the emulator, followed by testing and the required demonstration on a physical Android device.

## 6. Development plan

1. Create and run the Android Studio project. Completed.
2. Build Home, Add Service, and Service History with navigation. Completed.
3. Implement service entry and local storage. Completed.
4. Confirm that saved records remain after an app restart. Completed in the emulator.
5. Publish the current code and README to the assigned GitHub Classroom repository and publish the outline as a Wiki.
6. Add vehicle information, current mileage, and upcoming maintenance targets.
7. Test invalid input, multiple records, date ordering, screen rotation, and physical-device behavior.
8. Keep the README, outline, and changelog current through week 7 and prepare the final Module 8 program and semester-end demonstration.

## 7. Current progress and testing

The Android Studio project has been created and run in an emulator. A maintenance service can be entered, saved, and viewed in Service History. A saved record was still present after the app was stopped and run again.

| Manual check | Result |
| --- | --- |
| Launch the app in the emulator | Passed |
| Enter and save a service, then view it in Service History | Passed |
| Stop the app, run it again, and check Service History | Passed; the saved record remained |
| Reject blank fields, invalid dates, and invalid numeric input | Pending dedicated testing |
| Check multiple records, date ordering, and rotation | Pending |
| Run and demonstrate the app on a physical Android device | Pending |

The README and this updated outline are prepared for publication. Repository upload, the direct GitHub README link, and Wiki publication still need to be completed.

## 8. Changes since the previous outline

- Changed the project status from initial planning to a working prototype.
- Confirmed Kotlin and Jetpack Compose as the implementation tools.
- Selected and implemented SQLite for local maintenance-record storage.
- Completed the service form, service history, and navigation between the working screens.
- Added input validation and documented the successful manual checks.
- Moved service storage and history from future work into the current milestone.
- Kept vehicle information, upcoming maintenance, further testing, and GitHub publication on the remaining-work list.

## 9. Version changelog

| Stage | Version | Date | Changes or planned work |
| --- | --- | --- | --- |
| Previous planning | Unversioned | Before the initial outline | Discussed a car maintenance tracker as the app concept. |
| Previous outline | 0.1 | November 23, 2026 | Created the first written outline, proposed features, screen list, development plan, and changelog. |
| Current prototype | 0.2 | November 23, 2026 | Created and ran the Android Studio project; implemented service entry, history, validation, and SQLite storage; confirmed service saving and persistence after restart; prepared the README and updated outline. GitHub publication remains pending. |
| Future update | 0.3 planned | Not scheduled | Add vehicle information, current mileage, and upcoming maintenance targets. Complete additional validation and usability checks. |
| Final version | 1.0 planned | Final submission | Complete remaining features and testing, update the repository documentation, and prepare the physical-device demonstration. |

These version numbers describe project development milestones. Future entries are plans and will be updated with actual results as the work is completed.
