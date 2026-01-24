package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.TestBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.aventstack.extentreports.ExtentTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LoginTest extends TestBase {

    private static final Logger logger = LogManager.getLogger(LoginTest.class);
    private LoginPage loginPage;
    private ExtentTest test;
    private List<String> logs;

    @BeforeClass
    public void beforeClass() {
        setup();
        loginPage = new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void beforeMethod() {
        logs = new ArrayList<>();
    }

    @AfterClass
    public void afterClass() {
        attachLogToReport();
        tearDown();
    }

    // Utility для скриншотов
    private String takeScreenshot(String testName) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = "screenshots/" + testName + ".png";
        try {
            FileHandler.copy(srcFile, new File(path));
        } catch (IOException e) {
            logger.error("Failed to save screenshot: " + e.getMessage());
        }
        return path;
    }

    @Test(priority = 1)
    public void validLoginTest() {
        test = extent.createTest("validLoginTest");
        logger.info("Starting validLoginTest");
        logs.add("INFO: Starting validLoginTest");

        driver.get("https://www.saucedemo.com/");
        logs.add("INFO: Opened saucedemo homepage");

        loginPage.enterUsername("standard_user");
        logs.add("INFO: Entered username");
        loginPage.enterPassword("secret_sauce");
        logs.add("INFO: Entered password");
        loginPage.clickLoginButton();
        logs.add("INFO: Clicked login button");

        try {
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "Login failed, inventory page not reached");
            logger.info("Login successful, navigated to inventory page");
            logs.add("INFO: Login successful, navigated to inventory page");
            test.pass("Login successful, navigated to inventory page");
            attachLogsToTest(test, logs);
        } catch (AssertionError e) {
            logger.error("Login test failed: " + e.getMessage());
            logs.add("ERROR: " + e.getMessage());
            String screenshot = takeScreenshot("validLoginTest");
            test.fail("Login test failed").addScreenCaptureFromPath(screenshot);
            attachLogsToTest(test, logs);
            throw e;
        }
    }

    @Test(priority = 2)
    public void addToCartTest() {
        test = extent.createTest("addToCartTest");
        logger.info("Starting addToCartTest");
        logs.add("INFO: Starting addToCartTest");

        try {
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            logs.add("INFO: Clicked add to cart for backpack");
            Assert.assertTrue(driver.findElement(By.className("shopping_cart_badge")).isDisplayed(),
                    "Item not added to cart");
            logger.info("Item added to cart successfully");
            logs.add("INFO: Item added to cart successfully");
            test.pass("Item added to cart successfully");
            attachLogsToTest(test, logs);
        } catch (Exception e) {
            logger.error("Add to cart failed: " + e.getMessage());
            logs.add("ERROR: Add to cart failed: " + e.getMessage());
            String screenshot = takeScreenshot("addToCartTest");
            test.fail("Add to cart failed").addScreenCaptureFromPath(screenshot);
            attachLogsToTest(test, logs);
            throw e;
        }
    }

    @Test(priority = 3)
    public void checkoutTest() {
        test = extent.createTest("checkoutTest");
        logger.info("Starting checkoutTest");
        logs.add("INFO: Starting checkoutTest");

        try {
            driver.findElement(By.className("shopping_cart_link")).click();
            logs.add("INFO: Opened cart page");
            driver.findElement(By.id("checkout")).click();
            logs.add("INFO: Clicked checkout");

            // Заполнение формы checkout
            driver.findElement(By.id("first-name")).sendKeys("Tester");
            logs.add("INFO: Entered first name");
            driver.findElement(By.id("last-name")).sendKeys("Tester");
            logs.add("INFO: Entered last name");
            driver.findElement(By.id("postal-code")).sendKeys("050000");
            logs.add("INFO: Entered postal code");
            driver.findElement(By.id("continue")).click();
            logs.add("INFO: Clicked continue");

            driver.findElement(By.id("finish")).click();
            logs.add("INFO: Clicked finish");

            // Проверка успешного завершения
            String completeText = driver.findElement(By.className("complete-header")).getText();
            Assert.assertEquals(completeText, "Thank you for your order!");
            logger.info("Checkout completed successfully");
            logs.add("INFO: Checkout completed successfully");
            test.pass("Checkout completed successfully");
            attachLogsToTest(test, logs);
        } catch (AssertionError e) {
            logger.error("Checkout test failed: " + e.getMessage());
            logs.add("ERROR: Checkout assertion failed: " + e.getMessage());
            String screenshot = takeScreenshot("checkoutTest");
            test.fail("Checkout test failed").addScreenCaptureFromPath(screenshot);
            attachLogsToTest(test, logs);
            throw e;
        } catch (Exception e) {
            logger.error("Checkout test encountered an error: " + e.getMessage());
            logs.add("ERROR: Checkout encountered error: " + e.getMessage());
            String screenshot = takeScreenshot("checkoutTest");
            test.fail("Checkout test encountered an error").addScreenCaptureFromPath(screenshot);
            attachLogsToTest(test, logs);
            throw e;
        }
    }

    private void attachLogsToTest(ExtentTest test, List<String> logs) {
        if (logs == null || logs.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String line : logs) {
            sb.append(line).append("\n");
        }
        String content = sb.toString()
                .replace("<", "&lt;")
                .replace(">", "&gt;");
        test.info("<details><summary style='cursor:pointer;font-weight:bold;'>View Logs</summary><pre>" + content + "</pre></details>");
    }
}
