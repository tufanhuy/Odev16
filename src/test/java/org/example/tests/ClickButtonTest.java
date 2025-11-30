package org.example.tests;

import org.example.pages.ButtonsPage;
import org.example.pages.ElementsPage;
import org.junit.jupiter.api.Test;

public class ClickButtonTest extends BaseTest {

    @Test
    void clickMeButtonShouldShowCorrectMessage() {
        ElementsPage elementsPage = new ElementsPage().openPage();
        ButtonsPage buttonsPage = elementsPage.goToButtonsPage();

        buttonsPage
                .clickClickMeButton()
                .assertDynamicClickMessage("You have done a dynamic click");
    }
}
