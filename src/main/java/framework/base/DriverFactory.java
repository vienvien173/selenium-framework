package framework.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    public static WebDriver createDriver(String browser) {
        if (browser == null || browser.isBlank()) {
            browser = "chrome";
        }

        boolean isCI = System.getenv("CI") != null;

        return switch (browser.toLowerCase()) {
            case "firefox" -> createFirefoxDriver(isCI);
            default -> createChromeDriver(isCI);
        };
    }

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
            System.out.println("[DriverFactory] Running Chrome in HEADLESS mode (CI).");
        } else {
            options.addArguments("--start-maximized");
            System.out.println("[DriverFactory] Running Chrome in NORMAL mode (Local).");
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("-headless");
            System.out.println("[DriverFactory] Running Firefox in HEADLESS mode (CI).");
        } else {
            System.out.println("[DriverFactory] Running Firefox in NORMAL mode (Local).");
        }

        return new FirefoxDriver(options);
    }
}