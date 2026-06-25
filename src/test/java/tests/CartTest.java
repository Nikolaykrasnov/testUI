package tests;

import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

import static com.codeborne.selenide.Selenide.open;

public class CartTest {

    @Test
    void addProductToCartTest(){
        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage = new ProductsPage();
        ProductDetailsPage detailsPage = new ProductDetailsPage();
        CartPage cartPage = new CartPage();

        open("https://www.saucedemo.com");

        loginPage.login(
                "standard_user",
                "secret_sauce")
        ;

        productsPage.openProduct(
                "Sauce Labs Backpack"
        );
        detailsPage.addToCart();
        detailsPage.openCart();

        cartPage.verifyProductInCart(
                "Sauce Labs Backpack"
        );
    }
}
