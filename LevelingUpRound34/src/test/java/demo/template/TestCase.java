package demo.template;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Test cases start with a navigation
 * Test cases end with a single assertion
 * Test cases are independent
 * The browser session is controlled per test method
 */
public abstract class TestCase {
    public WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        var options = getOptimizedOptions();
        driver = new ChromeDriver(options);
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
