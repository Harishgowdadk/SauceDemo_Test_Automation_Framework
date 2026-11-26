package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By cartItems = By.cssSelector(".cart_item");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) { super(driver); }

    public int itemCount() { return driver.findElements(cartItems).size(); }

    public boolean containsProduct(String name) {
        return driver.findElements(By.cssSelector(".inventory_item_name"))
                .stream().anyMatch(e -> e.getText().equals(name));
    }

    public void removeProduct(String slug) { driver.findElement(By.id("remove-" + slug)).click(); }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public void continueShopping() { driver.findElement(continueShoppingButton).click(); }
}
