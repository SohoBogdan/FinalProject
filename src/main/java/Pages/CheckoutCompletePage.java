package Pages;

import org.openqa.selenium.*;

public class CheckoutCompletePage extends BasePage{
    public CheckoutCompletePage(WebDriver driver){
        super(driver);
    }
    private By checkoutCompleteText = By.xpath("//span[@class='title']");
    private By thankYouText = By.xpath("//h2[@class='complete-header']");
    private By clickBackHomeButton = By.xpath("//button[@class='btn btn_primary btn_small']");

    public String getHeaderText() {
        return waitUtils.waitForElementVisible(checkoutCompleteText).getText();
    }

    public String getThankYouText() {
        return waitUtils.waitForElementVisible(thankYouText).getText();
    }

    public void clickBack(){
        driver.findElement(clickBackHomeButton).click();
    }


}
