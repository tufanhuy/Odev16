package org.example.tests;

import org.example.pages.WebTablesPage;
import org.junit.jupiter.api.Test;

public class AddRecordTest extends BaseTest {

    @Test
    void addAndEditRecordSuccessfully() {
        String email = "tufan.test@example.com";

        WebTablesPage webTablesPage = new WebTablesPage().openPage();

        webTablesPage
                .clickAddButton()
                .fillNewRecordForm(
                        "Tufan",
                        "Huy",
                        email,
                        "30",
                        "50000",
                        "IT"
                )
                .submitRecord()
                .openEditFormForEmail(email)
                .changeDepartment("Support")
                .assertDepartmentForEmail(email, "Support");
    }
}
