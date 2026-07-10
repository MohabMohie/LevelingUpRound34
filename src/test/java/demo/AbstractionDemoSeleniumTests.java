package demo;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import demo.template.TestCase;

public class AbstractionDemoSeleniumTests extends TestCase {
    @Test
    public void checkGooglePageUrl() {
        driver.get("https://google.com");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        Assert.assertEquals(currentUrl, "https://www.google.com/");
    }

    @Test
    public void checkGooglePageTitle() {
        driver.get("https://google.com");
        String currentPageTitle = driver.getTitle();
        System.out.println("Current Page Title: " + currentPageTitle);
        Assert.assertEquals(currentPageTitle, "Google");
    }

    @Test
    public void checkGoogleLogoIsDisplayed(){
        driver.get("https://google.com");

//        // way #1
//        By logoImage = By.id("hplogo"); //locator
//        WebElement logo = driver.findElement(logoImage); //element
//        boolean isLogoDisplayed = logo.isDisplayed(); //action
//
//        // way #2
//        WebElement logo = driver.findElement(By.id("hplogo")); //locator+element
//        boolean isLogoDisplayed = logo.isDisplayed(); //action

        // way #3
        By logoImage = By.id("hplogo"); //locator
        boolean isLogoDisplayed = driver.findElement(logoImage).isDisplayed(); //element+action

//        try {
//            driver.findElement(logoImage).click();
//        } catch (NoSuchElementException ignored) {
//        }
//
//       if (!driver.findElements(logoImage).isEmpty())
//           driver.findElement(logoImage).click();

//        driver.findElement(logoImage).sendKeys("Hello");

//        driver.findElement(logoImage).getText();
//        driver.findElement(logoImage).getAttribute("src");
//        driver.findElement(logoImage).getDomAttribute("alt");
//        driver.findElement(logoImage).getDomProperty("alt");
//        driver.findElement(logoImage).getCssValue("width");

        System.out.println("Is Logo Displayed: " + isLogoDisplayed);
        Assert.assertTrue(isLogoDisplayed, "Google Logo is not displayed");
    }
}
