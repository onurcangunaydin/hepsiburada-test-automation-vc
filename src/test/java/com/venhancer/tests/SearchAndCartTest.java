package com.venhancer.tests;

import com.venhancer.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchAndCartTest extends BaseTest {

    @Test(description = "E2E: Search for laptop, apply brand filter, add to cart and verify")
    public void testSearchFilterAndAddToCart() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookies();

        SearchResultsPage searchResultsPage = homePage.searchProduct("laptop");

        Assert.assertTrue(searchResultsPage.areResultsDisplayed(),
                "Laptop Search results should be displayed");

        searchResultsPage.applyBrandFilter();

        Assert.assertTrue(searchResultsPage.isFilterApplied(),
                "Brand filter should be applied and reflected in URL");

        ProductDetailPage productDetailPage = searchResultsPage.selectProduct("apple");

        Assert.assertTrue(productDetailPage.isProductDetailPageDisplayed(),
                "Product detail page should be displayed");

        String selectedProductName = productDetailPage.getProductName();

        productDetailPage.addToCart();

        CartPage cartPage = productDetailPage.goToCart();

        Assert.assertTrue(cartPage.isProductInCart(selectedProductName),
                "Cart should contain the selected product: " + selectedProductName);

    }
}
