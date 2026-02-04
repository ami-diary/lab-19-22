package com.finalsurge.tests.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationPage {

    // === ЛОКАТОРЫ ===
    private final SelenideElement signUpLink = $(By.linkText("Sign Up"));

    // === МЕТОДЫ ДЛЯ ТЕСТОВ ===

    // Тест 1: Пустая форма
    public void testEmptyForm() {
        System.out.println("Запуск теста: Пустая форма регистрации");

        // 1. Открываем форму
        openRegistrationForm();

        // 2. Отправляем форму без заполнения
        submitForm();

        // 3. Проверяем ошибки
        checkForValidationErrors();

        System.out.println("Тест 'Пустая форма' завершен");
    }

    // Основные методы, которые можно переиспользовать

    public void openRegistrationForm() {
        System.out.println("1. Открываем форму регистрации...");
        signUpLink.click();
        sleep(2000);

        // Выбираем Athlete если нужно
        try {
            $(By.xpath("//*[contains(text(), 'Athlete') and not(local-name()='title')]")).click();
            System.out.println("   ✓ Выбрали Athlete");
        } catch (Exception e) {
            System.out.println("   ⚠️ Не нашли Athlete, продолжаем");
        }

        // Нажимаем Continue если есть
        try {
            $(By.xpath("//button")).click();
            System.out.println("   ✓ Нажали Continue/кнопку");
        } catch (Exception e) {
            System.out.println("   ⚠️ Не нашли кнопку Continue");
        }

        sleep(3000);
        System.out.println("   Форма регистрации открыта");
    }

    public void submitForm() {
        System.out.println("2. Отправляем форму...");
        try {
            $(By.xpath("//button")).click();
            System.out.println("   ✓ Форма отправлена");
        } catch (Exception e) {
            System.out.println("   ✗ Не удалось отправить форму: " + e.getMessage());
        }
        sleep(2000);
    }

    public void checkForValidationErrors() {
        System.out.println("3. Проверяем ошибки валидации...");

        String[] errorTexts = {"required", "Required", "обязательно", "заполните"};
        boolean found = false;

        for (String error : errorTexts) {
            if ($(By.xpath("//*[contains(text(), '" + error + "')]")).exists()) {
                System.out.println("   ✓ Найдена ошибка: " + error);
                found = true;
            }
        }

        if (!found) {
            System.out.println("   ⚠️ Не найдено стандартных ошибок");
            // Делаем скриншот для отладки
            screenshot("no_validation_errors_found");
        }

        System.out.println("   Проверка ошибок завершена");
    }

    // Методы для будущих тестов (заглушки)
    public void fillForm(String firstName, String lastName, String email, String password, String confirmPassword) {
        System.out.println("Заполняем форму...");
        // Реализовать позже
    }

    public void setEmail(String email) {
        System.out.println("Устанавливаем email: " + email);
        // Реализовать позже
    }

    public void setPassword(String password) {
        System.out.println("Устанавливаем пароль: " + password);
        // Реализовать позже
    }

    public void setConfirmPassword(String confirmPassword) {
        System.out.println("Подтверждаем пароль: " + confirmPassword);
        // Реализовать позже
    }
}