package botDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;

public class ActionsBot {
    Wait<WebDriver> wait;

    public ActionsBot(Wait<WebDriver> wait) {
        this.wait = wait;
    }

    public void type(By locator, String text) {
        wait.until(d -> {
            System.out.println("Typing '" + text + "' into '" + locator + "'. ");
            d.findElement(locator).sendKeys(text);
            System.out.println("Typing was successful.");
            return true;
        });
    }

    public void click(By locator) {
        wait.until(d -> {
            System.out.println("Clicking '" + locator + "'. ");
            d.findElement(locator).click();
            System.out.println("Clicking was successful.");
            return true;
        });
    }
}
