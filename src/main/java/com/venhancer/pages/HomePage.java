package com.venhancer.pages;

import com.venhancer.base.BasePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    private static final String BASE_URL = "https://www.hepsiburada.com";

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement cookieAcceptButton;

    @FindBy(xpath = "//input[@placeholder='Ürün, kategori veya marka ara']")
    private WebElement searchBox;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void acceptCookies() {
        try {
            waitAndClick(cookieAcceptButton);
        } catch (Exception ignored) {
        }
    }

    public SearchResultsPage searchProduct(String productName) {
        waitAndSendKeys(searchBox, productName);
        searchBox.sendKeys(Keys.ENTER);
        return new SearchResultsPage(driver);
    }
}
