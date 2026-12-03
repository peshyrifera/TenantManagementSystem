# Tenant Management Android App

A native Android application built with Kotlin and XML layouts to help a property manager record tenant details and view saved tenant records.

## Project overview

The app provides a simple dashboard and a tenant-record workflow. A user can enter a tenant's name, phone number and monthly rent, save the record locally, and view the saved records later.

## Features

- Login and registration screens for navigating into the app.
- Dashboard with options to add a tenant or view saved tenants.
- Tenant form validation: required tenant name, phone number containing 10–13 digits, and a rent amount greater than zero.
- Local tenant storage using Android SharedPreferences with JSON serialization.
- Tenant list view showing the tenant's name, phone number and monthly rent.
- A call action that opens the device dialler for the first displayed tenant.
- Fragment navigation using Android Navigation Component and Safe Args.

## Technology stack

- **Language:** Kotlin
- **Platform:** Android
- **User interface:** XML layouts, Android Views and View Binding
- **Navigation:** AndroidX Navigation Component
- **Local storage:** SharedPreferences and JSON
- **Build system:** Gradle (Kotlin DSL)

## Project structure

```text
app/
└── src/main/
    ├── java/com/example/tenantmanagementsystem/
    │   ├── LoginActivity.kt
    │   ├── RegisterActivity.kt
    │   ├── MainActivity.kt
    │   ├── DashboardFragment.kt
    │   ├── AddTenantFragment.kt
    │   ├── ViewTenantsFragment.kt
    │   ├── Tenant.kt
    │   └── TenantRepository.kt
    ├── res/
    │   ├── layout/
    │   ├── navigation/
    │   ├── menu/
    │   └── values/
    └── AndroidManifest.xml
```

## Getting started

### Requirements

- Android Studio
- Android SDK compatible with the project configuration
- An Android emulator or physical Android device

### Run the application

1. Clone this repository:
   ```bash
   git clone https://github.com/peshyrifera/TenantManagementSystem.git
   ```
2. Open the project in Android Studio.
3. Allow Gradle to sync and install any required Android SDK components.
4. Select an emulator or connect an Android device.
5. Run the `app` configuration.

## How the app works

1. Open the app and move through the login or registration screens.
2. From the dashboard, choose **Add Tenant**.
3. Enter the tenant's name, phone number and monthly rent.
4. Save the record. The app validates the fields and stores tenant details locally on the device.
5. Choose **View Tenants** to see the saved records.

## Storage and authentication notes

Tenant records are stored locally on the device with SharedPreferences; this project does not currently use a remote database or cloud synchronisation.

The login and registration screens currently provide a basic navigation flow. They do **not** implement account creation, password verification, or production-grade authentication. Do not use real passwords or sensitive tenant information with this demo version.

## Current limitations

- Tenant records are stored on one device and are not shared between users.
- There is no backend API or cloud database.
- The login and registration flow is a UI demonstration, not secure authentication.
- The current call action opens the dialler for the first tenant in the displayed list.
- The project has not yet been verified with an automated test suite after the latest code changes.

## Possible future improvements

- Add, edit and delete tenant records.
- Implement secure authentication.
- Add a database such as Room for structured local storage.
- Add rent-payment tracking and payment history.
- Add automated tests and input-validation tests.
- Add application screenshots and a short demonstration video.

## Author

**Patience Cicilia Rifera**

GitHub: [@peshyrifera](https://github.com/peshyrifera)

---

This project was developed as a learning project to practise Android application development with Kotlin, layouts, fragments, navigation and local data storage.
