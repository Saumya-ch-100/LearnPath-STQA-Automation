# LearnPath — STQA Major Project (Full-Stack QA & CI/CD Automation Suite)

A complete **Software Testing & Quality Assurance (STQA)** automation and quality engineering project built for **[LearnPath](https://github.com/Saumya-ch-100/LearnPath)**, a full-stack **MERN** (MongoDB, Express.js, React 18, Node.js) Learning Management Platform supporting **Learners**, **Mentors**, and **Administrators**.

---

## Project & Live Links

| Resource | Link / Endpoint |
| :--- | :--- |
| **STQA Automation Repository** | https://github.com/Saumya-ch-100/LearnPath-STQA-Automation |
| **Original LearnPath App Repo** | https://github.com/Saumya-ch-100/LearnPath |
| **Live Deployed Frontend (Vercel)** | https://learnpath.vercel.app |
| **Live Deployed Backend API (Render)** | https://learnpath-97p7.onrender.com |
| **Local Frontend (Vite React UI)** | http://localhost:5173 |
| **Local Backend API (Express)** | http://localhost:5050/api |
| **Local Backend Health Check** | http://localhost:5050/api/health |
| **Local Jenkins Dashboard** | http://localhost:8080 |
| **Jenkins Pipeline Definition** | [`Jenkinsfile`](./Jenkinsfile) |
| **Extent HTML Report** | [`selenium-pom-framework/reports/ExtentReport.html`](./selenium-pom-framework/reports/ExtentReport.html) |
| **Defect Report** | [`docs/Defect_Report.md`](./docs/Defect_Report.md) ([CSV](./docs/Defect_Report.csv)) |
| **Traceability Matrix (RTM)** | [`docs/Traceability_Matrix.md`](./docs/Traceability_Matrix.md) ([CSV](./docs/Traceability_Matrix.csv)) |
| **Google Sheets Submission Text** | [`docs/Google_Sheets_TestCases_and_LoadTest.md`](./docs/Google_Sheets_TestCases_and_LoadTest.md) |

---

## STQA Deliverables Checklist

| # | Deliverable | Tech Stack & Location | Verified Result |
| :---: | :--- | :--- | :--- |
| **1** | **Page Object Model (POM) & 6 Critical Selenium Scenarios** | Java 21, Selenium 4.27, TestNG 7.10, Maven → [`selenium-pom-framework/`](./selenium-pom-framework) | **6 / 6 Passed** |
| **2** | **1 Cypress End-to-End Scenario** | Cypress 13, API Intercepts, Persistence Checks → [`cypress-e2e/`](./cypress-e2e) | **1 / 1 Passed** |
| **3** | **3 JMeter Load Test Scenarios** | Apache JMeter 5.6.3 (Load, Stress, Spike) → [`jmeter-load-tests/`](./jmeter-load-tests) | **3 / 3 Passed (`0.00%` Err)** |
| **4** | **Extent Reports** | ExtentReports v5 Spark HTML → [`ExtentReport.html`](./selenium-pom-framework/reports/ExtentReport.html) | Generated (6 embedded PNGs) |
| **5** | **Screenshots & Logging** | `TakesScreenshot` PNGs + Log4j2 → [`screenshots/`](./selenium-pom-framework/screenshots), [`test-execution.log`](./selenium-pom-framework/logs/test-execution.log), [`cypress/videos/`](./cypress-e2e/cypress/videos) | Captured & Verified |
| **6** | **Defect Report** | 6 Real Defects Logged → [`docs/Defect_Report.md`](./docs/Defect_Report.md) | Documented |
| **7** | **Requirements Traceability Matrix (RTM)** | Bidirectional Req ↔ Test ↔ Defect Map → [`docs/Traceability_Matrix.md`](./docs/Traceability_Matrix.md) | 10 / 10 Mapped |
| **8** | **Jenkins CI/CD Pipeline** | Declarative Pipeline → [`Jenkinsfile`](./Jenkinsfile) | Configured & Ready |

---

## Architecture & Repository Layout

```text
LearnPath-STQA-Automation/
├── package.json                         # One-command root runner (`npm start` boots backend + frontend)
├── Jenkinsfile                          # Deliverable 8: Full CI/CD pipeline (Boot -> Selenium -> Cypress -> JMeter -> Archive)
├── LearnPath/                           # Application Under Test (MERN Stack)
│   ├── backend/                         # Node.js + Express + Mongoose API (Port 5050)
│   └── frontend/                        # React 18 + Vite + Tailwind CSS UI (Port 5173)
├── selenium-pom-framework/              # Deliverables 1, 4 & 5
│   ├── pom.xml                          # Maven dependencies (Selenium 4.27, TestNG, ExtentReports, Log4j2)
│   ├── testng.xml                       # TestNG Suite + ExtentTestListener registration
│   ├── src/main/resources/
│   │   ├── config.properties            # baseUrl, apiUrl, headless flag, seeded admin credentials
│   │   └── log4j2.xml                   # Console + rolling file logging configuration
│   ├── src/main/java/com/learnpath/stqa/
│   │   ├── pages/                       # BasePage + 8 POM Page Classes (Login, Register, Onboarding, Dashboard, Skills, Logs, Milestones, AdminSkills)
│   │   └── utils/                       # ConfigReader, ExtentManager, LoggerUtil, ScreenshotUtil
│   ├── src/test/java/com/learnpath/stqa/
│   │   ├── base/BaseTest.java           # ThreadLocal ChromeDriver lifecycle & API user provisioning
│   │   ├── listeners/ExtentTestListener.java
│   │   └── tests/                       # TC01 .. TC06 test classes
│   ├── reports/ExtentReport.html        # Generated ExtentReports HTML dashboard
│   ├── screenshots/                     # Auto-captured PNG screenshots per test
│   └── logs/test-execution.log          # Log4j2 detailed execution log
├── cypress-e2e/                         # Deliverable 2
│   ├── cypress.config.js
│   └── cypress/e2e/learnpath_e2e.cy.js  # TC-CY-01 E2E resource enrollment + API intercept test
├── jmeter-load-tests/                   # Deliverable 3
│   ├── 01_auth_login_load.jmx           # JM-01: Concurrent Auth & Health Load Test
│   ├── 02_dashboard_read_stress.jmx     # JM-02: Authenticated Read-Heavy Stress Test
│   ├── 03_learning_logs_spike.jmx       # JM-03: Write-Spike Burst Test
│   └── results/                         # Raw .jtl metric CSVs (local HTML dashboards generated on run)
└── docs/                                # Deliverables 6, 7 & Submission Text
    ├── Defect_Report.md / .csv
    ├── Traceability_Matrix.md / .csv
    └── Google_Sheets_TestCases_and_LoadTest.md
```

---

## Prerequisites

- **Node.js 18+** (tested on `v24.8.0`) & **npm**
- **MongoDB** running locally (`mongodb://localhost:27017/learnpath`)
- **Java 21** (`openjdk@21`) & **Maven 3.9+**
- **Google Chrome** (for Selenium WebDriver)
- **Apache JMeter 5.6+** (`brew install jmeter`)
- **Jenkins LTS** (running locally at http://localhost:8080)

---

## Quick Start: Boot LearnPath (Frontend + Backend)

### First-Time App Setup (Only Once)
```bash
# 1. Backend setup & seed default Admin/Mentor users
cd LearnPath/backend
cp .env.example .env
npm install
node src/scripts/seedUsers.js

# 2. Frontend setup
cd ../frontend
cp .env.example .env
npm install
```

### Start Both Servers With One Command (From Repo Root)
```bash
cd /Users/saumya/Desktop/Code/STQA-Main-proj
npm start        # or: npm run dev
```
- **Frontend UI:** http://localhost:5173
- **Backend API:** http://localhost:5050/api/health
- **Seeded Admin Login:** `admin@test.com` / `password123`
- **Seeded Mentor Login:** `sarah.mentor@test.com` / `password123`

*(Or start manually in two terminals: `cd LearnPath/backend && npm start` and `cd LearnPath/frontend && npm run dev -- --host 0.0.0.0 --port 5173`.)*

---

## How to Run Each Test Suite

### 1. Selenium POM Suite (6 Scenarios + Extent Report + Screenshots + Logs)
Make sure LearnPath is running (`npm start`), then run:

```bash
# Set Java 21 on macOS (Homebrew OpenJDK 21)
export JAVA_HOME=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
export PATH="$JAVA_HOME/bin:/opt/homebrew/bin:$PATH"

cd selenium-pom-framework

# Run all 6 tests in headless Chrome (default)
mvn clean test

# Run with visible Chrome browser window (great for live Viva demos!)
mvn clean test -Dheadless=false

# Run a single test class
mvn test -Dtest=TC01_AuthLoginTest

# Run against a custom URL (e.g., Vercel deployment)
mvn test -DbaseUrl=https://learnpath.vercel.app
```
*Shortcut from repo root:* `npm run test:selenium`

**Outputs:**
- HTML Report: `selenium-pom-framework/reports/ExtentReport.html`
- Screenshots: `selenium-pom-framework/screenshots/*.png`
- Execution Logs: `selenium-pom-framework/logs/test-execution.log`

---

### 2. Cypress E2E Test
```bash
cd cypress-e2e
npm install          # first time only
npm run cy:run       # headless Electron run (outputs screenshot + MP4 video)
# or: npm run cy:open  # interactive Cypress UI runner
```
*Shortcut from repo root:* `npm run test:cypress`

---

### 3. Apache JMeter Load Tests (Non-GUI CLI + HTML Dashboards)
```bash
cd jmeter-load-tests
mkdir -p results

# JM-01: Auth & Health Load Test
jmeter -n -t 01_auth_login_load.jmx -l results/01_auth_login_load.jtl -e -o results/01_auth_report

# JM-02: Authenticated Dashboard Read Stress Test
jmeter -n -t 02_dashboard_read_stress.jmx -l results/02_dashboard_read_stress.jtl -e -o results/02_dashboard_report

# JM-03: Learning Logs Write Spike Test
jmeter -n -t 03_learning_logs_spike.jmx -l results/03_learning_logs_spike.jtl -e -o results/03_spike_report
```
Open `jmeter-load-tests/results/01_auth_report/index.html` (or `02_dashboard_report`, `03_spike_report`) in Chrome to view interactive latency/throughput graphs.

---

### 4. Jenkins CI/CD Pipeline Setup (`http://localhost:8080`)
This repository includes a complete [`Jenkinsfile`](./Jenkinsfile) with stages for **Checkout → Verify Toolchain → Boot LearnPath → Selenium POM → Cypress E2E → JMeter Load Tests → Cleanup & Archive**.

To run it in your local Jenkins server (`http://localhost:8080`):
1. Open **http://localhost:8080** and click **New Item**.
2. Enter name `LearnPath-STQA-Pipeline`, select **Pipeline**, and click **OK**.
3. Under **Pipeline → Definition**, select **Pipeline script from SCM**.
4. Set **SCM** to **Git**, **Repository URL** to `https://github.com/Saumya-ch-100/LearnPath-STQA-Automation.git`, and **Branch** to `*/main`.
5. Keep **Script Path** as `Jenkinsfile`, click **Save**, and click **Build Now**.

Jenkins will automatically publish JUnit test trend graphs (`target/surefire-reports/*.xml`) and archive `ExtentReport.html`, screenshots, logs, Cypress videos, and JMeter HTML reports under **Build Artifacts**.

---

## Executed Test Coverage & Results

### Automated Functional Scenarios (7 Tests)
| ID | Tool | Scenario | Status |
| :--- | :--- | :--- | :--- |
| **TC-01** | Selenium POM | Validate protected route redirect (`/dashboard` → `/login`), invalid login rejection (no JWT stored), and valid learner login | **PASS** |
| **TC-02** | Selenium POM | Verify new learner registration and 4-step onboarding setup flow | **PASS** |
| **TC-03** | Selenium POM | Add a new skill (`React`) with proficiency levels, verify persistence after refresh, and delete it | **PASS** |
| **TC-04** | Selenium POM | Create a daily study log entry (`90` min + notes) and verify persistence across reload | **PASS** |
| **TC-05** | Selenium POM | Create a future-dated learning milestone and toggle status to `Completed` | **PASS** |
| **TC-06** | Selenium POM | Authenticate as Admin (`admin@test.com`), create a new skill in Admin Skills catalog, and verify search | **PASS** |
| **TC-CY-01** | Cypress E2E | Sign in via UI, intercept `POST /api/auth/login` & `POST /api/enrollments`, enroll in `"The Complete React Developer Course"`, and verify reload persistence | **PASS** |

### JMeter Load Test Results
| ID | Plan | Load Profile | Samples | Throughput | Avg Latency | Error % |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **JM-01** | `01_auth_login_load.jmx` | 30 threads × 3 loops (5s ramp) | 180 | 35.7 req/s | 53 ms | **0.00%** |
| **JM-02** | `02_dashboard_read_stress.jmx` | 50 threads × 2 loops (5s ramp) | 450 | 88.9 req/s | 25 ms | **0.00%** |
| **JM-03** | `03_learning_logs_spike.jmx` | 40 threads × 2 loops (2s ramp) | 240 | 117.6 req/s | 22 ms | **0.00%** |

---

## Real Defects Discovered (`docs/Defect_Report.md`)

| Defect ID | Severity | Summary |
| :--- | :---: | :--- |
| **DEF-01** | High | Failed login HTTP `401` (`Invalid email or password.`) triggers full page reload in `axiosClient.js` and wipes the React error alert banner |
| **DEF-02** | High | Seeded Admin user (`admin@test.com`) has `hasCompletedOnboarding: false`, redirecting initial login to `/onboarding` instead of `/admin` |
| **DEF-03** | Medium | Frontend `/admin*` and `/mentor*` routes in `AppRouter.jsx` lack client-side role guards for authenticated learners |
| **DEF-04** | Medium | Learner `BrowseResourcesModal.jsx` type filter dropdown omits `tutorial` type supported by Admin resource creation |
| **DEF-05** | Low | Learner CRUD modules use native blocking `window.alert()` / `window.confirm()` instead of `Toast` / `Modal` components |
| **DEF-06** | Low | `User.js` schema emits duplicate Mongoose index warning on `{ email: 1 }` at backend startup |
