package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage{

//Cart icon and buttons
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By checkoutButton = By.id("checkout");

//Remove items from cart page
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");
    private final By removeBikeLight = By.id("remove-sauce-labs-bike-light");
    private final By removeBoltShirt = By.id("remove-sauce-labs-bolt-shirt");
    private final By removeFleeceJacket = By.id("remove-sauce-labs-fleece-jacket");
    private final By removeOnesie = By.id("remove-sauce-labs-onesie");
    private final By removeRedShirt = By.id("remove-test.allthethings()-t-shirt-(red)");

public CartPage(WebDriver driver) {super(driver);}

//Page object actions

    public void clickContinueShoppingButton(){click(continueShoppingButton);}
    public void clickCheckoutButton(){click(checkoutButton);}
    public void clickRemoveBackpackButton(){click(removeBackpack);}
    public void clickRemoveBikeLightButton(){click(removeBikeLight);}
    public void clickRemoveBoltShirtButton(){click(removeBoltShirt);}
    public void clickRemoveFleeJacketButton(){click(removeFleeceJacket);}
    public void clickRemoveOnesieButton(){click(removeOnesie);}
    public void clickRemoveRedShirtButton(){click(removeRedShirt);}

}
