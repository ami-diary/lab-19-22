package com.finalsurge.tests.tests;

import com.finalsurge.tests.base.BaseTest;
import com.finalsurge.tests.pages.RegistrationPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;

public class QuickTest extends BaseTest {

    @Test
    public void quickDebug() {
        System.out.println("=== БЫСТРЫЙ ТЕСТ ДЛЯ ОТЛАДКИ ===");

        // 1. Просто открываем сайт
        System.out.println("1. Сайт открыт: " + title());
        System.out.println("   URL: " + webdriver().driver().url());

        // 2. Ищем ссылку Sign Up
        System.out.println("2. Ищем Sign Up...");
        if ($(By.linkText("Sign Up")).exists()) {
            System.out.println("   ✓ Sign Up найден!");
        } else {
            System.out.println("   ✗ Sign Up НЕ найден!");
            System.out.println("   Ищем альтернативы...");

            // Ищем по частичному тексту
            if ($(By.partialLinkText("Sign")).exists()) {
                System.out.println("   ✓ Нашли 'Sign' (частичное совпадение)");
            }
            if ($(By.partialLinkText("Up")).exists()) {
                System.out.println("   ✓ Нашли 'Up' (частичное совпадение)");
            }
            if ($(By.linkText("Create Account")).exists()) {
                System.out.println("   ✓ Нашли 'Create Account'");
            }
            if ($(By.linkText("Register")).exists()) {
                System.out.println("   ✓ Нашли 'Register'");
            }
        }

        // 3. Создаем RegistrationPage и тестируем
        System.out.println("3. Запускаем тест формы...");
        try {
            new RegistrationPage().testEmptyForm();
        } catch (Exception e) {
            System.out.println("Ошибка в тесте формы: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("=== ТЕСТ ЗАВЕРШЕН ===");
    }
}