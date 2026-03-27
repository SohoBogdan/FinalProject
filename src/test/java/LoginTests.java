import org.testng.*;
import org.testng.annotations.*;
import testdata.pages.*;
import utils.*;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin(){
        loginPage.login(mainUser);
        Assert.assertEquals(productsPage.getHeaderText(), ProductsTestData.PRODUCTS_TITLE);
    }

    @Test
    public void validLogout(){
        loginPage.login(mainUser);
        Assert.assertEquals(productsPage.getHeaderText(), ProductsTestData.PRODUCTS_TITLE);
        productsPage.logout();
        Assert.assertEquals(loginPage.getLoginButtonText(), "Login");;

    }
    @Test
    public void loginWithMissingCredentials() throws InterruptedException {
        loginPage.login("", "");
        Assert.assertEquals(loginPage.getError(), LoginTestData.LOGIN_WITH_MISSING_CREDENTIALS);

    }

    @Test
    public void loginWithLockedUser() throws InterruptedException {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertEquals(loginPage.getError(), LoginTestData.LOGIN_WITH_LOCKED_OUT_USER);

    }

}
