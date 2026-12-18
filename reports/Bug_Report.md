# Bug Report — Crowd-Funding Web Application (`crowd-funding-app-demo.vercel.app`)

**Project:** Crowd-Funding Web Application (`CrowdFundingAppAutomationTesting`)  
**Repository:** `https://github.com/mishrasatyam01473-ai/crowd-funding-app`  
**Application Under Test:** `https://crowd-funding-app-demo.vercel.app/` (Live Vercel Deployment)  
**Reported Date:** 2026-12-18  
**Environment:** Windows, Java 21.0.9, Selenium WebDriver 4.55.0, TestNG 7.12.0, Google Chrome (Headless)

---

## Summary of Findings

| Bug ID | Summary | Severity | Priority | Status |
| :--- | :--- | :---: | :---: | :--- |
| **BUG-001** | Live `/api/admin/data` and admin mutation endpoints return HTTP 200 without authentication; passcodes stored in plaintext | Critical | High | Open (Verified Live) |
| **BUG-002** | `/api/login` auto-registers unknown emails without email format validation (`Login.jsx` uses `<form noValidate>`) | High | High | Open |
| **BUG-003** | `CreateProgramme` collects an Image URL (`name="image"`) that is never rendered on `IndexPage` `.campaign-card` | Medium | Medium | Open |
| **BUG-004** | Home page (`/`) is wrapped in `ProtectedRoute`, blocking unauthenticated visitors from browsing public campaigns | Medium | Medium | Open (Verified Live) |
| **BUG-005** | `DonationForm` uses blocking `window.alert()` dialogs and silently falls back to `campaignsList[0]` on direct `/donate` access | Low | Medium | Open |
| **BUG-006** | Live site `<title>` is raw package slug `crowd-funding-app` and `CreateProgramme` inputs lack `id`/`htmlFor` bindings | Low | Low | Open (Verified Live) |

---

## Detailed Bug Descriptions

### BUG-001: Unauthenticated Admin Endpoints & Plaintext Credential Storage (Verified on Live Site)
- **Severity:** Critical  
- **Priority:** High  
- **Module:** Backend Security / Administrator API (`https://crowd-funding-app-demo.vercel.app/api/admin/*`)  
- **Description:**  
  Administrative routes (`GET /api/admin/data`, `POST /api/admin/create`, `GET /api/admin/admins`, `PUT /api/admin/campaigns/:id/approve`, `PUT /api/admin/campaigns/:id/reject`, `DELETE /api/admin/campaigns/:id`) do not verify any session token, JWT, or authorization header. Additionally, `Admin.passcode` (default `"ADMIN"` / `"ADMIN"`) and `LoginData.passcode` are stored and compared in plaintext rather than hashed.
- **Steps to Reproduce:**  
  1. Send an unauthenticated HTTP `GET` request to `https://crowd-funding-app-demo.vercel.app/api/admin/data`.  
- **Expected Result:** Admin endpoints reject unauthenticated requests with `401 Unauthorized` / `403 Forbidden`, and passcodes are hashed at rest.  
- **Actual Result:** `GET https://crowd-funding-app-demo.vercel.app/api/admin/data` returns **HTTP 200** with full platform campaigns, donations, and statistics.

---

### BUG-002: `/api/login` Auto-Registers Unknown Emails Without Email Format Validation
- **Severity:** High  
- **Priority:** High  
- **Module:** User Authentication (`src/pages/Login.jsx` & `POST /api/login`)  
- **Description:**  
  `POST /api/login` automatically creates a new `LoginData` account whenever an email is not found in MongoDB instead of returning `401 Unauthorized`. Furthermore, unlike `/api/signup` (which validates `emailRegex`), neither `Login.jsx` (`<form noValidate>`) nor `/api/login` validates email format, allowing malformed strings (e.g., `"not-an-email"`) to be registered on Sign In.
- **Steps to Reproduce:**  
  1. Navigate to `https://crowd-funding-app-demo.vercel.app/user-login`.  
  2. Stay on the **Sign In** tab.  
  3. Enter `"not-an-email"` in `#mailid` and `"test1234"` in `#passcode`.  
  4. Click **Sign In to Dashboard** (`#auth-submit-btn`).  
