package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement usernameInput = $("#user-name");
    private final SelenideElement passwordInput = $("#password");
    private final SelenideElement loginButtonInput = $("#login-button");

    @Step("Логин пользователем {username}")
    public void login(
            String user,
            String password
    ){
                usernameInput.setValue(user);
                passwordInput.setValue(password);
                loginButtonInput.click();
    }
}
