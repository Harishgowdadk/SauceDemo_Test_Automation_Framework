package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.data.TestData;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTests extends BaseTest {
    private InventoryPage inventory;

    @BeforeMethod
    public void loginBeforeTest() {
        new LoginPage(driver).login(TestData.STANDARD_USER, TestData.PASSWORD);
        inventory = new InventoryPage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void inventoryShowsSixProducts() {
        Assert.assertEquals(inventory.productCount(), 6);
    }

    @Test(groups = {"regression"})
    public void sortProductsByNameAscending() {
        inventory.sortBy("az");
        List<String> actual = inventory.productNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }

    @Test(groups = {"regression"})
    public void sortProductsByPriceDescending() {
        inventory.sortBy("hilo");
        List<Double> prices = new ArrayList<>();
        driver.findElements(org.openqa.selenium.By.cssSelector(".inventory_item_price"))
                .forEach(e -> prices.add(Double.parseDouble(e.getText().replace("$", ""))));
        List<Double> sorted = new ArrayList<>(prices);
        sorted.sort(Collections.reverseOrder());
        Assert.assertEquals(prices, sorted);
    }
}
