import Driver.*;
import Pages.*;
import org.openqa.selenium.*;
import org.testng.*;
import org.testng.annotations.*;
import testdata.*;
import testdata.classes.*;
import testdata.pages.*;

public class BaseTest {
    static WebDriver driver;
    static LoginPage loginPage;
    static ProductsPage productsPage;
    static YourCartPage yourCart;
    static CheckoutInformationPage checkoutInformationPage;
    static BackToProductsPage backToProductsPage;
    static CheckoutOverviewPage checkoutOverviewPage;
    static CheckoutCompletePage checkoutCompletePage;

    User mainUser = new User("user");

    @BeforeMethod
    public void before() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        yourCart = new YourCartPage(driver);
        checkoutInformationPage = new CheckoutInformationPage(driver);
        backToProductsPage = new BackToProductsPage(driver);
        checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutCompletePage = new CheckoutCompletePage(driver);
        driver.get(URL.MAIN);
        Assert.assertEquals(loginPage.getHeaderText(), LoginTestData.HEADER_TITLE);

    }

    @AfterMethod
    public void after() {
        driver.quit();
    }
}