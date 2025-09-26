# Appium Mobile Test Scaffold (Generic, App-Agnostic)

A clean, **app-agnostic** Appium + TestNG scaffold you can reuse for **any** Android app.
Locators are **blank placeholders**—you fill them per app. Test data comes from simple **JSON files**.

## ✨ What you get

* **Single BaseTest** with:

  * Config-driven caps via `caps.json` (classpath or `-Dcaps.path`).
  * Allure attachments, auto screenshot on failure, console logs only.
* **Generic Page Objects** with blank locators:

  * `pages/OnboardPage.java` (optional)
  * `pages/LoginPage.java`
  * `pages/SignupPage.java`
  * `pages/ForgetPasswordPage.java`
* **4 Step-style TestNG tests**:

  * `OpenAppTest` – verify app opens & onboarding flow
  * `SignupTest` – register a user (data from JSON)
  * `LoginTest` – login with valid creds (JSON)
  * `ForgotPasswordTest` – request reset with valid email
* **JSON data loaders**:

  * `config/ConfigCaps.java` – loads `caps.json`
  * `config/CredentialsStore.java` – loads `credentials.json`

---

## 🧱 Project Structure

```
src
├─ test
│  ├─ java
│  │  ├─ base/
│  │  │  └─ BaseTest.java
│  │  ├─ config/
│  │  │  ├─ ConfigCaps.java
│  │  │  └─ CredentialsStore.java
│  │  ├─ pages/
│  │  │  ├─ OnboardPage.java
│  │  │  ├─ LoginPage.java
│  │  │  ├─ SignupPage.java
│  │  │  └─ ForgetPasswordPage.java
│  │  └─ tests/
│  │     ├─ OpenAppTest.java
│  │     ├─ SignupTest.java
│  │     ├─ LoginTest.java
│  │     └─ ForgotPasswordTest.java
│  └─ resources
│     ├─ caps.json
│     ├─ credentials.json
│     └─ signup_data.json
└─ testng.xml
```

---

## 🛠 Prerequisites

* Java 17+
* Maven 3.8+
* Appium Server (2.x recommended)
* Android SDK / emulator or real device
* (Optional) Allure CLI

---

## ⚙️ Configure Capabilities

Place `caps.json` in `src/test/resources/`:

```json
{
  "serverUrl": "http://127.0.0.1:4723",
  "platformName": "Android",
  "automationName": "UiAutomator2",
  "deviceName": "sdk_gphone64_x86_64",
  "udid": "emulator-5554",

  "appPath": "",            // or leave blank if using appPackage/appActivity
  "appPackage": "",
  "appActivity": "",

  "newCommandTimeoutSec": 180,
  "autoGrantPermissions": true,
  "autoAcceptAlerts": true,
  "noReset": true,
  "fullReset": false
}
```

> You can override with: `-Dcaps.path=/full/path/to/caps.json`

---

## 🔐 Test Data

### `credentials.json`

```json
{
  "valid": [
    { "label": "default", "email": "user@example.com", "password": "P@ssw0rd123" }
  ],
  "invalid": [
    { "label": "wrong_password", "email": "user@example.com", "password": "badpass" }
  ]
}
```

### `signup_data.json`

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe+auto@example.com",
  "phone": "01700000000",
  "gender": "other",
  "dobYear": "1999",
  "dobMonthLabel": "Aug",
  "dobDayLabel": "16",
  "country": "Bangladesh",
  "password": "P@ssw0rd123",
  "passwordConfirm": "P@ssw0rd123"
}
```

---

## 🧭 Fill Locators (Once Per App)

All POM classes ship with **blank** locators:

```java
private static final By EMAIL_FIELD = AppiumBy.xpath(""); // <-- fill me
```

Map each locator to your app (XPath, accessibilityId, UiSelector, etc.).
Keep methods/signatures unchanged so tests remain reusable.

---

## ▶️ Run Tests

1. Start Appium:

```bash
appium
```

2. Run the suite:

```bash
mvn clean test
```

3. (Optional) Use a different caps file:

```bash
mvn clean test -Dcaps.path=env/qa/caps.json
```

---

## 🧪 Test Suite (TestNG)

`testng.xml` already includes the 4 classes in order:

```xml
<suite name="Generic-Mobile-Smoke" verbose="1" parallel="false">
  <test name="Smoke-Flow">
    <classes>
      <class name="tests.OpenAppTest"/>
      <class name="tests.SignupTest"/>
      <class name="tests.LoginTest"/>
      <class name="tests.ForgotPasswordTest"/>
    </classes>
  </test>
</suite>
```

Run via Maven Surefire (configured in `pom.xml`) or your IDE’s TestNG runner.

---

## 📊 Allure Reports

This scaffold adds Allure attachments (e.g., screenshots on failure).
Generate the report with:

```bash
mvn allure:serve
```

> This launches a local server with your latest test results.

---

## 🧩 Extending

* Add more pages with the **same style**: blank locators + explicit actions.
* Add negative tests:

  * Invalid login (wrong password)
  * Forgot Password invalid email format
  * Signup validations (weak password, missing fields)
* Add environment profiles by maintaining separate `caps.json` files per env and passing `-Dcaps.path`.

---

## 🛟 Troubleshooting

* **`caps.json not found`**
  Ensure it’s under `src/test/resources/` or pass `-Dcaps.path=/path/to/caps.json`.

* **App doesn’t launch / `Session ID is null`**
  Verify `serverUrl`, `deviceName`, `udid`, and either `appPath` **or** `appPackage/appActivity`.

* **Locators failing**
  They ship blank—update them for your app screens (use Appium Inspector).

* **Allure not opening**
  Install Allure CLI or use the Maven plugin: `mvn allure:serve`.

---

## 🙌 Contributing

* Keep page methods **app-agnostic** (no hardcoded texts).
* Prefer `accessibilityId` or stable selectors over brittle XPaths.
* Keep JSON-driven data for easy updates.

---

## 📄 License

MIT — do whatever, just don’t blame me if your toaster runs tests. ☕️🧪

---

**Ready to go:**

1. Fill locators → 2) Update `caps.json` → 3) Adjust JSON test data → 4) `mvn clean test` → 5) `mvn allure:serve`
