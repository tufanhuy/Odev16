package org.example.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    @BeforeAll
    static void setUp() {
        Configuration.browser = "firefox";
        Configuration.timeout = 10000; // 10 saniye
    }
}
