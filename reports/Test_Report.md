# Test Execution Report — Crowd-Funding Web Application (`crowd-funding-app-demo.vercel.app`)

## 1. Executive Summary

| Metric | Value |
| :--- | :--- |
| **Project Name** | Crowd-Funding Web Application (`CrowdFundingAppAutomationTesting`) |
| **Application Under Test (AUT)** | `crowd-funding-app` Live Deployment (`https://crowd-funding-app-demo.vercel.app/`) |
| **Test Suite** | `CrowdFunding App Automation Suite` (`src/test/resources/testng.xml`) |
| **Execution Start** | `2026-12-18T10:24:52 IST` |
| **Execution End** | `2026-12-18T10:26:57 IST` |
| **Total Duration** | `124,969 ms` (~2m 05s) |
| **Total Tests Run** | 6 |
| **Passed** | 6 |
| **Failed** | 0 |
| **Skipped** | 0 |
| **Pass Rate** | **100.0%** |

---

## 2. Test Environment

| Component | Version / Configuration |
| :--- | :--- |
| **Operating System** | Windows |
| **Java JDK** | `21.0.9` (LTS) |
| **Selenium WebDriver** | `4.55.0` |
| **TestNG** | `7.12.0` |
| **Browser** | Google Chrome (Headless mode: `--headless=new`, `1920x1080`) |
| **Frontend Hosting** | Vercel (`https://crowd-funding-app-demo.vercel.app/`) |
| **API Layer** | Relative `/api/*` endpoints on `crowd-funding-app-demo.vercel.app` |
| **Implicit Wait** | 5 seconds (`BaseTest.java`) |
| **Explicit Wait** | 12 seconds (`WebDriverWait` in `BaseTest.java`) |

---

## 3. Test Case Mapping (`TC01`–`TC06`)

| Test ID | Scenario | Automated Test Class & Method | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| **TC01** | Unauthenticated redirect & empty login validation | `LoginPageTest.verifyUnauthenticatedRedirectAndEmptyLoginValidation` | Root `/` redirects to `/user-login`; empty submit shows `"Please fill in all required fields."` | PASS |
| **TC02** | User sign-up & home page sections | `UserAuthAndHomeTest.verifyUserSignUpAndHomeSections` | New user registers via Sign Up tab, redirects to `/dashboard`, and `/` renders Hero (`Fund the Future.`), `#featured-projects`, and `#about` | PASS |
| **TC03** | Campaign discovery & Donate navigation | `CampaignDiscoveryTest.verifyFeaturedCampaignsAndDonateNavigation` | `#featured-projects` loads campaign cards (or empty state) and clicking `Donate Now` opens `/donate` | PASS |
| **TC04** | Create campaign & pending approval flow | `CreateCampaignTest.verifyCreateCampaignPendingApprovalFlow` | Submitting `/create-programme` displays `"Pending Admin Approval"` confirmation | PASS |
| **TC05** | Query form email validation & submission | `QueryFormValidationTest.verifyQueryFormInvalidEmailAndValidSubmission` | Invalid email shows `"Please enter a valid email address."`; valid submission shows `"Query Submitted Successfully!"` with tracking ID | PASS |
| **TC06** | Admin portal invalid & valid login | `AdminPortalTest.verifyAdminInvalidAndValidLoginFlow` | Invalid credentials show `"Invalid Admin User ID or Password."`; valid `ADMIN`/`ADMIN` opens `/admin` with `.admin-stats-grid` | PASS |

---

## 4. Detailed TestNG Execution Results

### 4.1 `LoginPageTest` (1/1 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyUnauthenticatedRedirectAndEmptyLoginValidation()` | 1 | PASS | 667 ms | Verified redirect to `/user-login`, title `crowd-funding-app`, Sign In/Sign Up tabs, and empty-fields error |

### 4.2 `UserAuthAndHomeTest` (1/1 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyUserSignUpAndHomeSections()` | 1 | PASS | 7,239 ms | Registered unique QA user on live site, verified `/dashboard` redirect, then verified `.hero-title`, `#featured-projects`, and `#about` |

### 4.3 `CampaignDiscoveryTest` (1/1 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyFeaturedCampaignsAndDonateNavigation()` | 1 | PASS | 29,274 ms | Verified `.campaign-card` rendering on `/` and navigation to `/donate` via `.btn-donate-card` (longer duration reflects live `/api/campaigns` latency) |

### 4.4 `CreateCampaignTest` (1/1 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyCreateCampaignPendingApprovalFlow()` | 1 | PASS | 4,610 ms | Submitted new campaign at `/create-programme` and observed `Pending Admin Approval` confirmation |

### 4.5 `QueryFormValidationTest` (1/1 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyQueryFormInvalidEmailAndValidSubmission()` | 1 | PASS | 5,848 ms | Verified invalid email rejection (`Please enter a valid email address.`) and successful submission with `.ticket-id` |

### 4.6 `AdminPortalTest` (1/1 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyAdminInvalidAndValidLoginFlow()` | 1 | PASS | 5,555 ms | Verified invalid login error and valid `ADMIN` login redirecting to `Admin Dashboard` (`/admin`) |
