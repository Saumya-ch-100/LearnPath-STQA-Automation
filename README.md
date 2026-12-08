# LearnPath — STQA Major Project (Automated Testing & Quality Assurance Suite)

Comprehensive Software Testing & Quality Assurance (STQA) automation framework and quality engineering portfolio built around **[LearnPath](https://github.com/Saumya-ch-100/LearnPath)**, a full-stack MERN (MongoDB, Express, React 18, Node.js) learning management platform supporting Learners, Mentors, and Administrators.

---

## Deliverables Checklist

| # | Deliverable | Implementation | Status |
| :--- | :--- | :--- | :--- |
| 1 | **Page Object Model (POM) & 6 Critical Selenium Scenarios** | [`selenium-pom-framework/`](./selenium-pom-framework) (Java 21, Selenium 4.27, TestNG, Maven) | 6 / 6 Passed |
| 2 | **1 Cypress E2E Scenario** | [`cypress-e2e/`](./cypress-e2e) (Cypress 13, API intercepts, persistence checks) | 1 / 1 Passed |
| 3 | **3 JMeter Load Test Scenarios** | [`jmeter-load-tests/`](./jmeter-load-tests) (Auth Load, Read Stress, Write Spike + HTML dashboards) | 3 / 3 Passed (0.00% err) |
| 4 | **Extent Reports** | [`selenium-pom-framework/reports/ExtentReport.html`](./selenium-pom-framework/reports/ExtentReport.html) | Generated |
| 5 | **Screenshots & Logging** | [`selenium-pom-framework/screenshots/`](./selenium-pom-framework/screenshots), [`selenium-pom-framework/logs/test-execution.log`](./selenium-pom-framework/logs/test-execution.log), [`cypress-e2e/cypress/screenshots/`](./cypress-e2e/cypress/screenshots) | Generated |
| 6 | **Defect Report** | [`docs/Defect_Report.md`](./docs/Defect_Report.md) & [`docs/Defect_Report.csv`](./docs/Defect_Report.csv) | 6 Real Defects Logged |
| 7 | **Requirements Traceability Matrix (RTM)** | [`docs/Traceability_Matrix.md`](./docs/Traceability_Matrix.md) & [`docs/Traceability_Matrix.csv`](./docs/Traceability_Matrix.csv) | 10 Requirements Mapped |
| 8 | **Jenkins CI/CD Pipeline** | [`Jenkinsfile`](./Jenkinsfile) (Multi-stage declarative pipeline) | Ready |
| + | **Google Sheets Submission Text** | [`docs/Google_Sheets_TestCases_and_LoadTest.md`](./docs/Google_Sheets_TestCases_and_LoadTest.md) | Ready |

---

## Repository Structure

```text
.
├── LearnPath/                       # Full-stack MERN Application Under Test
│   ├── backend/                     # Express + Mongoose REST API (:5050)
│   └── frontend/                    # React 18 + Vite + Tailwind UI (:5173)
├── selenium-pom-framework/          # Deliverable 1, 4, 5
│   ├── pom.xml
│   ├── testng.xml
│   ├── src/main/java/com/learnpath/stqa/
│   │   ├── pages/                   # BasePage, LoginPage, RegisterPage, OnboardingPage, DashboardPage, SkillsPage, LearningLogPage, MilestonesPage, AdminSkillsPage
│   │   └── utils/                   # ConfigReader, ExtentManager, LoggerUtil, ScreenshotUtil
│   ├── src/test/java/com/learnpath/stqa/
│   │   ├── base/BaseTest.java       # WebDriver lifecycle & API user provisioning
│   │   ├── listeners/ExtentTestListener.java
│   │   └── tests/                   # TC01 .. TC06
│   ├── reports/ExtentReport.html    # ExtentReports v5 Spark HTML Report
│   ├── screenshots/                 # Captured PNGs on Pass/Fail
│   └── logs/test-execution.log      # Log4j2 execution logs
├── cypress-e2e/                     # Deliverable 2
│   ├── cypress.config.js
│   └── cypress/e2e/learnpath_e2e.cy.js
├── jmeter-load-tests/               # Deliverable 3
│   ├── 01_auth_login_load.jmx
│   ├── 02_dashboard_read_stress.jmx
│   ├── 03_learning_logs_spike.jmx
│   └── results/                     # .jtl logs & JMeter HTML dashboard reports
├── docs/                            # Deliverables 6, 7 & Sheet exports
│   ├── Defect_Report.md / .csv
│   ├── Traceability_Matrix.md / .csv
│   └── Google_Sheets_TestCases_and_LoadTest.md
└── Jenkinsfile                      # Deliverable 8
```

---

## Prerequisites

- **Java 21** (`openjdk@21`) & **Maven 3.9+**
- **Node.js 18+** (tested on v24.8.0) & **npm**
- **MongoDB** running locally (`mongodb://localhost:27017/learnpath`)
- **Google Chrome** (for Selenium headless runs)
- **Apache JMeter 5.6+** (`brew install jmeter`)

---

## Running Locally

### 1. Start LearnPath Backend & Frontend
```bash
# Backend
cd LearnPath/backend
cp .env.example .env
npm install
node src/scripts/seedUsers.js
npm start

# Frontend (in a separate terminal)
cd LearnPath/frontend
cp .env.example .env
npm install
npm run dev -- --host 0.0.0.0 --port 5173
```

### 2. Run Selenium POM Suite (6 Scenarios + ExtentReport + Screenshots + Logs)
```bash
cd selenium-pom-framework
mvn clean test
```
Outputs:
- Report: `selenium-pom-framework/reports/ExtentReport.html`
- Screenshots: `selenium-pom-framework/screenshots/*.png`
- Logs: `selenium-pom-framework/logs/test-execution.log`

### 3. Run Cypress E2E Test
```bash
cd cypress-e2e
npm install
npm run cy:run
```

### 4. Run JMeter Load Tests (Non-GUI + HTML Dashboards)
```bash
cd jmeter-load-tests
mkdir -p results
jmeter -n -t 01_auth_login_load.jmx -l results/01_auth_login_load.jtl -e -o results/01_auth_report
jmeter -n -t 02_dashboard_read_stress.jmx -l results/02_dashboard_read_stress.jtl -e -o results/02_dashboard_report
jmeter -n -t 03_learning_logs_spike.jmx -l results/03_learning_logs_spike.jtl -e -o results/03_spike_report
```

---

## Automated Test Results Summary

### Functional Tests (Selenium POM + Cypress)
- **TC-01 (Selenium):** Protected route redirect, invalid login rejection, and valid learner login — **PASS**
- **TC-02 (Selenium):** New learner registration and 4-step onboarding setup flow — **PASS**
- **TC-03 (Selenium):** Add skill with proficiency levels, verify persistence, and delete skill — **PASS**
- **TC-04 (Selenium):** Create daily study log entry and verify persistence across reload — **PASS**
- **TC-05 (Selenium):** Create future-dated learning milestone and mark complete — **PASS**
- **TC-06 (Selenium):** Admin login and skill catalog creation + search — **PASS**
- **TC-CY-01 (Cypress):** Learner login, curated resource enrollment, and reload persistence — **PASS**

### Performance Tests (Apache JMeter 5.6.3)
| Scenario | Plan | Load Profile | Samples | Throughput | Avg Latency | Error % |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **JM-01** | `01_auth_login_load.jmx` | 30 threads × 3 loops (5s ramp) | 180 | 35.7 req/s | 53 ms | 0.00% |
| **JM-02** | `02_dashboard_read_stress.jmx` | 50 threads × 2 loops (5s ramp) | 450 | 88.9 req/s | 25 ms | 0.00% |
| **JM-03** | `03_learning_logs_spike.jmx` | 40 threads × 2 loops (2s ramp) | 240 | 117.6 req/s | 22 ms | 0.00% |

---

## Defects Identified

Six real defects were uncovered during testing and documented in [`docs/Defect_Report.md`](./docs/Defect_Report.md):
- **DEF-01 (High):** `axiosClient.js` 401 interceptor triggers a full reload on failed login (`Invalid email or password.`), wiping out the React error alert banner.
- **DEF-02 (High):** Seeded Admin user (`admin@test.com`) has `hasCompletedOnboarding: false`, causing initial login to redirect to `/onboarding` instead of `/admin`.
- **DEF-03 (Medium):** Frontend `/admin*` and `/mentor*` routes in `AppRouter.jsx` lack client-side role guards for authenticated learners.
- **DEF-04 (Medium):** `BrowseResourcesModal.jsx` filter dropdown omits `tutorial` type supported by Admin resource creation.
- **DEF-05 (Low):** Learner CRUD pages use native blocking `window.alert()` / `window.confirm()` instead of `Toast` / `Modal`.
- **DEF-06 (Low):** Mongoose emits duplicate schema index warning on `User.email` at startup.
