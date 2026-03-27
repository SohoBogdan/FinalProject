package Pages;

import org.openqa.selenium.*;

public class CheckoutOverviewPage extends BasePage {
    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }
    private By checkoutOverviewText = By.xpath("//span[@class='title']");
    private By itemName = By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']");
    private By finishButton = By.xpath("//button[@class='btn btn_action btn_medium cart_button']");
    private By paymentInfo = By.xpath("//div[@data-test='payment-info-label']");


    public String getHeaderText() {
        return waitUtils.waitForElementVisible(checkoutOverviewText).getText();
    }

    public boolean itemIsPresent() {
        return !driver.findElements(itemName).isEmpty();
    }

    public void clickFinishButton(){
        driver.findElement(finishButton).click();
    }

    public String getPaymentInfoText(){
        return  waitUtils.waitForElementVisible(paymentInfo).getText();
    }


}
