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

public class login
{

    WebDriver driver;

    String url = "http://localhost:5173/";
    String validEmail = "rodina@gmail.com";
    String validPassword = "12345";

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

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
    }

    @Test
    public void email_is_mandatory()
    {
        WebElement email = driver.findElement(By.id("email"));
        email.clear();

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }

    // email without @
    @Test
    public void invalid_email_1()
    {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("logina.amr20gmail.com");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("12345");

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }

    // email with 1 character
    @Test
    public void invalid_email_2()
    {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("r@gmail.com");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("12345");

        WebElement loginBtn = driver.findElement(By.className("lgp__btn"));
        loginBtn.click();

        String message = email.getAttribute("validationMessage");
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }

    @Test
    public void password_is_mandatory()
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

    @Test
    public void forgot_password_btn_is_working()
    {
        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("rodina");

        Assert.assertEquals(password.getAttribute("value"), "rodina");

        WebElement forgotBtn = driver.findElement(By.partialLinkText("Forgot"));
        Assert.assertTrue(forgotBtn.isDisplayed());
        Assert.assertTrue(forgotBtn.isEnabled());

        String oldUrl = driver.getCurrentUrl();
        forgotBtn.click();

        String newUrl = driver.getCurrentUrl();
        Assert.assertNotEquals(newUrl, oldUrl);
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}