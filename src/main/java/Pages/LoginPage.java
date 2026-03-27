package Pages;

import org.openqa.selenium.*;
import testdata.classes.*;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private By header = By.xpath("//div[@class='login_logo']");
    private By enterUsername = By.id("user-name");
    private By enterPassword = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.xpath("//div[@class='error-message-container error']");

    public String getHeaderText() {
        return driver.findElement(header).getText();
    }

    public String getError() throws InterruptedException {
        Thread.sleep(1000);
        return driver.findElement(errorMessage).getText();

    }

    public void usernameInput(String username) {
        driver.findElement(enterUsername).sendKeys(username);
    }

    public void passwordInput(String password) {
        driver.findElement(enterPassword).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public String getLoginButtonText() {
        return driver.findElement(loginButton).getAttribute("value");
    }


    public void login(String username, String password) {
        usernameInput(username);
        passwordInput(password);
        clickLoginButton();
    }

    public void login(User user) {
        usernameInput(user.getUsername());
        passwordInput(user.getPassword());
        clickLoginButton();
    }

}
