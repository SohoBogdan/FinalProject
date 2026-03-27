package Pages;

import org.openqa.selenium.*;

public class CheckoutInformationPage extends BasePage {
    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    private By checkoutInformationText = By.xpath("//span[@class='title']");
    private By submitButton = By.xpath("//input[@type='submit']");
    private By errorMessage = By.xpath("//h3[@data-test='error']");
    private By enterFirstName = By.xpath("//input[@data-test='firstName']");
    private By enterLastName = By.xpath("//input[@data-test='lastName']");
    private By enterPostalCode = By.xpath("//input[@data-test='postalCode']");


    public String getHeaderText() {
        return waitUtils.waitForElementVisible(checkoutInformationText).getText();
    }

    public String getErrorMessage() {
        try {
            return waitUtils.waitForElementVisible(errorMessage).getText();
        } catch (TimeoutException e) {
            return "Userul a putut introduce mai mult de 30 de caractere";
        }
    }

    public void clickSubmitButton() {
        driver.findElement(submitButton).click();
    }

    public void enterFirstName(String firstName) {
        driver.findElement(enterFirstName).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(enterLastName).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(enterPostalCode).sendKeys(postalCode);
    }

    public void userData(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickSubmitButton();
    }

}
