package Pages;

import org.openqa.selenium.*;

public class BackToProductsPage extends BasePage{
    public BackToProductsPage(WebDriver driver){
        super(driver);
    }

    private By backToProductsText = By.xpath("//button[@id='back-to-products']");
    private By productName = By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']");
    private By addToCart = By.xpath("//button[@id='add-to-cart']");
    private By shoppingCartBadge = By.xpath("//span[@class='shopping_cart_badge']");



    public String getHeaderText() {
        return waitUtils.waitForElementVisible(backToProductsText).getText();
    }

    public boolean itemIsPresent() {
        return !driver.findElements(productName).isEmpty();
    }

    public void addItemToCart(){
        driver.findElement(addToCart).click();
    }
    public int isProductAddedToCart() {
        return Integer.parseInt(
                waitUtils.waitForElementVisible(shoppingCartBadge).getText());
    }

    public void clickShoppingCartBadge(){
        waitUtils.waitForClickable(shoppingCartBadge).click();

    }





}
