# Java-Software-Development-Projects

**The problem:** real software is more than code that runs. It has to protect user accounts, store data reliably, be readable by the next developer, and be built efficiently with modern tools, including AI assistants.
 
**What this repository shows:** coursework projects from an advanced Java series, grouped by the problem each one solves: building secure web applications with Spring Boot, using an AI coding assistant to improve existing code, and writing code that is clean and maintainable.
 
> **Note on attribution.** These projects were completed as structured coursework, built from instructor-provided starter code and guided steps (TODOs). My contribution is implementing the required logic, testing the behavior, and documenting the code. The Generation AI projects were done with Amazon Q Developer as part of the exercise. This repository is a record of applied learning, not production software.
 
## Full-Stack-Web-Development
*Problem: build a web application where users can sign up, log in, and manage data, and where only the right people can reach each page.*
 
| Project | What it solves |
|---|---|
| `ecommerce` | Product catalog built with Spring Boot, with a product service and repository, user accounts, hashed passwords (`PasswordConfig`) and security rules (`SecurityConfig`). |
| `Spring-data-Thymeleaf` | QuickCart: product pages rendered on the server with Thymeleaf and Spring MVC. |
| `Implementing Role-Based Access Control` | Gives each user a role so that admin pages are reachable only by administrators, using Spring Security. |
| `TodoRails` | Task manager with user registration and login (Spring Security), tasks stored in MySQL with Spring Data JPA, a dashboard that groups tasks due today by priority, task add/edit/view, and password change. |
 
## Generation-AI-Development
*Problem: improve existing code faster and more safely by using an AI assistant as a reviewer, without handing over the thinking.*
 
| Project | What it solves |
|---|---|
| `HealthCareDosage` | Refactors a dosage calculator: validates weight, age and patient type, splits the logic into separate methods, and prepares it to add new patient types. Done with Amazon Q Developer's Explain and Refactor options. |
| `Loan Registration` | Reviews and fixes a loan registration module: username and amount validation, duplicate-name detection and user updates. Done with Amazon Q Developer's Explain and Fix options. |
| `chatbot_starter` | A rule-based chatbot in Spring Boot: a service, a rule engine, conversation context, a country data set loaded from JSON, and a web chat page. |
 
## Application-Development
*Problem: write code that other people (and my future self) can read, change and trust.*
 
| Project | What it solves |
|---|---|
| `starter.code` | Task manager built with Spring Boot: users and tasks stored with JPA, login with Spring Security, and a global exception handler for clear error responses. |
| `clean-code-lab-starter-code` | Cleans up a shopping cart manager (`ShoppingCartManager`) by applying clean-code practices: clear names, small methods and readable logic. |
| `Testing-and-Logging-Spring-Boot` | Three Spring Boot exercises on reliability: controller tests for a calculator API (12 tests), service unit tests (6 tests), and request logging with SLF4J in a greeting service (8 tests). Folders: `ASD_C7_M3L207_Starter_Code`, `ASD_C7_M3L208_Starter_Code`, `ASD_C7_M3L212-Starter_Code`. |
 
## Skills demonstrated
 
| Area | Details |
|---|---|
| Web applications | Spring Boot, Spring MVC, Thymeleaf, REST controllers |
| Data | Spring Data JPA, repositories, relational databases |
| Security | Spring Security, login, password hashing, role-based access control |
| AI-assisted development | Amazon Q Developer: Explain, Refactor and Fix |
| Code quality | Clean code, refactoring, global exception handling |
| Testing and logging | JUnit tests for controllers and services, SLF4J logging |
 
## Technologies
 
Java · Spring Boot · Spring Security · Spring Data JPA · Thymeleaf · JUnit · SLF4J · Maven · Amazon Q Developer
 
## How to run
 
**Requirements:** JDK 17+ and Maven 3.8+.
 
```bash
cd <project-folder>
mvn clean spring-boot:run
```
 
Projects that use a database read its password from an environment variable:
 
```bash
# Linux / macOS
export DB_PASSWORD=your_password
# Windows (PowerShell)
$env:DB_PASSWORD = "your_password"
```
 
## Security notes
 
- No real credentials are stored in this repository. [Confirm before publishing: check that every `application.properties` uses `${DB_PASSWORD}` or an empty value. 
- Passwords are stored hashed, never in plain text.
- `.gitignore` excludes build output (`target/`), IDE settings and local configuration.
 
## Author
 
Stephanie Morales Villalobos · [LinkedIn](https://www.linkedin.com/in/smoralesvillalobos) · [GitHub](https://github.com/stephiemorales27)
