package pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CheckoutOverviewPage {

    @Step("Завершение заказа")
    public void clickFinish(){
        $("[data-test = 'finish']")
                .click();
    }
}
