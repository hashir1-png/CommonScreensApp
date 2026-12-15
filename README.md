# Hashir App - Android Application (Assignment 2 & 3)

## Overview
Hashir App is a comprehensive Android application developed using **Java and XML**. It combines the requirements of **Assignment 2** (Common screens, layouts, inputs, validation, explicit intents, themes) and **Assignment 3** (Adapters, Data Source Integration, Menus, Navigation Drawer, and Tab Navigation).

---

## Implemented Features

### 1. Assignment 2: Required Screens & Technical Requirements
- **Splash Screen (`SplashActivity`)**: Displays the app logo, name, and subtitle, with auto-navigation and "Get Started" button using explicit Intents.
- **Login Screen (`LoginActivity`):** Supports email/username and password input with validation. Includes links to Register and Forgot Password.
- **Register Screen (`RegisterActivity`):** Collects name, email, password, and confirm password with rigorous input validation (email matching, password length and matching).
- **Forgot Password Screen (`ForgotPasswordActivity`):** Accepts email and simulates password recovery.
- **Reset Password Screen (`ResetPasswordActivity`):** Accepts new password and confirmation with validation.
- **UI Layouts & Resources:** Implements `ConstraintLayout`, `LinearLayout`, and `GridLayout`. Uses default and alternative night-mode resources (`colors.xml`, `themes.xml`).

### 2. Assignment 3: Adapters, Data Integration, Menus & Navigation
- **Data Source Integration:** Connected to a local **SQLite Database (`DatabaseHelper`)** managing persistent student tasks and notes.
- **Adapters:**
  - `DashboardAdapter`: Custom `BaseAdapter` powering a `GridView` displaying dashboard modules with icons and text.
  - `TaskAdapter`: Custom `RecyclerView` adapter displaying SQLite database records.
- **Menus:**
  - **Options Menu:** Located in the app bar for application-level actions (Settings, About, Logout).
  - **Context Menu:** Long-press action on task items for Edit and Delete operations.
  - **Popup Menu:** Action button on each task card for item-specific actions (Share, View Details, Mark Favorite).
- **Navigation Components:**
  - **Navigation Drawer (`NavigationView` + `DrawerLayout`):** Accessible via hamburger icon or swipe gesture to navigate across app modules and logout.
  - **Tab Navigation (`TabLayout` + `ViewPager2`):** Smooth swiping and tab selection between Dashboard, Tasks & Data, and Profile sections.

---

## Navigation Flow
1. **App Launch** -> `SplashActivity` -> 2.5s delay or click -> `LoginActivity`
2. From `LoginActivity`:
   - Valid login -> `MainActivity` (Dashboard)
   - Register -> `RegisterActivity` -> returns to Login
   - Forgot Password -> `ForgotPasswordActivity` -> `ResetPasswordActivity` -> returns to Login
3. Inside `MainActivity`:
   - Switch between tabs (`Dashboard`, `Tasks`, `Profile`) using `ViewPager2` or `TabLayout`.
   - Access modules via Navigation Drawer.
   - Interact with SQLite data via `RecyclerView`, add new tasks via FAB, use context & popup menus.
   - Options menu in Toolbar for Settings, About, and Logout.
