//package tests;
//
//import base.BaseTest;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//import pages.*;
//
//public class OrderPlacementTest extends BaseTest {
//
//    @Test
//    public void placeOrderSuccessfully() {
//
//        LoginPage loginPage = new LoginPage(driver);
//        ProductsPage productsPage = new ProductsPage(driver);
//        CartPage cartPage = new CartPage(driver);
//        CheckoutPage checkoutPage = new CheckoutPage(driver);
//        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
//
//        // Login
//        loginPage.login("standard_user", "secret_sauce");
//
//        // Add product
//        productsPage.addProductToCart();
//        productsPage.goToCart();
//
//        // Checkout
//        cartPage.clickCheckout();
//        checkoutPage.isCheckoutPageDisplayed();
//        checkoutPage.enterCheckoutInfo();
//        checkoutPage.finishOrder();
//
//        // Assertion
//        Assert.assertEquals(
//                completePage.getConfirmationMessage(),
//                "Thank you for your order!"
//        );
//    }
//}