package tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.*;

import static com.codeborne.selenide.Selenide.open;

public class CheckoutTest {
    @Test
    @Description("Полный цикл оформления заказа")
    public void checkoutTest(){


        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage = new ProductsPage();
        ProductDetailsPage detailsPage = new ProductDetailsPage();
        CartPage cartPage = new CartPage();
        CheckoutPage checkoutPage = new CheckoutPage();
        CompletePage completePage = new CompletePage();
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage();

        open("https://www.saucedemo.com");

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        productsPage.openProduct(
                "Sauce Labs Backpack"
        );

        detailsPage.addToCart();

        detailsPage.openCart();

        cartPage.clickCheckout();

        checkoutPage.fillCheckoutData(
                "Nikolay",
                "Krasnov",
                "123456"
        );

        checkoutPage.clickContinue();

        overviewPage.clickFinish();

        completePage.verifyOrderCompleted();
    }
}
