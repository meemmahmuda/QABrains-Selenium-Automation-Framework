<div align="center">

# 🚀 QABrains Selenium Automation Framework

**End-to-end UI test automation for [practice.qabrains.com](https://practice.qabrains.com/)**

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7-red?style=for-the-badge)
![Chrome](https://img.shields.io/badge/Chrome-tested-4285F4?style=for-the-badge&logo=googlechrome&logoColor=white)
![Tests](https://img.shields.io/badge/Tests-27%2F27_passed-brightgreen?style=for-the-badge)

</div>

---

## 📌 At a glance

- ✅ **27 automated test cases** across **9 modules**
- 🧱 **Page Object Model** with PageFactory
- 🛒 **End-to-end shopping flow:** login → cart → checkout → order confirmation
- 📊 **Extent Reports** for test results

## 📊 Test report

| Total | Passed | Failed | Skipped | Duration | Run date |
|:---:|:---:|:---:|:---:|:---:|:---:|
| **27** | ✅ **27** | **0** | **0** | 7 min 36 sec | 26 Dec 2026 |

### Dashboard
![Extent Report dashboard](Reports/dashboard.png)

### Test details
![Extent Report test list](Reports/test-details.png)

📄 Full report: [`reports/ExtentReport.html`](reports/ExtentReport.html) (download and open in a browser)

## 🧪 Test coverage

| Module | Tests | What is verified |
|---|:---:|---|
| 🔐 Login | 5 | Valid and invalid credentials, empty fields, logout |
| 📝 Signup | 4 | Empty form, password rules, mismatch, successful signup |
| 🔑 Forgot Password | 3 | Navigation, empty email, password reset |
| 📋 Form Submission | 2 | Required field errors, full form submission |
| 🖱️ Drag and Drop | 1 | HTML5 drag and drop |
| 🏬 E-Commerce Login | 5 | Page load, show/hide password, empty and valid login |
| ❤️ Favorites | 1 | Add a product to favorites |
| 🛒 Cart | 5 | Add, remove, view, change quantity, return to shop |
| 💳 Checkout | 1 | Complete order and confirmation message |

<details>
<summary><b>See all 27 test cases</b></summary>

| Module | Test methods |
|---|---|
| Login | `validLogin`, `emptyFieldLogin`, `logout`, `invalidPasswordLogin`, `invalidEmailLogin` |
| Signup | `emptySignup`, `passwordValidation`, `passwordMismatch`, `successfulSignup` |
| Forgot Password | `openForgotPassword`, `emptyEmail`, `validEmail` |
| Form Submission | `emptyFieldSubmit`, `validSubmit` |
| Drag and Drop | `dragAndDrop` |
| E-Commerce Login | `openLoginPage`, `showPassword`, `hidePassword`, `emptyFieldLogin`, `validLogin` |
| Favorites | `addProductToFavorite` |
| Cart | `addToCart`, `removeFromCart`, `viewCartList`, `removeFromCartListAndBack`, `increaseAndDecreaseQuantity` |
| Checkout | `completeOrder` |

</details>

## 🛒 End-to-end flow

```mermaid
flowchart LR
    A[Login] --> B[Add to cart] --> C[View cart] --> D[Change quantity] --> E[Enter details] --> F[Review total] --> G[Order confirmed]
```

## 🛠️ Technical skills shown

| Skill | How it is used |
|---|---|
| Page Object Model | Locators and actions are kept apart from tests |
| Synchronization | Explicit waits and stale element handling |
| JavaScript Executor | Auto scroll, date input, HTML5 drag and drop |
| Form controls | File upload, radio, checkbox, dropdown |
| Data-driven setup | Test data read from a properties file |
| TestNG | Annotations, priorities and suite file |

## 📁 Project structure

```
├── Base/          Browser setup, teardown, screenshot utility
├── pages/         Page Object classes
├── Test/          TestNG test classes
├── utilities/     Test data and helpers
├── reports/       Extent report and screenshots
└── testng.xml     Test suite
```

## ▶️ How to run

1. Install **JDK 21**, **Google Chrome** and an IDE with the TestNG plugin.
2. Clone the repository and import it as a Maven project.
3. Right-click `testng.xml` and run it as a **TestNG Suite**.

---

<div align="center">

**👩‍💻 Mahmuda Binte Sayeed**

⭐ If you find this project useful, consider giving it a star.

</div>
