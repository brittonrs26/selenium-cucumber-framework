package com.framework.base;

import com.framework.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        int timeout = Integer.parseInt(ConfigReader.getProperty("timeout"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }
    protected final By pageTitle = By.cssSelector("[data-test='title']");

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    public boolean waitForPageTitle(String expectedTitle) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(pageTitle, expectedTitle));
    }
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Single Shadow DOM: host -> inner target
    protected WebElement getShadowElement(By hostLocator, By targetLocator) {
        WebElement shadowHost = wait.until(ExpectedConditions.presenceOfElementLocated(hostLocator));
        SearchContext shadowRoot = shadowHost.getShadowRoot();
        return shadowRoot.findElement(targetLocator);
    }

    // Nested Shadow DOMs: outerHost -> middleHost -> innerHost -> inner target
    protected WebElement getNestedShadowElement(By... locators) {
        SearchContext currentContext = driver;
        for (int i = 0; i < locators.length - 1; i++) {
            WebElement host = (i == 0)
                    ? wait.until(ExpectedConditions.presenceOfElementLocated(locators[i]))
                    : currentContext.findElement(locators[i]);
            currentContext = host.getShadowRoot();
        }
        return currentContext.findElement(locators[locators.length - 1]);
    }

    // Generic helper in BasePage.java (reusable for any price label across any page)
    protected double getPriceValue(By locator) {
        String text = getText(locator); // e.g., "$29.99", "Item total: $63.96", or "Tax: $5.12"
        String numericOnly = text.replaceAll("[^0-9.]", "");
        return Double.parseDouble(numericOnly);
    }

    //Extracts item prices
    public double getItemPriceByName(String itemName) {
        By priceLocator = By.xpath(
                "//div[@data-test='inventory-item-name' and text()='" + itemName + "']" +
                        "/ancestor::div[@data-test='inventory-item']//div[@data-test='inventory-item-price']"
        );
        return getPriceValue(priceLocator);
    }

    public boolean isItemDisplayed(String itemName) {
        By itemLocator = By.xpath("//div[@data-test='inventory-item-name' and text()='" + itemName + "']");
        return !driver.findElements(itemLocator).isEmpty();
    }
}
