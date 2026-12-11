package novamart.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;

public class NovaMartHomePageTests {

    WebDriver driver;
    WebDriverWait wait;

    // Default uses local fallback HTML; replace with "https://novamart-pruebatecnica-2.onrender.com/" when server is online
    String BASE_URL = Paths.get("local-site/index.html").toAbsolutePath().toUri().toString();

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    // TC_01: Verify Home Page loads successfully with core elements visible
    @Test(priority = 1)
    public void verifyHomePageLoadsSuccessfully() {
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("brand-logo")));
        WebElement searchInput = driver.findElement(By.id("search-input"));

        Assert.assertTrue(logo.isDisplayed(), "Logo should be visible on Home Page");
        Assert.assertTrue(searchInput.isDisplayed(), "Search bar should be visible on Home Page");
    }

    // TC_02: Verify search with a valid product returns matching results
    @Test(priority = 2)
    public void verifySearchWithValidProduct() {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-input")));
        searchInput.clear();
        searchInput.sendKeys("Gaming Laptop" + Keys.ENTER);

        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".product-card:not(.hidden)"))
        );
        Assert.assertTrue(results.size() > 0, "Expected at least one product result for valid search");
    }

    // TC_03: Verify search with an invalid keyword shows a no-results message
    @Test(priority = 3)
    public void verifySearchWithInvalidProduct() {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-input")));
        searchInput.clear();
        searchInput.sendKeys("xyz987nonexistent" + Keys.ENTER);

        WebElement noResultsMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("no-results-message"))
        );
        Assert.assertTrue(noResultsMsg.isDisplayed(), "No results message should be displayed");
    }

    // TC_04: Verify clicking a category navigates to the corresponding category view
    @Test(priority = 4)
    public void verifyCategoryNavigationFromHomePage() {
        WebElement categoryItem = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'category-link')][1]"))
        );
        String expectedCategoryName = categoryItem.getText().trim();
        categoryItem.click();

        WebElement pageHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))
        );
        Assert.assertTrue(
                pageHeader.getText().toLowerCase().contains(expectedCategoryName.toLowerCase()),
                "Category page header should match selected category"
        );
    }

    // TC_05: Verify clicking a product opens its details page with title and price
    @Test(priority = 5)
    public void verifyProductDetailsNavigation() {
        WebElement firstProduct = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'product-card')])[1]"))
        );
        firstProduct.click();

        WebElement productTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("product-title"))
        );
        WebElement productPrice = driver.findElement(By.id("product-price"));

        Assert.assertTrue(productTitle.isDisplayed(), "Product title should be visible on details page");
        Assert.assertTrue(productPrice.isDisplayed(), "Product price should be visible on details page");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
