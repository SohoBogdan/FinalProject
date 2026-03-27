package Driver;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.*;

public class WaitUtils {
    protected WebDriver driver;
    public static WebDriverWait wait;
    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

}
