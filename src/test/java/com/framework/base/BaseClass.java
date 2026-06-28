package com.framework.base;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    // Use ThreadLocal to prevent driver conflicts if running parallel execution later
    public static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();

    @BeforeClass
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws MalformedURLException {

        // Use the exact base URL of your Docker Selenium Hub
        String hubURL = "http://localhost:4444/wd/hub";

        // CRITICAL CHECK: Must match "Linux" (capital L) from your xml
        if (os.equalsIgnoreCase("Linux")) {

            if (br.equalsIgnoreCase("chrome")) {
                ChromeOptions options = new ChromeOptions();
                // Add arguments required for stable execution inside Docker containers
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");

                driver.set(new RemoteWebDriver(new URL(hubURL), options));
                System.out.println("--- Successfully routed to Docker Selenium Grid (Chrome) ---");
            }
            else if (br.equalsIgnoreCase("firefox")) {
                FirefoxOptions options = new FirefoxOptions();
                driver.set(new RemoteWebDriver(new URL(hubURL), options));
                System.out.println("--- Successfully routed to Docker Selenium Grid (Firefox) ---");
            }

        } else {
            // Fallback default back to local execution if 'os' parameter isn't 'Linux'
            System.out.println("OS parameter is not Linux. Running locally instead...");
            // Your old local driver initialization code goes here (e.g., driver.set(new ChromeDriver());)
        }
    }

    public WebDriver getDriver() {
        return driver.get();
    }
}