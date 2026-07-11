package botDemo.pages;

import botDemo.ActionsBot;
import org.openqa.selenium.By;

public class Login {
    ActionsBot bot;
    By username_input = By.id("user-name");
    By password_input = By.id("password");
    By login_button = By.id("login-button");
    String url = "https://www.saucedemo.com/";

    public Login(ActionsBot bot){
        this.bot = bot;
    }

    public Login navigateTo(){
        bot.navigateTo(url);
        return this;
    }

    public Inventory login(String username, String password){
        bot.type(username_input, username)
                .type(password_input, password)
                .click(login_button);
        return new Inventory(bot);
    }

    public Login loginWithInvalidCredentials(String username, String password){
        bot.type(username_input, username)
                .type(password_input, password)
                .click(login_button);
        return this;
    }
}
