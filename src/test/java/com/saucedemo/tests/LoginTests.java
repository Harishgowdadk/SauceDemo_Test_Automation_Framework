package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.data.TestData;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    @Test(groups = {"smoke", "regression"})
    public void standardUserCanLogin() {
        new LoginPage(driver).login(TestData.STANDARD_USER, TestData.PASSWORD);
        Assert.assertTrue(new InventoryPage(driver).isLoaded(), "Inventory page should load after login");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(groups = {"regression"})
    public void invalidPasswordShowsError() {
        LoginPage login = new LoginPage(driver);
        login.login(TestData.STANDARD_USER, TestData.INVALID_PASSWORD);
        Assert.assertTrue(login.getErrorMessage().contains("Username and password do not match"));
    }

    @Test(groups = {"regression"})
    public void lockedOutUserSeesError() {
        LoginPage login = new LoginPage(driver);
        login.login(TestData.LOCKED_USER, TestData.PASSWORD);
        Assert.assertTrue(login.getErrorMessage().contains("locked out"));
    }
}
