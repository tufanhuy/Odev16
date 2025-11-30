package org.example.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ButtonsPage extends BasePage {

    // "Click Me" yazan buton
    private final SelenideElement clickMeButton = $x("//button[text()='Click Me']");

    // Mesaj: "You have done a dynamic click"
    private final SelenideElement dynamicClickMessage = $("#dynamicClickMessage");

    public ButtonsPage clickClickMeButton() {
        clickMeButton.shouldBe(visible).click();
        return this;
    }

    public ButtonsPage assertDynamicClickMessage(String expectedText) {
        dynamicClickMessage
                .shouldBe(visible)
                .shouldHave(text(expectedText));
        return this;
    }
}
