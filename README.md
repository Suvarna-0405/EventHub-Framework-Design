# EventHub-Framework-Design
**Overview**

The EventHub Automation Framework is a robust test automation solution built using Java, Selenium WebDriver, and TestNG. It follows the Page Object Model (POM) design pattern to ensure scalability, maintainability, and reusability of test code.

This framework automates critical user workflows such as registration, login, booking, and cancellation, ensuring application stability and faster regression cycles.

**Tech Stack**

* Language: Java
* Automation Tool: Selenium WebDriver
* Test Framework: TestNG
* Build Tool: Maven
* Design Pattern: Page Object Model (POM) & Page Factory
* IDE: Eclipse

**Project Structure**

src/main/java

 ├── Base → BaseClass (driver setup, initialization)
 
 ├── Pages → Page classes (LoginPage, SignUpPage, MyBookingsPage)
 
 ├── Utilities → Reusable utilities (WaitUtils, ActionsUtils)

src/test/java

 ├── EventHub.Test → Test classes (LoginTest, UserRegistration, etc.)
 
 ├── E2E → End-to-end test scenarios

**Features**

* Page Object Model implementation
* Reusable utility classes for waits and actions
* TestNG-based execution and grouping
* User Registration automation
* Login functionality testing
* Booking and cancellation workflow validation


 **Execution Instructions**

* **Run via Maven:**
  
  mvn clean test

* **Run via TestNG:**
  * Right-click testng.xml
  * Select Run As → TestNG Suite
    
 **Sample TestCase**

 **The UserRegistration Test**

  * Opens the application
  * Navigates to signup page
  * Enter User details
  * Validates successful registration

 **Future Improvements**

   * Add Extent Reports
   * CI/CD integration ( Jenkins)
   * Cross-browser testing
   * Data-driven testing
