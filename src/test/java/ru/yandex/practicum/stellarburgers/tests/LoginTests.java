package ru.yandex.practicum.stellarburgers.tests;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.pages.ForgotPasswordPage;
import ru.yandex.practicum.stellarburgers.pages.LoginPage;
import ru.yandex.practicum.stellarburgers.pages.MainPage;
import ru.yandex.practicum.stellarburgers.pages.RegisterPage;
import ru.yandex.practicum.stellarburgers.utils.UserApiClient;
import ru.yandex.practicum.stellarburgers.utils.WebDriverFactory;

import static org.junit.Assert.assertTrue;

public class LoginTests {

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

        email = "test" + System.currentTimeMillis() + "@yandex.ru";
        password = "password123";
        name = "TestUser";

        userApi = new UserApiClient();
        Response response = userApi.createUser(email, password, name);
        accessToken = response.jsonPath().getString("accessToken");
    }

    @Test
    public void loginFromMainPageButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        MainPage afterLogin = loginPage.login(email, password);

        assertTrue("Главная страница не открылась после входа",
                afterLogin.isMainPageLoaded());
    }

    @Test
    public void loginFromPersonalAccountButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickPersonalAccountButton();
        MainPage afterLogin = loginPage.login(email, password);

        assertTrue("Главная страница не открылась после входа",
                afterLogin.isMainPageLoaded());
    }

    @Test
    public void loginFromRegisterPageTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        LoginPage loginPageFromRegister = registerPage.clickLoginLink();
        MainPage afterLogin = loginPageFromRegister.login(email, password);

        assertTrue("Главная страница не открылась после входа",
                afterLogin.isMainPageLoaded());
    }

    @Test
    public void loginFromForgotPasswordPageTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        ForgotPasswordPage forgotPasswordPage = loginPage.clickForgotPasswordLink();
        LoginPage loginPageFromForgot = forgotPasswordPage.clickLoginLink();
        MainPage afterLogin = loginPageFromForgot.login(email, password);

        assertTrue("Главная страница не открылась после входа",
                afterLogin.isMainPageLoaded());
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userApi.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}