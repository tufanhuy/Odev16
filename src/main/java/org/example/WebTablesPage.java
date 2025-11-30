package org.example.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class WebTablesPage extends BasePage {

    private final SelenideElement addButton = $("#addNewRecordButton");

    private final SelenideElement firstNameInput = $("#firstName");
    private final SelenideElement lastNameInput = $("#lastName");
    private final SelenideElement emailInput = $("#userEmail");
    private final SelenideElement ageInput = $("#age");
    private final SelenideElement salaryInput = $("#salary");
    private final SelenideElement departmentInput = $("#department");
    private final SelenideElement submitButton = $("#submit");

    private final ElementsCollection rows = $$(".rt-tr-group");

    public WebTablesPage openPage() {
        open("https://demoqa.com/webtables");
        return this;
    }

    public WebTablesPage clickAddButton() {
        addButton.click();
        return this;
    }

    public WebTablesPage fillNewRecordForm(String firstName,
                                           String lastName,
                                           String email,
                                           String age,
                                           String salary,
                                           String department) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        emailInput.setValue(email);
        ageInput.setValue(age);
        salaryInput.setValue(salary);
        departmentInput.setValue(department);
        return this;
    }

    public WebTablesPage submitRecord() {
        submitButton.click();
        return this;
    }

    private SelenideElement findRowByEmail(String email) {
        return rows.findBy(text(email));
    }

    public WebTablesPage openEditFormForEmail(String email) {
        SelenideElement row = findRowByEmail(email);
        row.$("span[title='Edit']").click();
        return this;
    }

    public WebTablesPage changeDepartment(String newDepartment) {
        departmentInput.clear();
        departmentInput.setValue(newDepartment);
        submitButton.click();
        return this;
    }

    public WebTablesPage assertDepartmentForEmail(String email, String expectedDepartment) {
        SelenideElement row = findRowByEmail(email);
        row.shouldHave(text(expectedDepartment));
        return this;
    }
}
