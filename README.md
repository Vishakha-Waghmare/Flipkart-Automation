# Flipkart Automation

## Project Overview
This project automates selected functionalities of the Flipkart website using Selenium WebDriver, Java, and TestNG. It validates product search, sorting, discounts, ratings, and product details.

## Technologies Used
- Java
- Selenium WebDriver
- TestNG
- Gradle
- XPath
- ChromeDriver

## Automated Test Cases

| Test Case | Description |
|---|---|
| TC01 | Search for Washing Machines, sort products by Popularity, and verify ratings. |
| TC02 | Search for iPhones and verify product discounts greater than 17%. |
| TC03 | Search for Coffee Mugs, apply the 4-star-and-above filter, and display the top 5 products based on review count. |

## Project Structure

```text
Flipkart-Automation/
├── gradle/
├── src/
│   ├── main/java/demo/
│   │   └── App.java
│   └── test/
│       ├── java/demo/
│       │   ├── TestCases.java
│       │   └── wrappers/
│       │       └── Wrappers.java
│       └── resources/
│           └── testng.xml
├── build.gradle
├── gradlew
├── gradlew.bat
└── .gitignore
```

## Prerequisites
- Java JDK 11 or compatible version
- Google Chrome browser
- Internet connection

## How to Run

1. Clone the repository: git clone https://github.com/Vishakha-Waghmare/Flipkart-Automation.git
2. Navigate to the project directory: cd Flipkart-Automation 
3. Run the test suite:
**Windows:**
gradlew.bat test
**Git Bash / Linux / macOS:**
./gradlew test
## Author
Vishakha Waghmare

## Repository
[Flipkart-Automation](https://github.com/Vishakha-Waghmare/Flipkart-Automation)
