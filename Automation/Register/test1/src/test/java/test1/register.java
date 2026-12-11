package test1;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class register {
    WebDriver driver=new ChromeDriver();
    @BeforeMethod
    public void precondetions(){
        driver.navigate().to("https://prooooo-mu.vercel.app/register");

    }
        @Test
        //TC_01
        private void validRegister(){


            WebElement a1= driver.findElement(By.id("name"));
            a1.sendKeys("mahmoud");

            WebElement a2=driver.findElement(By.id("email"));
            a2.sendKeys("test1@gmail.com");

            WebElement a3=driver.findElement(By.id("password"));
            a3.sendKeys("Test1234");

            WebElement a4=driver.findElement(By.className("reg-btn"));
            a4.click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/register")));

            Assert.assertFalse(driver.getCurrentUrl().contains("/register"),
                    "Register failed: still on the register page");

        }
@Test
//TC_02

        private void invalidcase(){


            WebElement a1= driver.findElement(By.id("name"));
            a1.sendKeys("12356");

            WebElement a2=driver.findElement(By.id("email"));
            a2.sendKeys("test1gmail.com");

            WebElement a3=driver.findElement(By.id("password"));
            a3.sendKeys("test1234");

            WebElement a4=driver.findElement(By.className("reg-btn"));
            a4.click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement error = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("reg-error")));

    Assert.assertTrue(error.isDisplayed(), "No error message shown for invalid email");
    Assert.assertTrue(driver.getCurrentUrl().contains("/register"),
            "User was redirected even though the email is invalid");

        }
        @Test
        //TC_03

        private void shortpass(){


            WebElement a1= driver.findElement(By.id("name"));
            a1.sendKeys("mahmoud");

            WebElement a2=driver.findElement(By.id("email"));
            a2.sendKeys("test1@gmail.com");

            WebElement a3=driver.findElement(By.id("password"));
            a3.sendKeys("234");

            WebElement a4=driver.findElement(By.className("reg-btn"));
            a4.click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("reg-error")));

            Assert.assertEquals(error.getText(),
                    "password must be longer than or equal to 4 characters",
                    "Wrong or missing password error message");
        }
        @Test
        //tc_04
            private void emptyfields(){


        WebElement a1= driver.findElement(By.id("name"));
        a1.sendKeys("");

        WebElement a2=driver.findElement(By.id("email"));
        a2.sendKeys("");

        WebElement a3=driver.findElement(By.id("password"));
        a3.sendKeys("");

        WebElement a4=driver.findElement(By.className("reg-btn"));
        a4.click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("reg-error")));

            Assert.assertTrue(error.isDisplayed(), "No error message shown for empty fields");
            Assert.assertTrue(driver.getCurrentUrl().contains("/register"),
                    "User was redirected even though all fields are empty");
    }
    @Test
    private void invalidname(){
        WebElement nameField = driver.findElement(By.id("name"));
        nameField.sendKeys("11234445");

        WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("test1@gmail.com");

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("Test134");

        WebElement registerBtn = driver.findElement(By.className("reg-btn"));
        registerBtn.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean isErrorDisplayed = false;
        try {
            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("reg-error")));
            isErrorDisplayed = error.isDisplayed();
        } catch (TimeoutException ignored) {
            isErrorDisplayed = false;
        }

        boolean stayedOnRegister = driver.getCurrentUrl().contains("/register");

        // لو فشل الـ Assertion هنا، معناه إن النظام قبل أرقام في Name بدون رفض/خطأ -> Bug Report
        Assert.assertTrue(
                isErrorDisplayed && stayedOnRegister,
                "[BUG REPORT] Name field accepted numeric-only input ('11234445') without showing a validation error or staying on /register. Current URL: "
                        + driver.getCurrentUrl()
        );
    }



}




