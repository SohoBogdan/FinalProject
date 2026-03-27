package Pages;

import org.openqa.selenium.*;

public class YourCartPage extends BasePage {
    public YourCartPage(WebDriver driver) {
        super(driver);
    }

    private By yourCartText = By.xpath("//span[@class='title']");
    private By itemName = By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']");
    private By removeButton = By.xpath("//button[@class='btn btn_secondary btn_small cart_button']");
    private By continueShoppingButton = By.xpath("//button[@class='btn btn_secondary back btn_medium']");
    private By checkoutButton = By.xpath("//button[@class='btn btn_action btn_medium checkout_button ']");

    public String getHeaderText() {
        return waitUtils.waitForElementVisible(yourCartText).getText();
    }

    public boolean itemIsPresent() {
        return !driver.findElements(itemName).isEmpty();
    }

    public void removeItem() {
        waitUtils.waitForClickable(removeButton).click();
    }

    public boolean isCartEmpty() {
        return driver.findElements(itemName).isEmpty();
    }

    public void clickContinueShopping(){
        driver.findElement(continueShoppingButton).click();
    }

    public void clickCheckoutButton(){
        driver.findElement(checkoutButton).click();
    }
}

