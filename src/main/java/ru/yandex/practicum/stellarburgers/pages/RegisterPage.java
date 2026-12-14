package ru.yandex.practicum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== Локаторы =====

    // Поле "Имя" — первый input в fieldset[1]
    private final By nameInput = By.xpath("//fieldset[1]//input");

    // Поле "Email" — input в fieldset[2]
    private final By emailInput = By.xpath("//fieldset[2]//input");

    // Поле "Пароль" — input в fieldset[3]
    private final By passwordInput = By.xpath("//fieldset[3]//input");

    // Кнопка "Зарегистрироваться"
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");

    // Ссылка "Войти"
    private final By loginLink = By.xpath("//a[text()='Войти']");

    // Заголовок "Регистрация"
    private final By registerTitle = By.xpath("//h2[text()='Регистрация']");

    // Ошибка "Некорректный пароль"
    private final By incorrectPasswordError = By.xpath("//p[text()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Методы действий =====

    @Step("Ввод имени: {name}")
    public RegisterPage enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        return this;
    }

    @Step("Ввод email: {email}")
    public RegisterPage enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        return this;
    }

    @Step("Ввод пароля")
    public RegisterPage enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
        return this;
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public MainPage clickRegisterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
        return new MainPage(driver);
    }

    @Step("Клик по ссылке 'Войти'")
    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new LoginPage(driver);
    }

    // ===== Комплексный метод =====

    @Step("Регистрация пользователя: имя={name}, email={email}")
    public MainPage register(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
        return clickRegisterButton();
    }

    // ===== Методы проверок =====

    @Step("Проверка, что открыта страница регистрации")
    public boolean isRegisterPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(registerTitle)).isDisplayed();
    }

    @Step("Проверка, что появилась ошибка 'Некорректный пароль'")
    public boolean isIncorrectPasswordErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incorrectPasswordError)).isDisplayed();
    }
}