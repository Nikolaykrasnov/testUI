package pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ProductsPage {

    public void verifyProductsPage(){
        $(".inventory_list")
                .shouldBe(visible);
    }

    @Step("Открытие товара {productName}")
    public void openProduct(String productName){
        $$("[data-test='inventory-item-name']")
                .findBy(text(productName))
                .click();
    }
}
