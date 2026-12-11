# NovaMart Home Page Automation Tests

Automated UI test suite for the **NovaMart** Home Page built with **Java**, **Selenium WebDriver**, and **TestNG**.

## Automated Test Cases (5 Scenarios)
1. **TC_01:** Verify Home Page loads successfully with core elements visible.
2. **TC_02:** Verify search with a valid product returns matching results.
3. **TC_03:** Verify search with an invalid keyword shows a no-results message.
4. **TC_04:** Verify clicking a category navigates to the corresponding category view.
5. **TC_05:** Verify clicking a product opens its details page with title and price.

## Project Structure
- `pom.xml`: Maven configuration and dependencies (Selenium 4 & TestNG).
- `src/test/java/novamart/tests/NovaMartHomePageTests.java`: Automated TestNG test class.
- `local-site/index.html`: Local fallback Home Page mock in case the remote server (`novamart-pruebatecnica-2.onrender.com`) is offline.
- `docs/NovaMart_HomePage_Automation_Report.docx`: Detailed automation test report matching the structured documentation template.

## How to Run
1. Update `BASE_URL` in `NovaMartHomePageTests.java` (use `https://novamart-pruebatecnica-2.onrender.com/` when online, or the local file path to `local-site/index.html`).
2. Run `mvn test` or execute `NovaMartHomePageTests.java` as a TestNG test in NetBeans / IntelliJ.
