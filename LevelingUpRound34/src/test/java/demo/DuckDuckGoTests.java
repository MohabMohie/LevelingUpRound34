package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import demo.template.TestCase;

@Test
public class DuckDuckGoTests extends TestCase {

    @BeforeMethod
    public void beforeDuckDuckMethod() {
        driver.get("https://duckduckgo.com");
    }

    public void checkDuckDuckGoPageUrl() {
        By duckDuckGoLogo = By.xpath("(//a[@title='Learn about DuckDuckGo']//img)[2]");

        // copy xpath (relative xpath) 21n
        // //*[@id="__next"]/div/div/main/article/div[1]/div[1]/div[2]/div/header/div/section[1]/a/picture/img

        // copy full xpath (absolute xpath) 21n
        // html/body/div/div/div/main/article/div[1]/div[1]/div[2]/div/header/div/section[1]/a/picture/img

        // xpath rules
        //tagName[@attribute='value']

        //tagName[@attribute]
        //tagName[@attribute1][@attribute2]

        //*[@attribute='value']

        //tagName[text()='value']
        //tagName[text()]

        //tagName[.='value']

        //tagName[contains(@attribute,'value')]
        //tagName[contains(text(),'value')]

        //text()[contains(.,'value')]

        //text()
        //normalize-space()
        //.

        //xpath axes

        //tagName[@attribute='value']/relationship::targetTagName[@attribute='value']

        //text()[contains(., 'checkbox 1')]/preceding-sibling::input

        //text()[normalize-space()='checkbox 1']/preceding-sibling::input


        //parent/tagName
        //grandParent//tagName

        //  (//tagName[@attribute='value'])[index]


        //a[@title='Learn about DuckDuckGo']/picture/img[@src][@alt]

        //a[@title='Learn about DuckDuckGo']//img
//        (//a[@title='Learn about DuckDuckGo']//img)[1]

/*
        (//td[text()='Ernst Handel']/following-sibling::td)[2]
        (//td[text()='Ernst Handel']/parent::tr/td)[3]
        (//tr[contains(., 'Ernst Handel')]/td)[3]
*/

        var actualResult = driver.findElement(duckDuckGoLogo).isDisplayed();
        Assert.assertTrue(actualResult, "Duck Duck Go Logo is not displayed");
    }

    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Search for [Selenium WebDriver]
     * Assert that the link of the first result is [https://www.selenium.dev/documentation/webdriver/]
     * Close Google Chrome
     */
    public void searchForSeleniumWebDriverAndCheckFirstResult(){
        // Open Google Chrome
//        // Navigate to [https://duckduckgo.com/]
//        driver.get("https://duckduckgo.com");
        // Search for [Selenium WebDriver]
        By searchInput =
                By.id("searchbox_input");
//                By.xpath("//*[@id='searchbox_input']");

        // Performance
        // Reliability, Scalability, Maintainability

        // way 1
        driver.findElement(searchInput).sendKeys("Selenium WebDriver", Keys.ENTER);

//        // way 2
//        driver.findElement(searchInput).sendKeys("Selenium WebDriver");
//        driver.findElement(searchInput).sendKeys(Keys.ENTER);
//
//        // way 3
//        WebElement searchInputElem = driver.findElement(searchInput);
//        searchInputElem.sendKeys("Selenium WebDriver");
//        searchInputElem.sendKeys(Keys.ENTER);

        // Assert that the link of the first result is [https://www.selenium.dev/documentation/webdriver/]
        By firstResultLabel = By.xpath("(//a[@data-testid='result-extras-url-link'])[1]");
        var actualResult = driver.findElement(firstResultLabel).getDomAttribute("href");
        Assert.assertEquals(actualResult, "https://www.selenium.dev/documentation/webdriver/", "The first result link is not as expected");
    }

}