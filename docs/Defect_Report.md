# LearnPath STQA Defect Report

**Project Under Test:** LearnPath (MERN Stack Learning Management Platform)  
**Environment:** macOS (Apple Silicon), Node.js v24.8.0, MongoDB 7/8 (`localhost:27017`), Chrome 158 (Headless)  
**Test Cycle:** STQA Major Project Cycle 1 (`2026-12-08`)

| Defect ID | Module | Summary | Severity | Priority | Linked TC | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **DEF-01** | Authentication (`axiosClient.js`) | Failed login HTTP 401 triggers full page reload and wipes error alert banner | High | P1 (High) | TC-01 | Open |
| **DEF-02** | Admin Seed & Routing (`seedUsers.js` / `LoginPage.jsx`) | Seeded Admin user (`admin@test.com`) is redirected to `/onboarding` on login instead of `/admin` | High | P1 (High) | TC-06 | Open |
| **DEF-03** | Authorization (`AppRouter.jsx`) | Frontend `/admin*` and `/mentor*` routes lack client-side role guards for logged-in learners | Medium | P2 (Medium) | TC-06 | Open |
| **DEF-04** | Resource Library (`BrowseResourcesModal.jsx`) | Resource type filter dropdown omits `tutorial` type supported by Admin resource creation | Medium | P2 (Medium) | TC-CY-01 | Open |
| **DEF-05** | Learner Modules (`SkillProfilePage`, `LearningLogPage`, `MilestonesPage`) | Native blocking `window.alert()` / `window.confirm()` used instead of non-blocking `Toast` / `Modal` | Low | P3 (Low) | TC-03, TC-04, TC-05 | Open |
| **DEF-06** | Backend Model (`User.js`) | Duplicate Mongoose index warning emitted on `{ email: 1 }` during startup | Low | P3 (Low) | JM-01 | Open |

---

## Detailed Defect Descriptions

### DEF-01: Failed Login 401 Reloads `/login` and Erases Validation Error Message
- **Location:** `LearnPath/frontend/src/api/axiosClient.js` (lines 30–44) vs `LearnPath/backend/src/controllers/auth.controller.js` (lines 89–99)
- **Steps to Reproduce:**
  1. Open `http://localhost:5173/login`.
  2. Enter an existing learner email and an incorrect password.
  3. Click **Sign In**.
- **Expected Result:** `LoginPage` stays mounted without reloading and displays the inline `AlertCircle` banner: `"Invalid email or password."`
- **Actual Result:** The backend returns `401` with `"Invalid email or password."`, which does not match the interceptor's whitelist (`'incorrect password'`, `'password is incorrect'`, `'current password'`). Consequently `axiosClient` executes `window.location.href = '/login'`, reloading the page and clearing React `error` state.

### DEF-02: Seeded Admin Account Redirected to Learner Onboarding
- **Location:** `LearnPath/backend/src/scripts/seedUsers.js` (lines 11–16) and `LearnPath/frontend/src/pages/auth/LoginPage.jsx` (lines 26–37)
- **Steps to Reproduce:**
  1. Seed database using `node src/scripts/seedUsers.js`.
  2. Open `/login` and authenticate with `admin@test.com` / `password123`.
- **Expected Result:** Admin users do not require learner onboarding and should route directly to `/admin`.
- **Actual Result:** `hasCompletedOnboarding` defaults to `false`, causing `result.needsOnboarding === true` and redirecting the Admin to `/onboarding`.

### DEF-03: Missing Client-Side Role Guards on `/admin` & `/mentor` Routes
- **Location:** `LearnPath/frontend/src/routes/AppRouter.jsx` (lines 91–109)
- **Steps to Reproduce:**
  1. Authenticate as a `learner` account.
  2. Navigate directly to `http://localhost:5173/admin`.
- **Expected Result:** Learner should be redirected to `/dashboard` or an Access Denied screen without mounting `AdminDashboard`.
- **Actual Result:** `AppRouter` only checks `isAuthenticated`, mounts `AdminDashboard`, fires `GET /api/admin/analytics`, receives HTTP `403`, and triggers a native `alert('Failed to load analytics...')`.

### DEF-04: Filter Option Mismatch Between Admin Add Resource & Learner Browse Resources
- **Location:** `LearnPath/frontend/src/pages/admin/AddResourceModal.jsx` (lines 103–106) vs `LearnPath/frontend/src/pages/resources/BrowseResourcesModal.jsx` (lines 88–94)
- **Steps to Reproduce:**
  1. Create a resource of type `tutorial` in Admin Resources.
  2. Open Learner `/resources` -> **Browse Resources** -> Type filter dropdown.
- **Expected Result:** All admin-creatable resource types (`course`, `book`, `tutorial`, `video`) appear in the learner filter dropdown.
- **Actual Result:** `BrowseResourcesModal` lists `course`, `video`, `book`, `documentation`, `article`, omitting `tutorial`.

### DEF-05: Native Blocking Browser Dialogs (`alert`/`confirm`) Used in CRUD Flows
- **Location:** `SkillProfilePage.jsx` (line 53), `LearningLogPage.jsx` (line 38), `MilestonesPage.jsx` (lines 38, 50), `ResourceLibraryPage.jsx` (lines 39, 44, 51)
- **Expected Result:** Consistent non-blocking `Toast` notifications and `Modal` confirmation dialogs across all pages.
- **Actual Result:** Native `window.alert` / `window.confirm` blocks browser execution and degrades UX consistency.

### DEF-06: Duplicate Mongoose Schema Index on `User.email`
- **Location:** `LearnPath/backend/src/models/User.js`
- **Actual Result:** Backend startup logs `[MONGOOSE] Warning: Duplicate schema index on {"email":1} found.`
