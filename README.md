# Car Maintenance Tracker

**Final project outline**  
December 12, 2026

## I. Project description

**A.** I developed Car Maintenance Tracker as an Android service log for one vehicle. A driver can record work at the repair shop and look it up during a later visit.

**B.** Each entry keeps the service description, date, odometer reading, and cost together. The driver can close the app and return to the same records later.

## II. Problem addressed

**A.** A bank statement might show a $49.99 charge from a repair shop without identifying the work. If the receipt is at home, the driver may have no way to tell a mechanic when the oil was last changed or what the mileage was at the time.

**B.** With the log, the driver can look up an oil change recorded at 55,000 miles. If the odometer now reads 58,200, the driver can work out that 3,200 miles have passed since that service.

## III. Android platform

**A.** I built the app in Android Studio using Kotlin. The project supports Android devices starting at API level 24 and targets API level 37.

**B.** I chose local storage so a driver can save and review records even when a repair shop has poor cell reception. The app works without an account or an internet connection.

## IV. Front end and back end support

**A.** I used Jetpack Compose and Material 3 to build the front end. The Home screen offers two actions, **Add Service** and **Service History**. The form keeps the entered values visible when a driver needs to correct a mistake.

**B.** The back end runs on the device. I used `SQLiteOpenHelper` to manage the local SQLite database. Kotlin coroutines move database reads and writes off the main thread so the interface stays responsive.

**C.** Each service has a unique ID in the `service_records` table. The app stores costs as whole cents, so a $49.99 charge becomes 4,999 cents. It saves dates in year, month, and day order so they sort chronologically.

## V. Functionality

**A.** The driver taps **Add Service**, describes the work, and enters the service date, mileage, and cost. The form starts with today’s date so a driver can record a visit immediately.

**B.** The app checks all four fields before saving. The description must contain 1 to 100 characters. The date must be a real calendar date no later than today. Mileage must be a nonnegative whole number, and the cost must be nonnegative with at most two decimal places.

**C.** If an entry is invalid, a message above **Save Service** explains how to correct it. After a successful save, **Service History** opens so the driver can review the entry, add another service, or return home.

## VI. Design and wireframes

**A.** I placed **Add Service** and **Service History** on Home so the driver can start either task in one tap. **Upcoming Maintenance** appears in gray because that feature is still disabled.

![Three Android wireframes. Home shows one saved service. Add Service contains an oil change at 55,000 miles for $49.99. Service History shows the new oil change above an earlier tire rotation.](service-wireframes.png)

*Figure 1. Home, Add Service, and Service History show an example oil change from entry to review.*

**B.** The sample begins with one saved tire rotation. After the driver saves the oil change, **Service History** shows the newer visit first. Returning home brings the saved count to two.

## VII. Testing and results

**A.** On November 23, 2026, I launched the app on the Medium Phone API 37 emulator, entered a service, and saved it. When **Service History** opened, I confirmed that the new entry appeared.

**B.** I then stopped the app, launched it again, and reopened **Service History**. The same entry was still visible. This check confirmed that the record survived a restart.

**C.** I still need to test invalid entries, date ordering with several records, and screen rotation. For example, I would enter an older receipt last and check that it appears below the newer visit.

## VIII. Version history and future work

**A.** In my initial outline, service entry and storage were planned features. By Module 5, I could enter a service and retrieve it after restarting the app. The changelog tracks project milestones separately from the version name in Android Studio.

| Milestone | Date | Project changes |
| --- | --- | --- |
| 0.1  Planning | Nov 23, 2026 | I defined the problem, chose a single vehicle as the scope, and outlined the main screens. |
| 0.2  Module 5 | Nov 23, 2026 | I added the service form, validation, history, and SQLite storage. I verified that a saved entry survived an app restart. |
| Final outline | Dec 12, 2026 | The report documents the working screens, includes three wireframes, and summarizes the emulator results. |
| 0.3  Planned | Future work | The next update would add vehicle details, current mileage, and service targets by date or mileage. |
| 1.0  Planned | Future work | The original plan calls for broader testing, updated documentation, and a demonstration on a physical Android device. |

**B.** The current app records mileage at each service. The vehicle profile and current odometer reading on Home are still placeholders. A future update could use a current reading to show how far the driver is from a mileage target.

**C.** During the demonstration on a physical Android device, I plan to add a service and restart the app. I will then show the saved record and the updated count on Home.

## Project files

[Earlier project outline](https://github.com/thailer1/car-maintenance-tracker/blob/9f73452a55e1f54e780d76e3672dbaa3ba98d40f/Car_Maintenance_Tracker_Outline.md) · [Kotlin source](app/src/main/java/com/example/carmaintencetracker/MainActivity.kt) · [Build settings](app/build.gradle.kts)

## Running the app

1. Open the full project in Android Studio from the folder containing `settings.gradle.kts`. The project needs its Android resources in `app/src/main/res` and its Kotlin `ui/theme` package.
2. Let Gradle sync, select the `app` configuration and a compatible emulator or Android device, then click **Run**.
3. Tap **Add Service**, enter the four values shown in Figure 1, and tap **Save Service**. Review the entry in **Service History**. The tire rotation in the figure is an example of a previously saved entry.
