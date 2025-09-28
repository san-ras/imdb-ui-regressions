# IMDB UI Regression Testing Automation Homework

Automated regression test for IMDB website's search and navigation to Movie and Cast Member pages using Java 17, Selenide, TestNG, Gradle, and Allure.

## How to Run

1. **Clone the repository:**
   git clone https://github.com/san-ras/imdb-ui-regressions.git
   cd imdb-ui-regressions

2. **Run tests and generate Allure report:**
   ./gradlew.bat cleanTest test allureReport

3. **View the report:**
   - Open `build/allure-report/index.html` in your browser.
   - Or run `allure serve build/allure-results` and open on localhost.

## Requirements

- Java 17+
- Chrome browser
- Internet connection

## Project Structure

- `src/test/java/lt/luminor/imdb/cases/` — Test classes
- `src/main/java/lt/luminor/imdb/pages/` — Page Object classes

## What It Does

- Searches IMDB for keyword "QA"
- Selects first movie in dropdown list
- Verifies movie title, finds top cast
- Navigates to a cast member's page
- Verifies cast member's name
- Checks everything with assertions and Allure steps
