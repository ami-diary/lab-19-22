package com.finalsurge.tests.base;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.*;

public class BaseTest {

    @BeforeClass
    public void setUp() {
        // Упрощенные настройки для стабильности
        Configuration.browser = "chrome";
        Configuration.timeout = 10000; // 10 секунд

        // Отключаем все лишнее
        Configuration.headless = false;
        Configuration.browserSize = "1280x800"; // Меньше размер
        Configuration.pageLoadStrategy = "eager"; // Быстрее загрузка

        System.out.println("Настройки браузера применены");
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Открываем сайт...");
        // Простое открытие без try-catch
        open("https://www.finalsurge.com");
        sleep(3000); // Даем время на загрузку
        System.out.println("Сайт открыт");
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Закрываем браузер...");
        closeWebDriver();
        System.out.println("Браузер закрыт");
    }
}