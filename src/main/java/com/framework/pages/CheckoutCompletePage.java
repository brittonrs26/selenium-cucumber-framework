package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

//Form messages
    private final By orderCompleteMsg = By.cssSelector("[data-testid='complete-header']");

//Buttons
    private final By backHomeButton = By.id("back-to-products");
    private final By generatePDFButton = By.id("generate-pdf-order");

public CheckoutCompletePage(WebDriver driver) {super(driver);}

//Object actions
    public void clickHomeButton() {click(backHomeButton);}
    public void generateOrderPDF() {click(generatePDFButton);}

    public String getOrderCompleteMessage(){
        return driver.findElement(orderCompleteMsg).getText();
    }
}
