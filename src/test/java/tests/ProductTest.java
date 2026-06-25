package tests;

import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

import static com.codeborne.selenide.Selenide.open;

    public class ProductTest {

        @Test
        void openProductTest() {

            LoginPage loginPage =
                    new LoginPage();

            ProductsPage productsPage =
                    new ProductsPage();

            ProductDetailsPage detailsPage =
                    new ProductDetailsPage();

            open("https://www.saucedemo.com/");

            loginPage.login(
                    "standard_user",
                    "secret_sauce"
            );

            productsPage.openProduct(
                    "Sauce Labs Backpack"
            );

            detailsPage.verifyProductOpened();
        }
    }