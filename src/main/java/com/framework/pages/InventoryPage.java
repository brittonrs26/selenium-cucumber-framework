package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

//Add products to cart
    private final By backpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By bikeLightButton = By.id("add-to-cart-sauce-labs-bike-light");
    private final By boltShirtButton = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private final By fleeceJacketButton = By.id("add-to-cart-sauce-labs-fleece-jacket");
    private final By onesieButton = By.id("add-to-cart-sauce-labs-onesie");
    private final By redShirtButton = By.id("add-to-cart-test.allthethings()-t-shirt-(red)");

 //Remove button from cart on product page
    private final By undoAddBackpackButton = By.id("remove-from-cart-sauce-labs-backpack");
    private final By undoAddBikeLightButton = By.id("remove-from-cart-sauce-labs-bike-light");
    private final By undoAddBoltShirtButton = By.id("remove-sauce-labs-bolt-t-shirt");
    private final By undoAddFleeceJacketButton  = By.id("remove-sauce-labs-fleece-jacket");
    private final By undoAddOnesieButton = By.id("remove-sauce-labs-onesie");
    private final By undoAddRedShirtButton = By.id("remove-test.allthethings()-t-shirt-(red)");

//Go to cart
    private final By goToCartIcon = By.cssSelector("[data-test='shopping-cart-link']");

    public InventoryPage(WebDriver driver) {super(driver);};

//Page object actions
//Verify page loads

//Button Clicks
    public void addBackpackToCart(){click(backpackButton);}
    public void addBikeLightToCart(){click(bikeLightButton);}
    public void addBoltShirtToCart(){click(boltShirtButton);}
    public void addFleeceJacketToCart(){click(fleeceJacketButton);}
    public void addOnesieToCart(){click(onesieButton);}
    public void addRedShirtToCart(){click(redShirtButton);}

    public void removeBackpackToCart(){click(undoAddBackpackButton);}
    public void removeBikeLightToCart(){click(undoAddBikeLightButton);}
    public void removeBoltShirtToCart(){click(undoAddBoltShirtButton);}
    public void removeFleeceJacketToCart(){click(undoAddFleeceJacketButton);}
    public void removeOnesieToCart(){click(undoAddOnesieButton);}
    public void removeRedShirtToCart(){click(undoAddRedShirtButton);}

// Works for ANY product on InventoryPage by its exact visible label
    public void addItemToCart(String itemName) {
        By addButton = By.xpath(
                "//div[@data-test='inventory-item-name' and text()='" + itemName + "']" +
                        "/ancestor::div[@data-test='inventory-item']//button[contains(@id, 'add-to-cart')]"
        );
        click(addButton);
    }

    public void goToCart(){click(goToCartIcon);}

}
