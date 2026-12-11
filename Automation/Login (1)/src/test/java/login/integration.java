package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class integration
{
    WebDriver driver;

    String url = "http://localhost:5173/";
    String validEmail = "mohamedesmael2525@gmail.com";
    String validPassword = "00000000";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement loginLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Log In"))
        );

        loginLink.click();
    }


    @Test
    public void invalid_email_valid_password()
    {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("rodinagmail.com");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("12345");

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }


    @Test
    public void valid_email_invalid_password()
    {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("rodina@gmail.com");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("12");

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }


    @Test
    public void valid_email_valid_password() throws InterruptedException {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("rodina@gmail.com");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("12345");

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }


    @Test
    public void empty_email_valid_password() throws InterruptedException {
        WebElement email = driver.findElement(By.id("email"));
        email.clear();

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("12345");

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }


    @Test
    public void valid_email_empty_password()
    {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("rodina@gmail.com");

        WebElement password = driver.findElement(By.id("pass"));
        password.clear();

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = password.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }


    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}
