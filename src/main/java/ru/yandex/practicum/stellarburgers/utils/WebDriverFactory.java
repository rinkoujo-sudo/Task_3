package ru.yandex.practicum.stellarburgers.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverFactory {

    public static WebDriver getDriver(String browserName) {
        WebDriver driver;

        switch (browserName.toLowerCase()) {
            case "chrome":
                System.setProperty("webdriver.chrome.driver",
                        "C:\\Users\\koujo\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
                driver = new ChromeDriver();
                break;

            case "yandex":
                System.setProperty("webdriver.chrome.driver",
                        "C:\\Users\\koujo\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
                ChromeOptions options = new ChromeOptions();
                options.setBinary("C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe");
                driver = new ChromeDriver(options);
                break;

            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }

        driver.manage().window().maximize();
        return driver;
    }
}