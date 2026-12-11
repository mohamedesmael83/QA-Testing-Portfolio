package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CategoryPage {

    WebDriver driver;
    WebDriverWait wait;

    String homeUrl = "https://prooooo-mu.vercel.app/";

    By categoriesLink = By.xpath("//header//a[normalize-space()='Categories']");
    By categories = By.cssSelector("label.cat-check");
    By categoryName = By.tagName("span");
    By checkbox = By.cssSelector("input[type='checkbox']");
    By products = By.cssSelector(".cat-grid > *");
    By emptyMessage = By.xpath("//*[contains(text(),'No products found')]");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openHome() {
        driver.get(homeUrl);
    }

    public void open() {
        driver.get(homeUrl);
        wait.until(ExpectedConditions.elementToBeClickable(categoriesLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(categories));
    }

    public void goBack() {
        driver.navigate().back();
    }

    // Find a category by its name
    public By category(String name) {
        return By.xpath("//label[contains(@class,'cat-check')][.//span[normalize-space()='" + name + "']]");
    }

    public void selectCategory(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(category(name))).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(products),
                ExpectedConditions.presenceOfElementLocated(emptyMessage)
        ));
    }

    public boolean isSelected(String name) {
        return driver.findElement(category(name)).findElement(checkbox).isSelected();
    }

    public List<String> categoryNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(categories));
        List<String> names = new ArrayList<>();
        List<WebElement> list = driver.findElements(categories);
        for (int i = 0; i < list.size(); i++) {
            names.add(list.get(i).findElement(categoryName).getText());
        }
        return names;
    }

    public List<String> productNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> list = driver.findElements(products);
        for (int i = 0; i < list.size(); i++) {
            names.add(list.get(i).getText().split("\n")[0]);
        }
        return names;
    }

    public boolean isEmptyMessageShown() {
        return driver.findElements(emptyMessage).size() > 0;
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}