
# 🌐 Web Automation Scaffold
*A plug-and-play Page Object Model scaffold using **Aquality Selenium + TestNG + Allure**.*

This repo gives your team a modern, minimal foundation to start UI tests on **any website** in minutes.

---

## ✨ What you get

- **Aquality Selenium**: stable element handling, built-in waits, clean logging.
- **Selenium WebDriver** under the hood.
- **TestNG**: simple test structure & annotations.
- **Allure**: beautiful, interactive HTML reports.
- **JSON configs**: drop-in per-project changes without touching code.

---

## 📦 Project layout

```

src/test/java/
base/
BaseTest.java            # Starts/stops browser, opens baseUrl
pages/
BasePage.java            # Reusable helpers: click, type, waits, jsClick, etc.
LoginPage.java           # Scaffolding (locators empty on purpose)
ForgotPasswordPage.java  # Scaffolding (locators empty on purpose)
tests/
SmokeTests.java          # Generic tests that run on any site
LoginTests.java          # Disabled until you fill locators
ForgotPasswordTests.java # Disabled until you fill locators

src/test/resources/
settings.json              # Aquality browser settings: ✅ DO NOT CHANGE
appsettings.json           # Your site URL (baseUrl) — set this
creds.json                 # Your test creds — adjust for each target site

pom.xml                      # Dependencies for Aquality + TestNG + Allure

````

---

## 🛠 Prerequisites

- **JDK 17+**
- **Maven 3.8+**
- Chrome installed (latest stable)

---

## ⚙️ Configuration

### 1) `settings.json` — **Aquality config**  
> **Do not change this file.** It’s read by Aquality to configure the browser/driver/timeouts.  
*(Only advanced users should edit it.)*

```json
{
  "isRemote": false,
  "remoteConnectionUrl": "",
  "browser": "chrome",
  "timeouts": { "implicit": 0, "explicit": 20, "pageLoad": 60, "script": 30 },
  "logger": { "level": "info" }
}
````

### 2) `appsettings.json` — **Your base URL**

> Put the website you want to test here. The tests will open this URL.

```json
{
  "baseUrl": "https://the-internet.herokuapp.com/"
}
```

### 3) `creds.json` — **Your test credentials**

> **Adjust this for your target website.** Use a safe, non-prod test account.

```json
{
  "email": "qa.tester@example.com",
  "userId": "test-user-001",
  "password": "ChangeMe123!"
}
```

---

## 🚀 Quick Start (5 minutes)

1. **Set target site**

    * Edit `src/test/resources/appsettings.json` → update `"baseUrl"` to your site.

2. **(Optional) Update creds**

    * Edit `src/test/resources/creds.json` to match your test user.

3. **Run generic tests** (work on any site)

   ```bash
   mvn clean test
   ```

   You should see `SmokeTests` run and pass (title not empty, URL looks valid).

4. **See Allure Report**

   ```bash
   mvn allure:serve
   ```

   An interactive report opens in your browser.

5. **Wire a real page (when ready)**

    * Open `pages/LoginPage.java` and fill the empty locators with real selectors from your site (see locator tips below).
    * Flip `@Test(enabled = false)` to `@Test(enabled = true)` in `LoginTests.java` / `ForgotPasswordTests.java`.

---

## 🧩 How to adapt to a new website

### A) Fill the locators (scaffold is ready)

**LoginPage.java** (example — replace the `""` values):

```java
private static final By USERNAME = By.cssSelector("#username");         // was ""
private static final By PASSWORD = By.cssSelector("#password");         // was ""
private static final By LOGIN_BTN = By.cssSelector("button[type='submit']"); // was ""
private static final By FORGOT_PASSWORD_LINK = By.linkText("Forgot?");  // was ""
```

**ForgotPasswordPage.java**:

```java
private static final By EMAIL  = By.cssSelector("#email");              // was ""
private static final By SUBMIT = By.cssSelector("button[type='submit']"); // was ""
private static final By SUCCESS = By.cssSelector(".alert-success");     // was ""
```

### B) Enable feature tests

In `tests/LoginTests.java` and `tests/ForgotPasswordTests.java` change:

```java
@Test(enabled = false)
```

to

```java
@Test
```

### C) Add more pages (copy pattern)

```java
public class DashboardPage extends BasePage {
    private static final By WELCOME = By.id("welcome");
    public DashboardPage() { super(WELCOME, "Dashboard Page"); }
    public boolean isWelcomeVisible() { return isVisible(WELCOME, "Welcome"); }
}
```

---

## 🧠 Locator tips (fast & stable)

| Target UI          | Preferred Selector                                | Why                          |
| ------------------ | ------------------------------------------------- | ---------------------------- |
| Inputs             | `By.id("username")`                               | IDs are fastest, most stable |
| Buttons            | `By.cssSelector("button[type='submit']")`         | Clean, robust                |
| Specific link text | `By.linkText("Forgot password")`                  | Great when text is stable    |
| Messages/alerts    | `By.cssSelector(".alert-success")`                | CSS by class for banners     |
| Menu item by text  | `By.xpath("//ul[@class='menu']//a[.='Profile']")` | When only text is unique     |

**Rule of thumb:** **ID > Name > CSS > XPath**. Prefer CSS over XPath unless text-matching is needed.

---

## 🧩 Reusable actions you already have

From `BasePage` (use in all pages):

* `click(locator, "Name")`
* `type(locator, "Name", text)`
* `clear(locator, "Name")`
* `getText(locator, "Name")`
* `getAttr(locator, "Name", "href")`
* `isVisible(locator, "Name")`
* `waitVisible(locator, "Name", 10)`
* `waitClickable(locator, "Name", 10)`
* `waitDisappear(locator, "Spinner", 15)`
* `jsClick(locator, "Name")`
* `scrollIntoView(locator, "Name")`
* `selectByText(locator, "Dropdown", "Value")`

These are annotated with Allure `@Step`, so your report reads like plain English.

---

## ✅ What runs TODAY (without touching locators)

* `SmokeTests`:

    * Title is not empty
    * URL looks valid
* Allure report generation

Once you set `baseUrl` (in `appsettings.json`), those smoke checks are green on any site.

---

## 🔍 Troubleshooting

* **Browser doesn’t open / driver issues**
  Aquality + Selenium Manager resolve drivers automatically. Make sure Chrome is installed.

* **Spaces in Windows username cause `-javaagent` errors**
  If your Maven `surefire` uses an AspectJ `-javaagent`, make sure the JAR path is **quoted**.
  Or remove the agent entirely if you don’t rely on AspectJ features.

* **JSON parse errors**
  Verify `settings.json`, `appsettings.json`, `creds.json` are **valid JSON** (no trailing commas).

---

## 🧾 License / Usage

This scaffold is intended for internal QA automation projects. Adapt freely per project.

---

### TL;DR for the team

1. **Don’t change** `settings.json`.
2. Put your target **URL** in `appsettings.json`.
3. Adjust **credentials** in `creds.json`.
4. Run `mvn test` → check Allure with `mvn allure:serve`.
5. Fill page locators → enable feature tests.
6. Add new pages/tests as needed using the same pattern.

Happy testing! 🚀

```

If you want, I can also generate a **starter checklist** (issues/PR template) to keep teams consistent when adapting this scaffold to new apps.
::contentReference[oaicite:0]{index=0}
```
