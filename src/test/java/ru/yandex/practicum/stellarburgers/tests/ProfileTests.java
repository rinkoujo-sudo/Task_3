package ru.yandex.practicum.stellarburgers.tests;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.pages.LoginPage;
import ru.yandex.practicum.stellarburgers.pages.MainPage;
import ru.yandex.practicum.stellarburgers.pages.ProfilePage;
import ru.yandex.practicum.stellarburgers.utils.UserApiClient;
import ru.yandex.practicum.stellarburgers.utils.WebDriverFactory;

import static org.junit.Assert.assertTrue;

public class ProfileTests {

    private WebDriver driver;
    private UserApiClient userApi;
    private String email;
    private String password;
    private String name;
    private String accessToken;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "yandex");;
        driver = WebDriverFactory.getDriver(browser);
        driver.get("https://qa-stellarburgers.education-services.ru/");

        email = "profile" + System.currentTimeMillis() + "@yandex.ru";
        password = "password123";
        name = "TestUser";

        userApi = new UserApiClient();
        Response response = userApi.createUser(email, password, name);
        accessToken = response.jsonPath().getString("accessToken");
    }

    private void login() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        loginPage.login(email, password);
    }

    @Test
    public void goToProfileTest() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();

        ProfilePage profilePage = new ProfilePage(driver);
        assertTrue("Личный кабинет не открылся",
                profilePage.isProfilePageLoaded());
    }

    @Test
    public void goFromProfileToConstructorTest() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickConstructorButton();

        MainPage afterConstructor = new MainPage(driver);
        assertTrue("Главная страница не открылась после клика на 'Конструктор'",
                afterConstructor.isMainPageLoaded());
    }

    @Test
    public void goFromProfileToLogoTest() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogo();

        MainPage afterLogo = new MainPage(driver);
        assertTrue("Главная страница не открылась после клика на логотип",
                afterLogo.isMainPageLoaded());
    }

    @Test
    public void logoutTest() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogoutButton();

        LoginPage afterLogout = new LoginPage(driver);
        assertTrue("Страница входа не открылась после выхода",
                afterLogout.isLoginPageLoaded());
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