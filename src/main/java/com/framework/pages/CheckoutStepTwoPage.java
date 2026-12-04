package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutStepTwoPage extends BasePage {

//Form fields
    private final By itemTotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']");

//Buttons
    private final By cancelCheckout = By.id("cancel");
    private final By finishCheckout = By.id("finish");

    public CheckoutStepTwoPage(WebDriver driver) {super(driver);}

//Page object actions
    public double getDisplayedItemTotal() {
        return getPriceValue(itemTotalLabel);
    }

    public double getDisplayedTax() {
        return getPriceValue(taxLabel);
    }

    public double getDisplayedTotal() {
        return getPriceValue(totalLabel);
    }

    public double getCalculatedItemsTotal() {
        double sum = 0.0;
        for (WebElement priceEl : driver.findElements(itemPrices)) {
            String numericOnly = priceEl.getText().replaceAll("[^0-9.]", "");
            sum += Double.parseDouble(numericOnly);
        }
        return sum;
    }

    public boolean isItemInCart(String itemName) {
        By itemLocator = By.xpath("//div[@data-test='inventory-item-name' and text()='" + itemName + "']");
        return !driver.findElements(itemLocator).isEmpty();
    }

    public void cancelCheckout() {click(cancelCheckout);}
    public void finishCheckout() {click(finishCheckout);}
}
