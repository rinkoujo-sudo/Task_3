package ru.yandex.practicum.stellarburgers.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.pages.MainPage;
import ru.yandex.practicum.stellarburgers.utils.WebDriverFactory;

import static org.junit.Assert.assertEquals;

public class ConstructorTests {

    private WebDriver driver;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "yandex");
        driver = WebDriverFactory.getDriver(browser);
        driver.get("https://qa-stellarburgers.education-services.ru/");
    }

    @Test
    public void goToBunsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertEquals("Булки", mainPage.getActiveTabName());
    }

    @Test
    public void goToSaucesTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();

        assertEquals("Соусы", mainPage.getActiveTabName());
    }

    @Test
    public void goToFillingsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();

        assertEquals("Начинки", mainPage.getActiveTabName());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}