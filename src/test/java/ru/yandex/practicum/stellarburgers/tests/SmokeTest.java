package ru.yandex.practicum.stellarburgers.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.utils.WebDriverFactory;

public class SmokeTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "yandex");
        driver = WebDriverFactory.getDriver(browser);
    }

    @Test
    public void openStellarBurgers() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
        System.out.println("Заголовок страницы: " + driver.getTitle());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}