package com.venhancer.pages;

import com.venhancer.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {

    @FindBy(css = "[data-test-id='addToCart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[normalize-space()='Sepete git']")
    private WebElement goToCartButton;

    @FindBy(css = "[data-test-id='title']")
    private WebElement productName;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDetailPageDisplayed() {
        try {
            refreshPageFactory();
            waitForVisibility(addToCartButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddToCartEnabled() {
        try {
            waitForVisibility(addToCartButton);
            return addToCartButton.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductName() {
        return getText(productName);
    }

    public void addToCart() {
        waitAndClick(addToCartButton);
    }

    public CartPage goToCart() {
        waitAndClick(goToCartButton);
        return new CartPage(driver);
    }
}
