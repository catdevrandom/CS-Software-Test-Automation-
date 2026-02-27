# CS 320: Software Test Automation and QA - Portfolio

## Project Overviews

### Project One: Contact Service
This project involved developing a **Contact Service** application using Java. The focus was on **Software Test Automation** and **Defensive Programming**. I created a robust system to manage contact information, ensuring that every data field met strict requirements through unit testing.
* **Key Artifacts:** `Contact.java`, `ContactService.java`, `ContactTest.java`, `ContactServiceTest.java`.

### Project Two: Software Testing and Quality Assurance
In this project, I performed a comprehensive analysis of software testing strategies. I explored the differences between manual and automated testing, evaluated various testing approaches based on specific requirements, and documented the results in a formal summary report.
* **Key Artifacts:** Summary and Reflections Report.

---

## Reflections

### 1. How can I ensure that my code, program, or software is functional and secure?
To ensure functionality and security, I utilize **Unit Testing** with frameworks like **JUnit**. By aiming for high code coverage, I verify that every path of the logic is executed and behaves as expected. For security, I practice **Defensive Programming**—validating all inputs (checking for nulls, field lengths, and data types) at the point of entry to prevent memory leaks or unauthorized data manipulation.

### 2. How do I interpret user needs and incorporate them into a program?
I interpret user needs by breaking down **Requirement Specifications** into actionable constraints. For example, if a user requires a "Unique Contact ID," I incorporate that into the software design by using data structures that prevent duplicates and writing tests that specifically attempt to break that rule. This ensures the final product aligns perfectly with what the stakeholder requested.

### 3. How do I approach designing software?
My approach to software design is **Requirement-Driven**. I start by identifying the core constraints of the system and designing classes that "fail fast"—meaning the code is designed to throw an exception immediately if invalid data is provided. This ensures that the rest of the application remains stable and that errors are caught during development rather than in production.

---

## Skills Demonstrated
* **JUnit 5 & Software Testing**
* **Defensive Programming in Java**
* **Requirement Analysis**
* **Test-Driven Development (TDD) principles**
