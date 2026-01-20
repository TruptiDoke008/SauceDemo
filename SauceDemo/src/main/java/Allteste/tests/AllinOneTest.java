package Allteste.tests;

import Allteste.pageobjects.*;
import Allteste.dataprovider.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AllinOneTest extends BaseTest {

    @Test(dataProvider = "loginAndProductData",
          dataProviderClass = TestDataProvider.class)
    public void endToEndTest(String username, String password, String productName) {

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);
        ConfirmationPage confirmationPage = new ConfirmationPage(driver, wait);

        loginPage.openUrl("https://www.saucedemo.com/");
        loginPage.login(username, password);

        inventoryPage.waitForPageLoad();
        inventoryPage.addProductToCart(productName);
        inventoryPage.goToCart();

        Assert.assertTrue(cartPage.isProductInCart(productName),
                "Product not found in cart");

        cartPage.clickCheckout();
        checkoutPage.enterCheckoutInfo("John", "Doe", "12345");
        checkoutPage.finishCheckout();

        String message = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(message.contains("Thank you"),
                "Order not completed");
    }
}
