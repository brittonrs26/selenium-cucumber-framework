package com.framework.stepDefinitions;

import com.framework.base.BasePage;
import com.framework.pages.*;
import com.framework.utils.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CheckoutSteps {
    private WebDriver driver = DriverFactory.getDriver();
    private BasePage basePage = new BasePage(driver);
    private InventoryPage inventoryPage = new InventoryPage(driver);
    private CartPage cartPage = new CartPage(driver);
    private CheckoutStepOnePage checkoutStepOnePage = new CheckoutStepOnePage(driver);
    private CheckoutStepTwoPage checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
    private CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);

    private Scenario scenario;
    private final Map<String, Double> catalogPrices = new LinkedHashMap<>();

    @Before(order = 1)
    public void setUpSteps(Scenario scenario) {
        this.scenario = scenario;
        this.driver = DriverFactory.getDriver();
        this.basePage = new BasePage(driver);
        this.inventoryPage = new InventoryPage(driver);
        this.cartPage = new CartPage(driver);
        this.checkoutStepOnePage = new CheckoutStepOnePage(driver);
        this.checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        this.checkoutCompletePage = new CheckoutCompletePage(driver);
    }
    @Before
    //This captures the scenario to log to the report
    public void captureScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    @When("the user adds the following items to the cart:")
    public void addItemsAndRecordCatalogPrices(List<String> itemNames) {
        StringBuilder auditLog = new StringBuilder("Captured Catalog Prices:\n");
        for (String itemName : itemNames) {
            double price = inventoryPage.getItemPriceByName(itemName);
            catalogPrices.put(itemName, price);
            inventoryPage.addItemToCart(itemName);
            auditLog.append(String.format(" - %s: $%.2f%n", itemName, price));
        }
        scenario.log(auditLog.toString());
    }

    @And("the user navigates to the cart")
    public void navigateToCart() {inventoryPage.goToCart();}

    @Then("the cart should match the catalog items and prices")
    public void verifyCartMatchesCatalog() {
        for (Map.Entry<String, Double> entry : catalogPrices.entrySet()) {
            String itemName = entry.getKey();
            double expectedCatalogPrice = entry.getValue();

            Assert.assertTrue(cartPage.isItemDisplayed(itemName), "Missing item in cart: " + itemName);
            Assert.assertEquals(cartPage.getItemPriceByName(itemName), expectedCatalogPrice, 0.01,
                    "Cart price differed from Inventory catalog price for: " + itemName);
        }
    }

    @And("the user proceeds to checkout")
    public void proceedToCheckout() {cartPage.clickCheckoutButton();}

    @And("the user enters checkout information with first name {string}, last name {string}, and postal code {string} value")
    public void theUserEntersCheckoutInformation(String firstName, String lastName, String postalCode) {
        checkoutStepOnePage.enterFirstName(firstName);
        checkoutStepOnePage.enterLastName(lastName);
        checkoutStepOnePage.enterZipCode(postalCode);
        checkoutStepOnePage.clickContinue();
    }

    @Then("the overview page should match the catalog prices, tax, and grand total")
    public void verifyOverviewMatchesCatalog() {
        double expectedSubtotal = 0.0;
        for (Map.Entry<String, Double> entry : catalogPrices.entrySet()) {
            String itemName = entry.getKey();
            double expectedCatalogPrice = entry.getValue();

            Assert.assertTrue(checkoutStepTwoPage.isItemDisplayed(itemName),
                    "Missing item on Overview page: " + itemName);
            Assert.assertEquals(checkoutStepTwoPage.getItemPriceByName(itemName), expectedCatalogPrice, 0.01,
                    "Overview price differed from Inventory catalog price for: " + itemName);
            expectedSubtotal += expectedCatalogPrice;
        }

        double displayedSubtotal = checkoutStepTwoPage.getDisplayedItemTotal();
        double displayedTax = checkoutStepTwoPage.getDisplayedTax();
        double displayedTotal = checkoutStepTwoPage.getDisplayedTotal();
        double expectedTax = Math.round(expectedSubtotal * 0.08 * 100.0) / 100.0;

        scenario.log(String.format(
                "Checkout Price Breakdown:%n - Expected Subtotal: $%.2f | Displayed: $%.2f%n - Expected Tax (8%%): $%.2f | Displayed: $%.2f%n - Displayed Grand Total: $%.2f",
                expectedSubtotal, displayedSubtotal, expectedTax, displayedTax, displayedTotal
        ));

        Assert.assertEquals(displayedSubtotal, expectedSubtotal, 0.01, "Subtotal mismatch");
        Assert.assertEquals(displayedTax, expectedTax, 0.01, "Tax calculation mismatch");
        Assert.assertEquals(displayedTotal, displayedSubtotal + displayedTax, 0.01, "Grand total mismatch");
    }
    @When("the user finishes the checkout")
    public void finishCheckout() {
        checkoutStepTwoPage.finishCheckout();
    }

    @Then("the order confirmation message {string} should be displayed")
    public void checkoutConfirmationMessage(String checkoutMessageExpected) {
        String actualMsg = checkoutCompletePage.getOrderCompleteMessage();
        Assert.assertEquals(actualMsg, checkoutMessageExpected, "Order complete message mismatch. Expected: " + checkoutMessageExpected + "Actual: " + actualMsg);
    }

    @When("the user clicks Back Home button")
    public void clickBackHomeButton() {checkoutCompletePage.clickHomeButton();}

    @Then("the user is returned to {string} Page")
    public void validateProductPage(String expectedPageTitle) {
        String pageTitle = basePage.getPageTitleText();
        Assert.assertEquals(pageTitle, expectedPageTitle, "Page title mismatch. Expected: " + expectedPageTitle + "Actual: " + pageTitle);
    }

}