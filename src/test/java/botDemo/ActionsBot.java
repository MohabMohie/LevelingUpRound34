package botDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;

public class ActionsBot {
    Wait<WebDriver> wait;

    public ActionsBot(Wait<WebDriver> wait) {
        this.wait = wait;
    }

    public ActionsBot navigateTo(String url) {
        wait.until(d -> {
            System.out.println("Navigating to '" + url + "'. ");
            d.navigate().to(url);
            System.out.println("Navigation was successful.");
            return true;
        });
        return this;
    }

    public ActionsBot type(By locator, String text) {
        wait.until(d -> {
            System.out.println("Typing '" + text + "' into '" + locator + "'. ");
            d.findElement(locator).sendKeys(text);
            System.out.println("Typing was successful.");
            return true;
        });
        return this;
    }

    public ActionsBot click(By locator) {
        wait.until(d -> {
            System.out.println("Clicking '" + locator + "'. ");
            d.findElement(locator).click();
            System.out.println("Clicking was successful.");
            return true;
        });
        return this;
    }

    public ActionsBot assertUrl(String expectedUrl){
        wait.until(d -> {
            String currentUrl = d.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            System.out.println("Asserting current URL is equal to: " + expectedUrl);
            Assert.assertEquals(currentUrl, expectedUrl, "Assertion FAILED");
            System.out.println("Assertion PASSED");
            return true;
        });
        return this;
    }

    public void quitBrowser(){
        wait.until(d -> {
            d.quit();
            System.out.println("Quitting Browser");
            return true;
        });
    }
}
