package test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class integration {

    WebDriver driver=new ChromeDriver();
    @BeforeMethod
    public void precondetions(){
        driver.navigate().to("https://prooooo-mu.vercel.app/register");

    }
@Test
    public void reglogin(){

        WebElement a1= driver.findElement(By.id("name"));
        a1.sendKeys("mahmoud");

        WebElement a2=driver.findElement(By.id("email"));
        a2.sendKeys("test1@gmail.com");

        WebElement a3=driver.findElement(By.id("password"));
        a3.sendKeys("Test1234");

        WebElement a4=driver.findElement(By.className("reg-btn"));
        a4.click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement a9 = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("pass")));

        WebElement a6=driver.findElement(By.id("email"));
        a6.sendKeys("test1@gmail.com");

        WebElement a7=driver.findElement(By.id("pass"));
        a7.sendKeys("Test1234");

    WebElement a8=driver.findElement(By.className("lgp__btn"));
    a8.click();

    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("pass")));
    Assert.assertTrue(driver.findElements(By.id("pass")).isEmpty(),
            "Login failed after registering the new account");
    }
@Test
    public void home(){
        WebElement a1= driver.findElement(By.id("name"));
        a1.sendKeys("mahmoud");

        WebElement a2=driver.findElement(By.id("email"));
        a2.sendKeys("test1@gmail.com");

        WebElement a3=driver.findElement(By.id("password"));
        a3.sendKeys("Test1234");

        WebElement a4=driver.findElement(By.className("reg-btn"));
        a4.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement a9 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("pass")));

        WebElement a6=driver.findElement(By.id("email"));
        a6.sendKeys("test1@gmail.com");

        WebElement a7=driver.findElement(By.id("pass"));
        a7.sendKeys("Test1234");

        WebElement a8=driver.findElement(By.className("lgp__btn"));
        a8.click();

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pass")));

        WebElement b1=driver.findElement(By.className("p-4"));
        b1.click();

        WebElement b2=driver.findElement(By.className("btn btn--primary"));
        b2.click();


    }

}
