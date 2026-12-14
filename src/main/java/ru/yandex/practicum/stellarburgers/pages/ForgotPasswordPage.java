package ru.yandex.practicum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== Локаторы =====

    // Поле "Email" для восстановления пароля
    private final By emailInput = By.xpath("//input[@name='name']");

    // Кнопка "Восстановить"
    private final By restoreButton = By.xpath("//button[text()='Восстановить']");

    // Ссылка "Войти"
    private final By loginLink = By.xpath("//a[text()='Войти']");

    // Заголовок "Восстановление пароля"
    private final By forgotPasswordTitle = By.xpath("//h2[text()='Восстановление пароля']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Методы действий =====

    @Step("Ввод email: {email}")
    public ForgotPasswordPage enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        return this;
    }

    @Step("Клик по кнопке 'Восстановить'")
    public ForgotPasswordPage clickRestoreButton() {
        wait.until(ExpectedConditions.elementToBeClickable(restoreButton)).click();
        return this;
    }

    @Step("Клик по ссылке 'Войти'")
    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new LoginPage(driver);
    }

    // ===== Методы проверок =====

    @Step("Проверка, что открыта страница восстановления пароля")
    public boolean isForgotPasswordPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(forgotPasswordTitle)).isDisplayed();
    }
}