# Car Maintenance Tracker

An Android app for keeping vehicle maintenance records in one place.

**Development milestone:** 0.2  
**Updated:** November 23, 2026

## Project purpose

Vehicle owners need a way to keep track of services without searching through separate receipts and notes. This project organizes service descriptions, dates, mileage, and costs so previous maintenance is easier to review.

The project is intended for one person managing one vehicle. The current prototype provides a working service log. Vehicle details and upcoming maintenance targets are planned for a later update.

## Current features

- Home screen with navigation and a count of saved services.
- Add Service form for the service performed, date, mileage, and cost in USD.
- Input checks for required information, valid calendar dates, nonnegative whole-number mileage, and a nonnegative cost with up to two decimal places.
- Service History with records ordered by service date, newest first.
- Local SQLite storage, with saved records available after an app restart.

Completed-service dates must be today or earlier. Input-validation code is included; additional invalid-input testing is still planned.

## Technology

| Component | Tool or implementation |
| --- | --- |
| Development environment | Android Studio |
| Language | Kotlin |
| User interface | Jetpack Compose and Material 3 |
| Local storage | SQLite through SQLiteOpenHelper |
| Database work | Kotlin coroutines on an IO thread |
| Development testing | Android emulator |
| Planned source repository | Assigned GitHub Classroom repository |

The current screens, form validation, record model, and database helper are in `MainActivity.kt`. The app uses the project's existing theme.

## Run the project

1. Open the complete Android Studio project, using the folder containing its Gradle settings file.
2. Allow Gradle to sync and install any Android SDK components requested by Android Studio.
3. Select the app run configuration and an Android emulator or configured Android device.
4. Wait for the selected device to finish starting, then click Run.

The complete project includes its Gradle files, Android manifest, resources, and theme. `MainActivity.kt` is one source file within that project.

## Use the current prototype

1. Open Add Service from the Home screen.
2. Enter the service description and date in MM/DD/YYYY format.
3. Enter mileage as a whole number without commas.
4. Enter cost without a dollar sign or commas, such as `49.99`.
5. Tap Save Service.
6. Review the saved entry in Service History.
7. Use Back to Home to return to the main screen.

## Testing completed

The following manual emulator checks were completed on November 23, 2026:

| Check | Result |
| --- | --- |
| Build and launch the app in the emulator | Passed |
| Enter and save a service, then view it in Service History | Passed |
| Stop the app, run it again, and reopen Service History | Passed; the record remained saved |

Additional checks are planned for invalid input, multiple records, ordering by date, screen rotation, and a physical Android device.

## Current limitations and remaining features

- Vehicle information and current mileage are still placeholders.
- Upcoming Maintenance is not implemented and its button is disabled.
- Editing and deleting existing service records are not implemented.
- Records are stored locally; account login and cloud synchronization are not implemented.
- Physical-device testing and the final demonstration remain to be completed.

## Changes in this update

The project has progressed from an initial outline to a working prototype. This update adds the main screens, service entry, history, and SQLite storage. It also includes form validation and records the successful service-entry and restart tests.

## Version changelog

| Stage | Version | Date | Changes or planned work |
| --- | --- | --- | --- |
| Previous | 0.1 | November 23, 2026 | Created the initial project outline, proposed features, screens, and development plan. |
| Current | 0.2 | November 23, 2026 | Created and ran the Android Studio project. Added Home, Add Service, Service History, validation, and SQLite storage. Confirmed service saving and persistence after restarting the app. Prepared the README and updated outline. |
| Future | 0.3 planned | Not scheduled | Add vehicle information, current mileage, and upcoming maintenance targets. Expand testing. |
| Final | 1.0 planned | Final submission | Complete the planned features, testing, documentation, and physical-device demonstration. |

These versions identify development milestones. They do not indicate a change to the Android app's Gradle version settings.

## Project outline and submission status

The [project outline](Car_Maintenance_Tracker_Outline.md) contains the problem statement, screen plan, progress update, changes section, and version changelog.

The next submission steps are to publish the complete project and this README to the assigned GitHub Classroom repository, publish the outline as a Wiki, and submit a downloaded README copy with the direct GitHub README link. The code and README must be kept current through week 7 in preparation for the final Module 8 program submission.
