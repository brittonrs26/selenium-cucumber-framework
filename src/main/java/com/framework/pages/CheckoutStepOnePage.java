package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepOnePage extends BasePage {

//Form fields
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipCodeField = By.id("postal-code");

//Buttons
    private final By cancelCheckout = By.id("cancel");
    private final By continueButton = By.id("continue");

public CheckoutStepOnePage(WebDriver driver) {super(driver);}

//Page object actions
    public void enterFirstName(String firstName) {type(firstNameField, firstName);}
    public void enterLastName(String lastName) {type(lastNameField, lastName);}
    public void enterZipCode(String zipCode) {type(zipCodeField, zipCode);}
    public void clickCancelCheckout() {click(cancelCheckout);}
    public void clickContinue() {click(continueButton);}
    
}
