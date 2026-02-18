package com.venhancer.pages;

import com.venhancer.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = "div[class*='product_name']")
    private WebElement cartItemName;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getCartItemName() {
        return getText(cartItemName);
    }

    public boolean isProductInCart(String expectedProductName) {
        String cartItem = getCartItemName();
        return cartItem.toLowerCase().contains(expectedProductName.toLowerCase());
    }
}
