package ru.yandex.practicum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== Локаторы =====

    // Кнопка "Выход" (не "Выйти"!)
    private final By logoutButton = By.xpath("//button[text()='Выход']");

    // Заголовок "Профиль" — ищем по любому тегу, не только h2
    private final By profileTitle = By.xpath("//*[text()='Профиль']");

    // Ссылка "Конструктор" в шапке
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");

    // Логотип Stellar Burgers
    private final By logo = By.xpath("//div[contains(@class, 'AppHeader_header__logo')]/a");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Методы действий =====

    @Step("Клик по кнопке 'Выход'")
    public LoginPage clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return new LoginPage(driver);
    }

    @Step("Клик по кнопке 'Конструктор'")
    public MainPage clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
        return new MainPage(driver);
    }

    @Step("Клик по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
        return new MainPage(driver);
    }

    // ===== Методы проверок =====

    @Step("Проверка, что открыт личный кабинет")
    public boolean isProfilePageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(profileTitle)).isDisplayed();
    }
}