import Pages.*;
import org.testng.*;
import org.testng.annotations.*;
import testdata.pages.*;
import utils.*;

import java.util.*;

public class ProductTests extends BaseTest {

    @BeforeMethod
    @Override
    public void before() {
        super.before();
        loginPage.login(mainUser);
        Assert.assertEquals(productsPage.getHeaderText(), ProductsTestData.PRODUCTS_TITLE);
    }


    @Test
    public void addAndRemoveItemToCart() {

        productsPage.addItemToCart();
        Assert.assertEquals(productsPage.isProductAddedToCart(), 1, "Cosul este gol");
        productsPage.clickShoppingCart();
        Assert.assertEquals(yourCart.getHeaderText(), YourCartTestData.YOURCART_TITLE);
        Assert.assertTrue(yourCart.itemIsPresent());
        yourCart.removeItem();
        Assert.assertTrue(yourCart.isCartEmpty());
        yourCart.clickContinueShopping();
        Assert.assertEquals(productsPage.getHeaderText(), ProductsTestData.PRODUCTS_TITLE);

    }

    @Test
    public void checkoutWithMissingData() {

        productsPage.addItemToCart();
        Assert.assertEquals(productsPage.isProductAddedToCart(), 1, "Cosul este gol");
        productsPage.clickShoppingCart();
        Assert.assertEquals(yourCart.getHeaderText(), YourCartTestData.YOURCART_TITLE);
        Assert.assertTrue(yourCart.itemIsPresent());
        yourCart.clickCheckoutButton();
        Assert.assertEquals(checkoutInformationPage.getHeaderText(), CheckoutInfoTestData.CHECKOUT_INFORMATION_TITLE);
        checkoutInformationPage.clickSubmitButton();
        Assert.assertEquals(checkoutInformationPage.getErrorMessage(), CheckoutInfoTestData.ERROR_FIRST_NAME_REQUIRED);

    }

    @Test
    public void longCharacters() {
        productsPage.clickItem();
        Assert.assertEquals(backToProductsPage.getHeaderText(), BackToProductsTestData.BACK_TO_PRODUCTS);
        Assert.assertTrue(backToProductsPage.itemIsPresent());
        backToProductsPage.addItemToCart();
        Assert.assertEquals(backToProductsPage.isProductAddedToCart(), 1, "Cosul este gol");
        backToProductsPage.clickShoppingCartBadge();
        Assert.assertEquals(yourCart.getHeaderText(), YourCartTestData.YOURCART_TITLE);
        Assert.assertTrue(yourCart.itemIsPresent());
        yourCart.clickCheckoutButton();
        Assert.assertEquals(checkoutInformationPage.getHeaderText(), CheckoutInfoTestData.CHECKOUT_INFORMATION_TITLE);
        String invalidFirstName = RandomGenerator.stringValue(31);
        String lastName = RandomGenerator.stringValue(30);
        String invalidPostalCode = RandomGenerator.numericStringValue(7);
        checkoutInformationPage.userData(invalidFirstName, lastName, invalidPostalCode);
        String actualError = checkoutInformationPage.getErrorMessage();
        Assert.assertEquals(actualError, "Introduceti maxim 30 de caractere !", "Bug : Userul poate introduce mai mult de 30 de caractere!");

    }

    @Test
    public void completeOrder() {
        productsPage.clickItem();
        Assert.assertEquals(backToProductsPage.getHeaderText(), BackToProductsTestData.BACK_TO_PRODUCTS);
        Assert.assertTrue(backToProductsPage.itemIsPresent());
        backToProductsPage.addItemToCart();
        Assert.assertEquals(backToProductsPage.isProductAddedToCart(), 1, "Cosul este gol");
        backToProductsPage.clickShoppingCartBadge();
        Assert.assertEquals(yourCart.getHeaderText(), YourCartTestData.YOURCART_TITLE);
        Assert.assertTrue(yourCart.itemIsPresent());
        yourCart.clickCheckoutButton();
        Assert.assertEquals(checkoutInformationPage.getHeaderText(), CheckoutInfoTestData.CHECKOUT_INFORMATION_TITLE);
        String firstName = RandomGenerator.stringValue(30);
        String lastName = RandomGenerator.stringValue(30);
        String postalCode = RandomGenerator.numericStringValue(6);
        checkoutInformationPage.userData(firstName, lastName, postalCode);
        Assert.assertEquals(checkoutOverviewPage.getHeaderText(), CheckoutOverviewTestData.CHECKOUT_OVERVIEW_TITLE);
        Assert.assertTrue(checkoutOverviewPage.itemIsPresent());
        Assert.assertEquals(checkoutOverviewPage.getPaymentInfoText(), CheckoutOverviewTestData.PAYMENT_INFO_TITLE);
        checkoutOverviewPage.clickFinishButton();
        Assert.assertEquals(checkoutCompletePage.getHeaderText(), CheckoutCompleteTestData.CHECKOUT_COMPLETE_TITLE);
        Assert.assertEquals(checkoutCompletePage.getThankYouText(), CheckoutCompleteTestData.THANKYOU_TITLE);
        checkoutCompletePage.clickBack();
        Assert.assertEquals(productsPage.getHeaderText(), ProductsTestData.PRODUCTS_TITLE);


    }

    @Test
    public void verifyDefaultSortingIsAToZ() {

        List<String> productsList = productsPage.getAllProductNames();
        List<String> expectedList = new ArrayList<>(productsList);
        Collections.sort(expectedList);
        Assert.assertEquals(productsList, expectedList);
    }

    @Test
    public void filterFromZToA() {
        productsPage.selectDropDown("za");
        List<String> productsList = productsPage.getAllProductNames();
        List<String> expectedList = new ArrayList<>(productsList);
        expectedList.sort(Collections.reverseOrder());
        Assert.assertEquals(productsList, expectedList);
    }

    @Test
    public void filterFromLowToHigh() {
        productsPage.selectDropDown("lohi");
        List<Double> listPrices = productsPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(listPrices);
        Collections.sort(expectedPrices);
        Assert.assertEquals(listPrices, expectedPrices);
    }

    @Test
    public void filterFromHighToLow() {
        productsPage.selectDropDown("hilo");
        List<Double> listPrices = productsPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(listPrices);
        expectedPrices.sort(Collections.reverseOrder());
        Assert.assertEquals(listPrices, expectedPrices);
    }


}
