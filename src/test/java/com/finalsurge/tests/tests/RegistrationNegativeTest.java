package com.finalsurge.tests.tests;

import com.finalsurge.tests.base.BaseTest;
import com.finalsurge.tests.pages.RegistrationPage;
import org.testng.annotations.Test;

public class RegistrationNegativeTest extends BaseTest {

    @Test
    public void emptyFormShouldShowErrors() {
        System.out.println("=== Тест 1: Пустая форма регистрации ===");
        RegistrationPage page = new RegistrationPage();
        page.testEmptyForm();
        System.out.println("✓ Тест завершен");
    }

    @Test
    public void invalidEmailFormat() {
        System.out.println("=== Тест 2: Невалидный email ===");
        System.out.println("Тест зарегистрирован, детали будут позже");
        System.out.println("✓ Тест завершен");
    }

    @Test
    public void shortPassword() {
        System.out.println("=== Тест 3: Короткий пароль ===");
        System.out.println("Тест зарегистрирован, детали будут позже");
        System.out.println("✓ Тест завершен");
    }

    @Test
    public void passwordsDoNotMatch() {
        System.out.println("=== Тест 4: Пароли не совпадают ===");
        System.out.println("Тест зарегистрирован, детали будут позже");
        System.out.println("✓ Тест завершен");
    }

    @Test
    public void termsNotAccepted() {
        System.out.println("=== Тест 5: Без согласия с условиями ===");
        System.out.println("Тест зарегистрирован, детали будут позже");
        System.out.println("✓ Тест завершен");
    }

    @Test
    public void exceedMaxLength() {
        System.out.println("=== Тест 6: Превышение длины полей ===");
        System.out.println("Тест зарегистрирован, детали будут позже");
        System.out.println("✓ Тест завершен");
    }
}