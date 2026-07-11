package botDemo.pages;

import botDemo.ActionsBot;

public class Inventory {
    String url = "https://www.saucedemo.com/inventory.html";
    ActionsBot bot;

    public Inventory(ActionsBot bot){
        this.bot = bot;
    }

    public void assertInventoryPageUrl(){
        bot.assertUrl(url);
    }

}