- **Expected Result:** Sign In rejects unknown accounts (`401`) and rejects invalid email formats (`400`).  
- **Actual Result:** A new account is auto-created and redirected to `/dashboard`.

---

### BUG-003: Campaign Image URL Collected on Creation Is Never Displayed on Home Cards
- **Severity:** Medium  
- **Priority:** Medium  
- **Module:** Campaign Discovery / Creation (`src/pages/CreateProgramme.jsx`, `src/components/IndexPage.jsx`)  
- **Description:**  
  `CreateProgramme.jsx` provides an `Image URL` input (`name="image"`) and stores it in MongoDB, but `IndexPage.jsx` never renders an `<img>` element inside `.campaign-card`—only `title`, `description`, `creator`, progress bar, and stats are rendered.
- **Steps to Reproduce:**  
  1. Create a campaign at `https://crowd-funding-app-demo.vercel.app/create-programme` with a valid `Image URL`.  
  2. Approve the campaign in `/admin`.  
  3. View the campaign card on `/` (`#featured-projects`).  
- **Expected Result:** The campaign banner image is displayed on the campaign card (with a fallback if empty/broken).  
- **Actual Result:** The `image` field is ignored in `IndexPage.jsx`.

---

### BUG-004: Public Home Page (`/`) Is Blocked by `ProtectedRoute` (Verified on Live Site)
- **Severity:** Medium  
- **Priority:** Medium  
- **Module:** Client Routing (`src/App.jsx`)  
- **Description:**  
  The root route `/` (`IndexPage`), which displays **Featured Projects** and the **About Crowd-Fund** section, is wrapped in `<ProtectedRoute>`. Any unauthenticated visitor opening `https://crowd-funding-app-demo.vercel.app/` is immediately redirected to `/user-login` and cannot browse active campaigns or read about the platform before signing in.
- **Steps to Reproduce:**  
  1. Open a fresh browser session and navigate to `https://crowd-funding-app-demo.vercel.app/`.  
- **Expected Result:** Visitors can browse public active campaigns and the About section, while actions like `/create-programme`, `/dashboard`, and `/donation-history` remain protected.  
- **Actual Result:** Immediate redirect to `/user-login`.

---

### BUG-005: `DonationForm` Uses Native `window.alert()` and Auto-Selects First Campaign
- **Severity:** Low  
- **Priority:** Medium  
- **Module:** Donation Flow (`src/pages/DonationForm.jsx`)  
- **Description:**  
  When donor name is empty or donation amount is `<= 0`, `DonationForm.jsx` calls `alert(...)` instead of rendering an inline error banner like `Login.jsx` and `QueryForm.jsx`. Additionally, navigating directly to `/donate` without route state silently binds the form to `campaignsList[0]`.
- **Steps to Reproduce:**  
  1. Log in and navigate directly to `https://crowd-funding-app-demo.vercel.app/donate`.  
  2. Click the submit button without entering a donor name.  
- **Expected Result:** Inline validation message and explicit campaign selection prompt if no campaign was chosen.  
- **Actual Result:** Browser `window.alert()` popup appears, and the first active campaign is silently pre-selected.

---

### BUG-006: Generic `<title>` in `index.html` and Missing `id`/`htmlFor` in `CreateProgramme.jsx` (Verified on Live Site)
- **Severity:** Low  
- **Priority:** Low  
- **Module:** Accessibility & SEO (`index.html`, `src/pages/CreateProgramme.jsx`)  
- **Description:**  
  `https://crowd-funding-app-demo.vercel.app/` renders `<title>crowd-funding-app</title>` instead of a descriptive branded title. In `CreateProgramme.jsx`, form `<label>` elements omit `htmlFor` and `<input>`/`<textarea>` elements omit `id` attributes, reducing screen-reader accessibility and forcing CSS `name` attribute selectors in test automation.
- **Steps to Reproduce:**  
  1. Open `https://crowd-funding-app-demo.vercel.app/` and inspect `document.title`.  
  2. Navigate to `/create-programme` and inspect `<label>` and `<input>` elements.  
- **Expected Result:** Branded page title (e.g., `Crowd-Fund — Community Crowdfunding Platform`) and matching `htmlFor`/`id` pairs on all form controls.  
- **Actual Result:** Title is `crowd-funding-app`; form inputs lack `id` attributes.
