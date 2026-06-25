package pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class CompletePage {

    @Step("Проверка успешного оформления заказа")
    public void verifyOrderCompleted(){
        $("[data-test='complete-header']")
                .shouldHave(
                        text("Thank you for your order!")
                );
    }
}
