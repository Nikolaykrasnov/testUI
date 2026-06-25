package pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class CartPage {
    public void verifyProductInCart(String productName){
        $("[data-test = 'inventory-item-name']")
                .shouldHave(text(productName));
    }

    @Step("Переход к оформлению заказа")
    public void clickCheckout(){
        $("[data-test = 'checkout']").click();
    }
}
