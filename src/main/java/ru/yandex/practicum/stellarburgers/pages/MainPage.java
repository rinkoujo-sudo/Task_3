package ru.yandex.practicum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== Локаторы =====

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.xpath("//div[contains(@class, 'AppHeader_header__logo')]/a");

    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");

    private final By mainTitle = By.xpath("//h1[text()='Соберите бургер']");
    private final By activeTab = By.xpath("//div[contains(@class, 'tab_tab_type_current')]//span");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Методы действий =====

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return new LoginPage(driver);
    }

    @Step("Клик по кнопке 'Личный Кабинет'")
    public LoginPage clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        return new LoginPage(driver);
    }

    @Step("Клик по кнопке 'Конструктор'")
    public MainPage clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
        return this;
    }

    @Step("Клик по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
        return this;
    }

    @Step("Клик по табу 'Булки'")
    public MainPage clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Булки"));
        return this;
    }

    @Step("Клик по табу 'Соусы'")
    public MainPage clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Соусы"));
        return this;
    }

    @Step("Клик по табу 'Начинки'")
    public MainPage clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Начинки"));
        return this;
    }

    // ===== Методы проверок =====

    @Step("Проверка, что открыта главная страница")
    public boolean isMainPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainTitle)).isDisplayed();
    }

    @Step("Получение названия активного таба")
    public String getActiveTabName() {
        WebElement active = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab));
        return active.getText();
    }
}