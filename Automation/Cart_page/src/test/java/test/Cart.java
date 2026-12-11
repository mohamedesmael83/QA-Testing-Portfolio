package test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

public class Cart {
    WebDriver driver;

    String url = "https://prooooo-mu.vercel.app/";
    String validEmail = "mohamedesmael2525@gmail.com";
    String validPassword = "000000";

    @BeforeMethod
    public void setUp() {
        BugReportListener.driver = driver;
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        driver.findElement(By.linkText("Log In")).click();
        //login
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("email"))
        );
        driver.findElement(By.id("email")).sendKeys(validEmail);
        driver.findElement(By.id("pass")).sendKeys(validPassword);
        driver.findElement(By.className("lgp__btn")).click();
    }
    //داله اضافه منتج
    public void addProductToCart() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("home-card")
                )
        );

        List<WebElement> products = driver.findElements(
                By.className("home-card")
        );

        WebElement product = products.get(0);

        WebElement a = product.findElement(
                By.tagName("a")
        );

        a.click();

        wait.until(
                ExpectedConditions.urlContains("/product/")
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.className("btn--primary")
                )
        ).click();
    }
    //Add to cart
    @Test
    public void CartBadgeCount(){
        int expectedCount = 0;
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("div.rounded-2xl")
        ));
        List<WebElement> products = driver.findElements(
                By.cssSelector("div.rounded-2xl.bg-white.shadow-sm")
        );


        for (int i = 0; i < 2; i++) {
            products = driver.findElements(
                    By.cssSelector("div.rounded-2xl.bg-white.shadow-sm")
            );

            WebElement product = products.get(i);
            WebElement a = product.findElement(By.tagName("a"));
            a.click();

            wait.until(
                    ExpectedConditions.urlContains("/product/")
            );

            WebElement addToCart = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.className("btn--primary")
                    )
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});",
                    addToCart
            );

            wait.until(
                    ExpectedConditions.elementToBeClickable(addToCart)
            ).click();
            expectedCount++;

            driver.navigate().back();

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("div.rounded-2xl.bg-white.shadow-sm")
                    )
            );
        }
        boolean badge = wait.until(
                ExpectedConditions.textToBe(
                        By.cssSelector("span.nm-badge"),
                        String.valueOf(expectedCount)
                )
        );
        // Verify product was added
        Assert.assertTrue(
                badge,
                "Expected cart count: " + expectedCount
        );
        System.out.println("Cart Badge Count: " + expectedCount);
    }
    //Remove to cart
    @Test
    public void removeFromCart(){

        addProductToCart();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        // Open Cart
       WebElement cart= driver.findElement(By.className("nm-cart-ico"));
       cart.click();

        // Remove product
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.className("cart-remove")
                )
        ).click();

        // Verify product removed
        wait.until(
                ExpectedConditions.numberOfElementsToBe(
                        By.className("cart-item"),
                        0
                )
        );

        List<WebElement> products = driver.findElements(
                By.className("cart-item")
        );

        Assert.assertTrue(
                products.isEmpty(),
                "Product was not removed from cart"
        );
    }
    //SuccessfulCheckout
    @Test
    public void successfulCheckout(){
        addProductToCart();
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        // Open Cart
        WebElement cart= driver.findElement(By.className("nm-cart-ico"));
        cart.click();
        //https://novamart-pruebatecnica-2.onrender.com/cart
        wait.until(ExpectedConditions.urlToBe(
                "https://prooooo-mu.vercel.app/cart"
        ));
        //cart-btn
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.className("cart-btn")
                )
        ).click();

    }
    //EmptyCart
    @Test
    public void checkoutEmptyCart(){

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
        wait.until(
                ExpectedConditions.urlToBe("https://prooooo-mu.vercel.app/")
        );
        // Open Cart
        WebElement cart = driver.findElement(
                By.className("nm-cart-ico")
        );
        cart.click();

        // Wait for Cart page
        wait.until(ExpectedConditions.urlToBe(
                "https://prooooo-mu.vercel.app/cart"
        ));

        // Verify cart is empty
        List<WebElement> products = driver.findElements(
                By.className("cart-item")
        );

        Assert.assertTrue(
                products.isEmpty(),
                "Cart is not empty"
        );
    }
    @Test
    public void ContinueShoppinglink(){
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
        wait.until(
                ExpectedConditions.urlToBe("https://prooooo-mu.vercel.app/")
        );
        // Open Cart
        WebElement cart = driver.findElement(
                By.className("nm-cart-ico")
        );
        cart.click();

        // Wait for Cart page
        wait.until(ExpectedConditions.urlToBe(
                "https://prooooo-mu.vercel.app/cart"
        ));
        WebElement link=driver.findElement(By.className("cart-link"));
        link.click();

        wait.until(ExpectedConditions.urlToBe(
                "https://prooooo-mu.vercel.app/"
        ));

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://prooooo-mu.vercel.app/",
                "Continue Shopping did not navigate to Products page"
        );
    }

    @Test
    public void displayedImage() throws IOException {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
        //Orignal Image
        WebElement originalImage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(
                                "img[src='https://i.imgur.com/QkIa5tT.jpeg']"
                        )
                )
        );
        String originalImageSrc =
                originalImage.getAttribute("src");

        addProductToCart();

        // Open Cart
        WebElement cart= driver.findElement(By.className("nm-cart-ico"));
        cart.click();

        WebElement cartImage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("img.cart-thumb")
                )
        );

        String cartImageSrc =
                cartImage.getAttribute("src");
        //
        if (!cartImageSrc.equals(originalImageSrc)) {

            // Highlight the incorrect image
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].style.border='4px solid red';" +
                            "arguments[0].style.boxShadow='0 0 10px red';",
                    cartImage
            );

            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File("screenshots/displayedImage_Bug.png");

            destination.getParentFile().mkdirs();

            Files.copy(
                    screenshot.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );
            //Saved image to BugReport
            BugReport.addBug(
                    "Product image is incorrect in Shopping Cart",
                    "The original product image should be displayed.",
                    "A placeholder image (No Image) is displayed instead.",
                    "Low",
                    "High",
                    "screenshots/displayedImage_Bug.png"
            );
        }

        //Verfiy the orignal image equal cart image
        Assert.assertEquals(
                cartImageSrc,
                originalImageSrc,
                "BUG: Product image is incorrect in Shopping Cart!"
        );

    }
    //create file bug report
    @AfterSuite
    public void createBugReport() throws IOException {
        BugReport.generateReport();
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}
