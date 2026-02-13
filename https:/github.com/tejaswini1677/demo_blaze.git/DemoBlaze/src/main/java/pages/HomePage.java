package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
// ✅ log4j2 imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HomePage {

    WebDriver driver;
    Actions actions;

    private static final Logger logger = LogManager.getLogger(HomePage.class);
   
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        logger.info("HomePage initialized");
    }

   
    By loginLink = By.xpath("//a[normalize-space()='Log in']");
    By usernameField = By.xpath("//input[contains(@id,'loginusername')]");
    By passwordField = By.xpath("//input[contains(@id,'loginpassword')]");
    By loginButton = By.xpath("//button[normalize-space()='Log in']");

    public void openApplication() {
        logger.info("Opening DemoBlaze application");
        driver.get("https://www.demoblaze.com/");
    }

    public void clickLogin() throws InterruptedException {
        logger.info("Clicking Login link");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        Thread.sleep(1000);
    }



    public void enterUsername(String username) throws InterruptedException {
        logger.info("Entering username");
        Thread.sleep(2000);
        WebElement user = driver.findElement(usernameField);
        for (char c : username.toCharArray()) {
            user.sendKeys(String.valueOf(c));
            Thread.sleep(1000);
        }
    }

    public void enterPassword(String password) throws InterruptedException {
        logger.info("Entering password");
        WebElement pass = driver.findElement(passwordField);
        for (char c : password.toCharArray()) {
            pass.sendKeys(String.valueOf(c));
            Thread.sleep(1000);
        }
    }

    public void submitLogin() throws InterruptedException {
        logger.info("Submitting login form");
        driver.findElement(loginButton).click();
        Thread.sleep(1000);
        
    }
}

