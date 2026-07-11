package botDemo;

import botDemo.pages.Inventory;
import botDemo.pages.Login;
import botDemo.templates.TestCase;
import org.testng.annotations.Test;

@Test
public class SauceDemoTests extends TestCase {
    /**
     * navigate to <a href="https://www.saucedemo.com/">https://www.saucedemo.com/</a>
     * login using standard_user, secret_sauce
     * validate that you are on the inventory page <a href="https://www.saucedemo.com/inventory.html">https://www.saucedemo.com/inventory.html</a>
     */
    public void successfulLoginTest() {
        Login loginPage = new Login(bot);
        loginPage.navigateTo();
        loginPage.login("standard_user", "secret_sauce");

        Inventory inventoryPage = new Inventory(bot);
        inventoryPage.assertInventoryPageUrl();
    }

    public void successfulLoginFluentTest() {
        new Login(bot)
                .navigateTo()
                .login("standard_user", "secret_sauce")
                .assertInventoryPageUrl();
    }

}
