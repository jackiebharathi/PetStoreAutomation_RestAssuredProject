# 🧪 PetStore Automation – REST Assured + TestNG

This project is an API automation framework for the [Swagger Petstore API](https://petstore.swagger.io/). It focuses on testing **User** and **Store** modules using **REST Assured** and **TestNG**. The project also uses **Extent Reports** for reporting and is integrated with **Jenkins** for CI/CD.

---

## 🔧 Technologies Used

* Java 17+
* REST Assured
* TestNG
* Extent Reports
* Maven
* Jenkins (for automation)
* Java Faker (for test data)

---

## 📁 Project Structure

The project contains:

* Test classes for User and Store APIs
* Endpoints and payloads (POJOs)
* Utilities for reporting (ExtentReportManager)
* `pom.xml` for managing dependencies
* `testng.xml` to run tests

---

## 🛠️ Before You Start

Make sure you have these installed:

* Java (JDK 17 or newer)
* Maven
* Git
* An IDE like IntelliJ or Eclipse

---

## 🚀 How to Run Locally

1. Open terminal or command prompt

2. Clone the project:

   ```bash
   git clone https://github.com/jackiebharathi/PetStoreAutomation_RestAssuredProject.git
   cd PetStoreAutomation_RestAssuredProject
   ```

3. Build the project:

   ```bash
   mvn clean install
   ```

4. Run the tests:

   ```bash
   mvn test
   ```

---

## 📊 Test Report

After running the tests, a report will be generated.

You can find the HTML report at:

```
test-output/ExtentReports/index.html
```

Open the file in a browser to view the test results.

---

## 🤖 Run Tests in Jenkins

You can also run this project in Jenkins:

```
1️⃣ Open Jenkins in your browser

2️⃣ Click on “New Item”
    - Give your project a name
    - Select “Maven Project”
    - Click OK

3️⃣ In the “Source Code Management” section
    - Choose “Git”
    - Enter your repo URL:
      https://github.com/jackiebharathi/PetStoreAutomation_RestAssuredProject.git

4️⃣ In the “Build” section
    - Enter this Maven command:
      clean test

5️⃣ If your pom.xml is in the root folder, leave the default settings

6️⃣ Click “Apply” and then “Save”

7️⃣ Click “Build Now” to start the test

📄 After the build, the Extent Report will be available at:
    test-output/ExtentReports/index.html
```

---

Would you like me to create and give you a `README.md` file with this content ready to upload to GitHub?
