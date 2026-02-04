package com.finalsurge.tests.tests;

import com.finalsurge.tests.base.BaseTest;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class SimpleTest extends BaseTest {

    @Test
    public void testWebsiteOpens() {
        // Простейший тест - проверяем что сайт открывается
        System.out.println("Сайт открыт: " + title());
        System.out.println("URL: " + webdriver().driver().url());

        // Проверяем наличие любого заголовка
        $("h1, h2, h3").shouldBe(visible);
        System.out.println("Заголовок найден");
    }

    @Test
    public void testSignUpLinkExists() {
        // Проверяем что ссылка Sign Up существует
        $(By.linkText("Sign Up")).shouldBe(visible);
        System.out.println("Ссылка Sign Up найдена");

        // Можно проверить альтернативный текст
        $(By.partialLinkText("Sign")).shouldBe(visible);
    }
}