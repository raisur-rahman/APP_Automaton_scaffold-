\# Appium Mobile Test Scaffold (Generic, App-Agnostic)



A clean, \*\*app-agnostic\*\* Appium + TestNG scaffold you can reuse for \*\*any\*\* Android app.

Locators are \*\*blank placeholders\*\*—you fill them per app. Test data comes from simple \*\*JSON files\*\*.



\## ✨ What you get



\* \*\*Single BaseTest\*\* with:



&nbsp; \* Config-driven caps via `caps.json` (classpath or `-Dcaps.path`).

&nbsp; \* Allure attachments, auto screenshot on failure, console logs only.

\* \*\*Generic Page Objects\*\* with blank locators:



&nbsp; \* `pages/OnboardPage.java` (optional)

&nbsp; \* `pages/LoginPage.java`

&nbsp; \* `pages/SignupPage.java`

&nbsp; \* `pages/ForgetPasswordPage.java`

\* \*\*4 Step-style TestNG tests\*\*:



&nbsp; \* `OpenAppTest` – verify app opens \& onboarding flow

&nbsp; \* `SignupTest` – register a user (data from JSON)

&nbsp; \* `LoginTest` – login with valid creds (JSON)

&nbsp; \* `ForgotPasswordTest` – request reset with valid email

\* \*\*JSON data loaders\*\*:



&nbsp; \* `config/ConfigCaps.java` – loads `caps.json`

&nbsp; \* `config/CredentialsStore.java` – loads `credentials.json`



---



\## 🧱 Project Structure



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

│     └─ signup\_data.json

└─ testng.xml

```



---



\## 🛠 Prerequisites



\* Java 17+

\* Maven 3.8+

\* Appium Server (2.x recommended)

\* Android SDK / emulator or real device

\* (Optional) Allure CLI



---



\## ⚙️ Configure Capabilities



Place `caps.json` in `src/test/resources/`:



```json

{

&nbsp; "serverUrl": "http://127.0.0.1:4723",

&nbsp; "platformName": "Android",

&nbsp; "automationName": "UiAutomator2",

&nbsp; "deviceName": "sdk\_gphone64\_x86\_64",

&nbsp; "udid": "emulator-5554",



&nbsp; "appPath": "",            // or leave blank if using appPackage/appActivity

&nbsp; "appPackage": "",

&nbsp; "appActivity": "",



&nbsp; "newCommandTimeoutSec": 180,

&nbsp; "autoGrantPermissions": true,

&nbsp; "autoAcceptAlerts": true,

&nbsp; "noReset": true,

&nbsp; "fullReset": false

}

```



> You can override with: `-Dcaps.path=/full/path/to/caps.json`



---



\## 🔐 Test Data



\### `credentials.json`



```json

{

&nbsp; "valid": \[

&nbsp;   { "label": "default", "email": "user@example.com", "password": "P@ssw0rd123" }

&nbsp; ],

&nbsp; "invalid": \[

&nbsp;   { "label": "wrong\_password", "email": "user@example.com", "password": "badpass" }

&nbsp; ]

}

```



\### `signup\_data.json`



```json

{

&nbsp; "firstName": "John",

&nbsp; "lastName": "Doe",

&nbsp; "email": "john.doe+auto@example.com",

&nbsp; "phone": "01700000000",

&nbsp; "gender": "other",

&nbsp; "dobYear": "1999",

&nbsp; "dobMonthLabel": "Aug",

&nbsp; "dobDayLabel": "16",

&nbsp; "country": "Bangladesh",

&nbsp; "password": "P@ssw0rd123",

&nbsp; "passwordConfirm": "P@ssw0rd123"

}

```



---



\## 🧭 Fill Locators (Once Per App)



All POM classes ship with \*\*blank\*\* locators:



```java

private static final By EMAIL\_FIELD = AppiumBy.xpath(""); // <-- fill me

```



Map each locator to your app (XPath, accessibilityId, UiSelector, etc.).

Keep methods/signatures unchanged so tests remain reusable.



---



\## ▶️ Run Tests



1\. Start Appium:



```bash

appium

```



2\. Run the suite:



```bash

mvn clean test

```



3\. (Optional) Use a different caps file:



```bash

mvn clean test -Dcaps.path=env/qa/caps.json

```



---



\## 🧪 Test Suite (TestNG)



`testng.xml` already includes the 4 classes in order:



```xml

<suite name="Generic-Mobile-Smoke" verbose="1" parallel="false">

&nbsp; <test name="Smoke-Flow">

&nbsp;   <classes>

&nbsp;     <class name="tests.OpenAppTest"/>

&nbsp;     <class name="tests.SignupTest"/>

&nbsp;     <class name="tests.LoginTest"/>

&nbsp;     <class name="tests.ForgotPasswordTest"/>

&nbsp;   </classes>

&nbsp; </test>

</suite>

```



Run via Maven Surefire (configured in `pom.xml`) or your IDE’s TestNG runner.



---



\## 📊 Allure Reports



This scaffold adds Allure attachments (e.g., screenshots on failure).

Generate the report with:



```bash

mvn allure:serve

```



> This launches a local server with your latest test results.



---



\## 🧩 Extending



\* Add more pages with the \*\*same style\*\*: blank locators + explicit actions.

\* Add negative tests:



&nbsp; \* Invalid login (wrong password)

&nbsp; \* Forgot Password invalid email format

&nbsp; \* Signup validations (weak password, missing fields)

\* Add environment profiles by maintaining separate `caps.json` files per env and passing `-Dcaps.path`.



---



\## 🛟 Troubleshooting



\* \*\*`caps.json not found`\*\*

&nbsp; Ensure it’s under `src/test/resources/` or pass `-Dcaps.path=/path/to/caps.json`.



\* \*\*App doesn’t launch / `Session ID is null`\*\*

&nbsp; Verify `serverUrl`, `deviceName`, `udid`, and either `appPath` \*\*or\*\* `appPackage/appActivity`.



\* \*\*Locators failing\*\*

&nbsp; They ship blank—update them for your app screens (use Appium Inspector).



\* \*\*Allure not opening\*\*

&nbsp; Install Allure CLI or use the Maven plugin: `mvn allure:serve`.



---



\## 🙌 Contributing



\* Keep page methods \*\*app-agnostic\*\* (no hardcoded texts).

\* Prefer `accessibilityId` or stable selectors over brittle XPaths.

\* Keep JSON-driven data for easy updates.



---



\## 📄 License



MIT — do whatever, just don’t blame me if your toaster runs tests. ☕️🧪



---



\*\*Ready to go:\*\*



1\. Fill locators → 2) Update `caps.json` → 3) Adjust JSON test data → 4) `mvn clean test` → 5) `mvn allure:serve`



