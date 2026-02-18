package com.venhancer.pages;

import com.venhancer.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class SearchResultsPage extends BasePage {

    @FindBy(css = "div[role='region'][aria-label='Ürünler'] li[type='comfort']")
    private List<WebElement> productList;

    @FindBy(css = "input[value='apple']")
    private WebElement brandFilterCheckbox;


    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean areResultsDisplayed() {
        waitForVisibilityOfAll(productList);
        return !productList.isEmpty();
    }

    public void applyBrandFilter() {
        String currentUrl = driver.getCurrentUrl();
        click(brandFilterCheckbox);
        refreshPage();
        wait.until(d -> !Objects.equals(d.getCurrentUrl(), currentUrl));
        refreshPageFactory();
        waitForVisibilityOfAll(productList);
    }

    public boolean isFilterApplied() {
        return Objects.requireNonNull(driver.getCurrentUrl()).contains("apple");
    }

    public ProductDetailPage selectProduct(String brand) {
        waitForVisibilityOfAll(productList);
        List<WebElement> filteredProducts = productList.stream()
                .filter(p -> p.getText().toLowerCase().contains(brand.toLowerCase()))
                .collect(Collectors.toList());
        Collections.shuffle(filteredProducts);

        String originalWindow = driver.getWindowHandle();

        for (WebElement product : filteredProducts) {
            WebElement link = product.findElement(By.tagName("a"));
            link.click();
            switchToNewWindow();

            ProductDetailPage detailPage = new ProductDetailPage(driver);
            if (detailPage.isAddToCartEnabled()) {
                return detailPage;
            }

            driver.close();
            driver.switchTo().window(originalWindow);
        }
        throw new RuntimeException("No in-stock product found for brand: " + brand);
    }
}
