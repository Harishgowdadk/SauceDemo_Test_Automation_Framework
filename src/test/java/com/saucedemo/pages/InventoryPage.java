package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");

    public InventoryPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryItems)).isDisplayed();
    }

    public int productCount() { return driver.findElements(inventoryItems).size(); }

    public List<String> productNames() {
        return driver.findElements(By.cssSelector(".inventory_item_name"))
                .stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void sortBy(String optionValue) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(sortDropdown))).selectByValue(optionValue);
    }

    public void addProductToCart(String productSlug) {
        driver.findElement(By.id("add-to-cart-" + productSlug)).click();
    }

    public void removeProductFromCart(String productSlug) {
        driver.findElement(By.id("remove-" + productSlug)).click();
    }

    public String cartCount() {
        return driver.findElements(cartBadge).isEmpty() ? "0" : driver.findElement(cartBadge).getText();
    }

    public void openCart() { driver.findElement(cartLink).click(); }
}
