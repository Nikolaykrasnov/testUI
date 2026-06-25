package pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CheckoutPage {

    @Step("Заполнение данных покупателя")
    public void fillCheckoutData(
            String firstName,
            String lastName,
            String postalCode) {

        $("[data-test='firstName']")
                .setValue(firstName);

        $("[data-test='lastName']")
                .setValue(lastName);

        $("[data-test='postalCode']")
                .setValue(postalCode);
    }

    @Step("Переход к оформлению заказа")
    public void clickContinue() {

        $("[data-test='continue']")
                .click();
    }
}
