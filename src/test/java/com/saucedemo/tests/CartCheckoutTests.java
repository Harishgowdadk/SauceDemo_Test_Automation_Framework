package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.data.TestData;
import com.saucedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartCheckoutTests extends BaseTest {
    private InventoryPage inventory;

    @BeforeMethod
    public void loginBeforeTest() {
        new LoginPage(driver).login(TestData.STANDARD_USER, TestData.PASSWORD);
        inventory = new InventoryPage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void addAndRemoveProductFromCart() {
        inventory.addProductToCart("sauce-labs-backpack");
        Assert.assertEquals(inventory.cartCount(), "1");
        inventory.openCart();
        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.itemCount(), 1);
        Assert.assertTrue(cart.containsProduct("Sauce Labs Backpack"));
        cart.removeProduct("sauce-labs-backpack");
        Assert.assertEquals(cart.itemCount(), 0);
    }

    @Test(groups = {"regression"})
    public void checkoutCompletesSuccessfully() {
        inventory.addProductToCart("sauce-labs-backpack");
        inventory.openCart();
        new CartPage(driver).clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterInformation(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.POSTAL_CODE);
        Assert.assertTrue(checkout.getSubtotal().contains("$29.99"));
        checkout.finishOrder();
        Assert.assertEquals(checkout.getConfirmation(), "Thank you for your order!");
    }
}
