package org.example.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class ElementsPage extends BasePage {

    // Sol menüdeki "Buttons" item'i (id: item-4)
    private final SelenideElement buttonsMenuItem = $("#item-4");

    public ElementsPage openPage() {
        open("https://demoqa.com/elements");
        return this;
    }

    public ButtonsPage goToButtonsPage() {
        buttonsMenuItem.scrollTo().click();
        return new ButtonsPage();
    }
}
