package com.finalsurge.tests.tests;

import com.finalsurge.tests.base.BaseTest;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;

public class StepByStepTest extends BaseTest {

    @Test
    public void testRegistrationSteps() {
        System.out.println("=== ПОШАГОВЫЙ ТЕСТ (ИСПРАВЛЕННЫЙ) ===");

        // ШАГ 0: Главная страница
        System.out.println("ШАГ 0: Главная страница");
        System.out.println("URL: " + webdriver().driver().url());
        System.out.println("Заголовок: " + title());

        // ШАГ 1: Кликаем Sign Up
        System.out.println("\nШАГ 1: Кликаем Sign Up");
        $(By.linkText("Sign Up")).click();
        sleep(3000);

        // ШАГ 2: Страница выбора типа аккаунта
        System.out.println("ШАГ 2: После клика Sign Up");
        System.out.println("URL: " + webdriver().driver().url());
        System.out.println("Заголовок: " + title());

        // Делаем скриншот
        screenshot("step2_account_selection");

        // ШАГ 3: Ищем элементы на этой странице (ИСПРАВЛЕННЫЙ ЛОКАТОР)
        System.out.println("\nШАГ 3: Ищем элементы на странице:");

        // Ищем текст Athlete, но НЕ в title
        // Пробуем разные варианты:

        // Вариант 1: Ищем div, span, label, button с текстом Athlete
        String[] athleteSelectors = {
                "//div[contains(text(), 'Athlete')]",
                "//span[contains(text(), 'Athlete')]",
                "//label[contains(text(), 'Athlete')]",
                "//button[contains(text(), 'Athlete')]",
                "//input[@type='radio' and @value='Athlete']",
                "//input[@type='radio']", // любой радио
                "//*[@data-value='Athlete']",
                "//*[contains(@class, 'athlete')]"
        };

        boolean athleteFound = false;
        for (String selector : athleteSelectors) {
            try {
                if ($(By.xpath(selector)).exists()) {
                    System.out.println("✓ Нашли Athlete с селектором: " + selector);
                    $(By.xpath(selector)).click();
                    System.out.println("✓ Кликнули на Athlete");
                    athleteFound = true;
                    break;
                }
            } catch (Exception e) {
                // Продолжаем поиск
            }
        }

        if (!athleteFound) {
            System.out.println("✗ Не нашли кликабельный Athlete");
            System.out.println("Пробуем кликнуть в любом месте где есть текст Athlete...");
            // Альтернатива: кликнуть по координатам
            try {
                // Ищем любой элемент с текстом Athlete
                $(By.xpath("//*[contains(text(), 'Athlete') and not(local-name()='title')]")).click();
                System.out.println("✓ Кликнули на элемент с текстом Athlete");
            } catch (Exception e) {
                System.out.println("✗ Не удалось: " + e.getMessage());
            }
        }

        sleep(1000);

        // ШАГ 4: Ищем кнопку Continue (упрощаем)
        System.out.println("\nШАГ 4: Ищем кнопку Continue");

        // Простой способ: ищем любую кнопку на странице
        if ($(By.xpath("//button")).exists()) {
            System.out.println("✓ Нашли кнопку(и) на странице");
            // Кликаем первую кнопку
            $(By.xpath("//button")).click();
            System.out.println("✓ Кликнули на кнопку");
        } else {
            System.out.println("✗ Не нашли кнопок на странице");
        }

        sleep(3000);

        // ШАГ 5: Должны быть на форме регистрации
        System.out.println("\nШАГ 5: После Continue");
        System.out.println("URL: " + webdriver().driver().url());
        System.out.println("Заголовок: " + title());

        // Делаем скриншот
        screenshot("step5_registration_form");

        // ШАГ 6: Ищем поля формы (упрощенно)
        System.out.println("\nШАГ 6: Ищем поля формы:");

        // Просто ищем любые input поля
        int inputCount = $$(By.xpath("//input")).size();
        System.out.println("✓ Нашли " + inputCount + " input полей на странице");

        // ШАГ 7: Ищем кнопку отправки
        System.out.println("\nШАГ 7: Ищем кнопку отправки:");

        // Ищем любую кнопку
        if ($(By.xpath("//button")).exists()) {
            System.out.println("✓ Нашли кнопку");
            $(By.xpath("//button")).click();
            System.out.println("✓ Кликнули на кнопку");
        } else if ($(By.xpath("//input[@type='submit']")).exists()) {
            System.out.println("✓ Нашли input type='submit'");
            $(By.xpath("//input[@type='submit']")).click();
            System.out.println("✓ Кликнули на submit");
        }

        sleep(2000);

        // ШАГ 8: Ищем ошибки
        System.out.println("\nШАГ 8: Ищем ошибки после отправки:");

        // Смотрим что на странице
        System.out.println("Текущий URL: " + webdriver().driver().url());
        System.out.println("Заголовок: " + title());

        // Ищем красный текст или сообщения
        if ($(By.xpath("//*[contains(@style, 'red') or contains(@class, 'error') or contains(@class, 'Error')]")).exists()) {
            System.out.println("✓ Нашли элементы с ошибками (красные/error)");
        }

        // Ищем текст ошибок
        String[] errorMessages = {"required", "Required", "обязательно", "заполните", "пусто"};
        for (String error : errorMessages) {
            if ($(By.xpath("//*[contains(text(), '" + error + "')]")).exists()) {
                System.out.println("✓ Нашли текст ошибки: '" + error + "'");
            }
        }

        System.out.println("\n=== ТЕСТ ЗАВЕРШЕН ===");
    }
}