package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Categories {

    WebDriver driver;

    String url = "https://prooooo-mu.vercel.app/";
    String categoryA = "Electronics";
    String categoryB = "Books";
    String emptyCategory = "Sports & Outdoors";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement categoriesLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Categories"))
        );

        categoriesLink.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("label.cat-check")));
    }

    @Test
    public void all_categories_are_displayed()
    {
        List<WebElement> categories = driver.findElements(By.cssSelector("label.cat-check"));

        Assert.assertEquals(categories.size(), 5);

        for (int i = 0; i < categories.size(); i++)
        {
            String name = categories.get(i).findElement(By.tagName("span")).getText();
            Assert.assertFalse(name.isEmpty());
        }
    }

    @Test
    public void select_category_shows_products()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement category = driver.findElement(
                By.xpath("//label[contains(@class,'cat-check')][.//span[normalize-space()='" + categoryA + "']]"));
        category.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".cat-grid > *")));

        List<WebElement> products = driver.findElements(By.cssSelector(".cat-grid > *"));
        Assert.assertTrue(products.size() > 0, "No products are displayed");
    }

    @Test
    public void only_selected_category_products_are_shown()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement a = driver.findElement(
                By.xpath("//label[contains(@class,'cat-check')][.//span[normalize-space()='" + categoryA + "']]"));
        a.click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".cat-grid > *")));

        List<String> productsOfA = new ArrayList<>();
        List<WebElement> listA = driver.findElements(By.cssSelector(".cat-grid > *"));
        for (int i = 0; i < listA.size(); i++)
        {
            productsOfA.add(listA.get(i).getText().split("\n")[0]);
        }

        a.click();

        WebElement b = driver.findElement(
                By.xpath("//label[contains(@class,'cat-check')][.//span[normalize-space()='" + categoryB + "']]"));
        b.click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".cat-grid > *")));

        List<WebElement> listB = driver.findElements(By.cssSelector(".cat-grid > *"));
        for (int i = 0; i < listB.size(); i++)
        {
            String productB = listB.get(i).getText().split("\n")[0];
            Assert.assertFalse(productsOfA.contains(productB), "Product from another category: " + productB);
        }
    }

    @Test
    public void empty_category_shows_no_products_found()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement category = driver.findElement(
                By.xpath("//label[contains(@class,'cat-check')][.//span[normalize-space()='" + emptyCategory + "']]"));
        category.click();

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'No products found')]"))
        );

        Assert.assertTrue(message.isDisplayed());
        Assert.assertEquals(driver.findElements(By.cssSelector(".cat-grid > *")).size(), 0);
    }

    @Test
    public void go_back_to_home_page()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.navigate().back();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("nm-header")));

        Assert.assertFalse(driver.getCurrentUrl().contains("categories"), "User is not on the Home page");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}