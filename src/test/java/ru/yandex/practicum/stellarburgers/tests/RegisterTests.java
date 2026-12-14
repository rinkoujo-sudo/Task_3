package ru.yandex.practicum.stellarburgers.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.pages.LoginPage;
import ru.yandex.practicum.stellarburgers.pages.MainPage;
import ru.yandex.practicum.stellarburgers.pages.RegisterPage;
import ru.yandex.practicum.stellarburgers.utils.UserApiClient;
import ru.yandex.practicum.stellarburgers.utils.WebDriverFactory;

import static org.junit.Assert.assertTrue;

public class RegisterTests {

    private WebDriver driver;
    private UserApiClient userApi;
    private String email;
    private String password;
    private String name;
    private String accessToken;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "yandex");
        driver = WebDriverFactory.getDriver(browser);
        driver.get("https://qa-stellarburgers.education-services.ru/");

        email = "reg" + System.currentTimeMillis() + "@yandex.ru";
        password = "password123";
        name = "TestUser";

        userApi = new UserApiClient();
    }

    @Test
    public void successfulRegistrationTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();

        registerPage.register(name, email, password);

        // После регистрации открывается страница входа
        LoginPage afterRegister = new LoginPage(driver);
        assertTrue("Страница входа не открылась после регистрации",
                afterRegister.isLoginPageLoaded());
    }

    @Test
    public void registrationWithShortPasswordTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();

        registerPage.enterName(name);
        registerPage.enterEmail(email);
        registerPage.enterPassword("12345"); // 5 символов — меньше минимума (6)
        registerPage.clickRegisterButton();

        assertTrue("Ошибка 'Некорректный пароль' не появилась",
                registerPage.isIncorrectPasswordErrorDisplayed());
    }

    @After
    public void tearDown() {
        // Удаляем пользователя, если он был создан при успешной регистрации
        if (accessToken != null) {
            userApi.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}