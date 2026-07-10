package demo;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import demo.template.TestCase;

import java.time.Duration;

@Test
public class SynchronizationTests extends TestCase {
    public void testImplicitWait(){
        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");

        By revealButton = By.id("reveal");
        driver.findElement(revealButton).click();

        // Explicit wait for the revealedInput to be displayed before typing into it
        By revealedInput = By.id("revealed");

        // declaration
        Wait<WebDriver> wait;

        // assignation (default WebDriverWait)
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // assignation (custom FluentWait)
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(2))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(NotFoundException.class)
                .ignoring(ElementNotInteractableException.class)
                .ignoring(StaleElementReferenceException.class);

        // calling

        // old syntax (expected condition)
        wait.until(ExpectedConditions.visibilityOfElementLocated(revealedInput));
        driver.findElement(revealedInput).sendKeys("Hello");

        // new syntax (lambda expression)
        // way 1
        wait.until(d -> d.findElement(revealedInput).isDisplayed());
        driver.findElement(revealedInput).sendKeys("Hello");

        // way 2
        wait.until(d -> {
            d.findElement(revealedInput).sendKeys("Hello");
            return true;
        });

    }
}
