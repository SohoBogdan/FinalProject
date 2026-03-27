package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.util.*;

import static Driver.WaitUtils.wait;

public class ProductsPage extends BasePage {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    private By productsText = By.xpath("//span[@class='title']");
    private By hamburgerButton = By.id("react-burger-menu-btn");
    private By logoutButton = By.id("logout_sidebar_link");
    private By addToCart = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private By shoppingCartBadge = By.xpath("//span[@class='shopping_cart_badge']");
    private By itemClick = By.xpath("//div[@class='inventory_item_name ' and text()='Sauce Labs Bolt T-Shirt']");
    private By dropDownMenu = By.xpath("//select[@class='product_sort_container']");
    private By allItemNames = By.className("inventory_item_name");
    private By allItemPrices = By.className("inventory_item_price");

    public String getHeaderText() {
        return driver.findElement(productsText).getText();
    }

    public void clickHamburgerButton() {
        waitUtils.waitForClickable(hamburgerButton).click();
    }

    public void clickLogoutButton() {
        waitUtils.waitForClickable(logoutButton).click();
    }

    public void addItemToCart() {
        driver.findElement(addToCart).click();
    }

    public int isProductAddedToCart() {
        return Integer.parseInt(waitUtils.waitForElementVisible(shoppingCartBadge).getText());
    }

    public void clickShoppingCart() {
        waitUtils.waitForClickable(shoppingCartBadge).click();
    }

    public void clickItem() {
        driver.findElement(itemClick).click();
    }

    public void logout() {
        clickHamburgerButton();
        clickLogoutButton();
    }


    public void selectDropDown(String value) {
        Select dropdown = new Select(driver.findElement(dropDownMenu));
        dropdown.selectByValue(value);
    }

    public List<String> getAllProductNames() {
        waitUtils.waitForElementVisible(allItemNames);
        List<WebElement> foundElements = driver.findElements(allItemNames);
        List<String> nameList = new ArrayList<>();
        for (WebElement element : foundElements) {
            nameList.add(element.getText());
        }
        return nameList;
    }
    public List<Double> getAllProductPrices() {
        waitUtils.waitForElementVisible(allItemPrices);
        List<WebElement> foundElements = driver.findElements(allItemPrices);
        List<Double> priceList = new ArrayList<>();

        for (WebElement element : foundElements) {
            String noDolar = element.getText().replace("$", "");
            double priceNumber = Double.parseDouble(noDolar);
            priceList.add(priceNumber);
        }

        return priceList;
    }


}
