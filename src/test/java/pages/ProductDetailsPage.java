package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class ProductDetailsPage {
    public void verifyProductOpened() {

        $(".inventory_details_name")
                .shouldBe(visible);
    }
    private final SelenideElement addToCartButtom =
            $("[data-test = 'add-to-cart']");

    private final SelenideElement cartButtom =
            $("[data-test = 'shopping-cart-link']");

    private final SelenideElement removeButtom =
            $("[data-test = 'remove']");

    private final SelenideElement cartBadge =
            $("[data-test = 'shopping-cart-badge']");


    @Step("Добавление товара в корзину")
    public void addToCart(){
        addToCartButtom.click();
    }

    public void openCart(){
        cartButtom.click();
    }

    public void removeFromCart(){
        removeButtom.click();
    }

    public void verifyCartCount(int count){
        cartBadge.shouldHave(text(String.valueOf(count)));
    }

    public void verifyCartIsEmpty(){
        cartBadge.shouldNot(exist);
    }
}
