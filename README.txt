WS_CAD Test Automation Project

This project is an automated UI test for WSCAD Universe, built with Java 23, Selenium WebDriver, and TestNG.
The test automates a user workflow including sign in, search, download, validation, and sign out.

**************************************************************************************************************

Precondition

Manually create an account at https://www.wscaduniverse.com


Confirm the account via email and ensure that you are able to sign in. (merter.emk@gmail.com / Merter123.)

*****************************************************************************************************************

Test Flow

The automated test performs the following steps:

1 )Navigate to https://www.wscaduniverse.com

2 )Sign in with the credentials from the precondition step.

3 )After being redirected back to WSCAD Universe, type a short arbitrary character sequence (e.g., "123") into the search bar.

4 )Wait for search results to appear.

5)Initiate the download for one of the parts.

   If a file saving dialog is present, the test sets a predefined local path for saving.

6 )Ensure that the file is downloaded into the target/downloads/ folder.

7 )Verify that the file’s final size is greater than 0 bytes (to confirm successful download).

8 )Sign out from the application.

********************************************************************************************************************
Tech Stack

Java 23

Selenium WebDriver

TestNG

Page Object Model (POM)

Maven

*******************************************************************************************************************
Project Structure
WS_CAD/
│
├── src/test/java/WS_CAD/
│   ├── Universe.java             # Main test file
│   │
│   ├── pages/
│   │   ├── BasePage.java         # Common helpers (waits, cookie accept, etc.)
│   │   ├── SignInPage.java       # Handles sign in / sign out actions
│   │   ├── SearchPage.java       # Handles search and file download
│   │
│   └── resources/
│       └── chromedriver.exe      # Chrome WebDriver
│
└── target/downloads/             # Downloaded STEP files

********************************************************************************************************************

Setup Instructions

1 ) Install Java 23 and set it in your JAVA_HOME.

The project was developed with Java 23.

It should also run with lower JDK versions (e.g., Java 17 or later) since no Java-23-specific features are used.

2 ) Install Maven.

3 ) Clone this repository.

4 ) Download the ChromeDriver version that matches your installed Chrome browser.

Place it in:

src/test/resources/chromedriver.exe


5 )Update Universe.java with your account email and password.

6 )Run the test with Maven:

mvn clean test

**********************************************************************************************************************

Notes

Before each run, old files in target/downloads/ are automatically deleted.

The test ensures that the downloaded .stp file exists and its size is greater than 0 bytes.

The project follows the Page Object Model (POM) design pattern for modularity and maintainability.



Erdost Merter KIZILIRMAK

