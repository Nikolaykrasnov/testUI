package tests;

import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

import static com.codeborne.selenide.Selenide.open;

public class RemoveProductTest {

    @Test
    void removeProductFromCartTest() {

        open("https://www.saucedemo.com/");

        LoginPage loginPage =
                new LoginPage();

        ProductsPage productsPage =
                new ProductsPage();

        ProductDetailsPage detailsPage =
                new ProductDetailsPage();

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        productsPage.openProduct(
                "Sauce Labs Backpack"
        );

        detailsPage.addToCart();

        detailsPage.verifyCartCount(1);

        detailsPage.removeFromCart();

        detailsPage.verifyCartIsEmpty();
    }
}
