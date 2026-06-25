package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.LoginPage;
import pages.ProductsPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTest {

    @ParameterizedTest
    @CsvSource({
            "standard_user,secret_sauce",
            "problem_user,secret_sauce",
            "visual_user,secret_sauce"
    })
    public void loginTest(String username, String password){
        open("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage = new ProductsPage();

        loginPage.login(
                username,
                password
        );
        productsPage.verifyProductsPage();
    }
}
