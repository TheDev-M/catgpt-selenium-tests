<div align="center">

# 🐱 CatGPT Selenium Test Suite

**End-to-end UI tests for the [CatGPT](https://github.com/TheDev-M/catgpt) app, with Allure reports and screenshots on failure.**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.27-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5.11-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.6+-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Firefox](https://img.shields.io/badge/Firefox-FF7139?style=for-the-badge&logo=firefoxbrowser&logoColor=white)
![Allure](https://img.shields.io/badge/Allure-Reports-FF5C00?style=for-the-badge)

**54 tests** · **9 test classes** · **Page Object Model**

[⚡ Quick start](#-quick-start) · [▶️ Running tests](#️-running-tests) · [📊 Reports](#-test-reports-allure) · [🛠️ Troubleshooting](#️-troubleshooting)

</div>

---

## ⚡ Quick start

> [!IMPORTANT]
> The **CatGPT app must be running on `http://localhost:3000`** before you start the tests, and a test user `testuser` / `Test1234!` must exist.

```bash
# 1. Clone
git clone https://github.com/TheDev-M/catgpt-selenium-tests.git
cd catgpt-selenium-tests

# 2. Run every test
mvn clean test

# 3. Open the Allure report in your browser
mvn allure:serve
```

That's it. Firefox's driver and the Allure CLI are downloaded automatically on first run.

---

## ✅ Prerequisites

| Tool | Version | Notes |
|------|---------|-------|
| ☕ **JDK** | 21+ | e.g. [Eclipse Temurin](https://adoptium.net/). Set `JAVA_HOME`. |
| 📦 **Maven** | 3.6+ | [Download](https://maven.apache.org/download.cgi) and add its `bin` folder to `PATH`. |
| 🦊 **Firefox** | latest | The driver is handled by WebDriverManager. |
| 🐱 **CatGPT app** | — | Running at `http://localhost:3000` ([repo](https://github.com/TheDev-M/catgpt)). |

<details>
<summary>🪟 <b>Windows setup tips</b></summary>

1. Install a JDK 21 (the Temurin installer can set `JAVA_HOME` for you).
2. Unzip Maven, e.g. to `C:\tools\apache-maven`, and add `C:\tools\apache-maven\bin` to your `Path` environment variable.
3. Open a **new** terminal and check:
   ```powershell
   java -version
   mvn -v
   ```
4. In PowerShell, quote test selectors that contain `#`:
   ```powershell
   mvn test "-Dtest=LoginPageTest#testValidLogin"
   ```

</details>

---

## ▶️ Running tests

| What | Command |
|------|---------|
| All tests | `mvn clean test` |
| One class | `mvn test -Dtest=LoginPageTest` |
| One method | `mvn test -Dtest=LoginPageTest#testValidLogin` |

### 🧪 What's covered

| Test class | Tests | Covers |
|------------|:-----:|--------|
| `SignupPageTest` | 10 | Sign-up form, validation |
| `LoginPageTest` | 8 | Login, invalid credentials |
| `CatBoxPageTest` | 7 | Cat Box page |
| `CatCatchingTest` | 6 | Catching running cats |
| `CatDetailsTest` | 6 | Cat details page |
| `InventoryTest` | 5 | Inventory drawer |
| `ItemCatchingTest` | 5 | Catching falling items |
| `NavigationTest` | 4 | Moving between pages |
| `EndToEndTest` | 3 | Full journeys (Signup → Login → Logout) |

---

## 📊 Test reports (Allure)

Every run writes [Allure](https://allurereport.org/) results to `target/allure-results`.

> [!TIP]
> When a test fails, a **screenshot**, the **current URL** and the **page source** are attached to it automatically.

```bash
mvn allure:serve     # build the report and open it in your browser
mvn allure:report    # static HTML in target/site/allure-maven-plugin/index.html
```

---

## ⚙️ Configuration

All settings live in [`TestConfig.java`](src/main/java/com/codecool/catgpt/config/TestConfig.java):

| Setting | Default |
|---------|---------|
| `BASE_URL` | `http://localhost:3000` |
| `TEST_USERNAME` / `TEST_PASSWORD` | `testuser` / `Test1234!` |
| `IMPLICIT_WAIT` / `EXPLICIT_WAIT` / `PAGE_LOAD_TIMEOUT` | `10` / `15` / `30` seconds |

---

## 🛠️ Troubleshooting

| Problem | Fix |
|---------|-----|
| Most tests fail at once | Check the app runs on `http://localhost:3000`, the backend is up, and `testuser` exists. |
| `mvn` / `java` not recognized | Add Maven's `bin` to `PATH`, set `JAVA_HOME`, open a new terminal. |
| Firefox / driver errors | Update Firefox; the driver downloads on first run, so stay online. |
| Element not found | The frontend's `id`s changed: update the page object in `src/main/java/.../pages`. |
| Timeouts | Raise the waits in `TestConfig.java`. |

---

<div align="center">

Made with 🐾 for **[CatGPT](https://github.com/TheDev-M/catgpt)**

</div>
