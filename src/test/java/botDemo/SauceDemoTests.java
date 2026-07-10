package botDemo;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

@Test
public class SauceDemoTests {
    WebDriver driver;
    Wait<WebDriver> wait;
    ActionsBot bot;

    /**
     * navigate to <a href="https://www.saucedemo.com/">https://www.saucedemo.com/</a>
     * login using standard_user, secret_sauce
     * validate that you are on the inventory page <a href="https://www.saucedemo.com/inventory.html">https://www.saucedemo.com/inventory.html</a>
     */
    public void successfulLoginTest() {
        // navigate to saucedemo
        driver.navigate().to("https://www.saucedemo.com/");

        // identify login fields
        By username_input = By.id("user-name");
        By password_input = By.id("password");
        By login_button = By.id("login-button");

        bot.type(username_input, "standard_user");
        bot.type(password_input, "secret_sauce");
        bot.click(login_button);

        // user will be redirected to the inventory page
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        System.out.println("Asserting current URL is equal to: " + "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html", "Assertion FAILED");
        System.out.println("Assertion PASSED");
    }

    @BeforeMethod
    public void beforeMethod() {
        driver = new ChromeDriver(getOptimizedOptions());
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(2))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(NotFoundException.class)
                .ignoring(ElementNotInteractableException.class)
                .ignoring(StaleElementReferenceException.class);

        bot =  new ActionsBot(wait);
    }

    @AfterMethod
    public void afterMethod() {
        driver.quit();
    }

    private static ChromeOptions getOptimizedOptions() {
        ChromeOptions options = new ChromeOptions();

        // Essential execution mode
//        options.addArguments("--headless");

        // CI/CD-specific stability
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // Performance & consistency
        options.addArguments("--disable-extensions");
        options.addArguments("--window-size=1920,1080");

        return options;
    }

}
