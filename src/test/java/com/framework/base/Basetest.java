package com.framework.base;

import com.framework.pages.HomePage;
import com.framework.utils.CommonUtilities;
import io.qameta.allure.internal.shadowed.jackson.core.type.TypeReference;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Map;

public class Basetest {
    // ThreadLocal ensures parallel threads on Docker grid don't overwrite each other's drivers
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    // Helper method to safely pull the current active thread's driver instance
    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public CommonUtilities commonUtilities;
    public HomePage homePage;

    @DataProvider(name = "testData")
    public Object[][] getJsonData(Method method) throws IOException {
        Test testAnnotation = method.getAnnotation(Test.class);
        String descriptionName = testAnnotation.description();

        File jsonFile = new File("src/test/testdata/" + descriptionName + ".json");
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> dataMap = mapper.readValue(jsonFile,
                new TypeReference<Map<String, Object>>() {});

        return new Object[][] { { dataMap } };
    }

    // 1. Changed to @BeforeClass or @BeforeMethod so it runs for every class context
    // 2. Added Parameters to catch the configuration from your grid-docker.xml
    @BeforeClass
    @Parameters({"os", "browser"})
    public void setUp(@Optional("Windows") String os, @Optional("chrome") String browser) throws Exception {
        WebDriver localDriver = null;

        // Check if the XML instructs to run on your Linux Docker Grid
        if (os.equalsIgnoreCase("Linux")) {
            String hubURL = "http://localhost:4444/wd/hub";

            if (browser.equalsIgnoreCase("chrome")) {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                localDriver = new RemoteWebDriver(new URL(hubURL), options);
            } else if (browser.equalsIgnoreCase("firefox")) {
                FirefoxOptions options = new FirefoxOptions();
                localDriver = new RemoteWebDriver(new URL(hubURL), options);
            }
        }
        // Fallback to local machine execution if not running suite configuration
        else {
            if (browser.equalsIgnoreCase("chrome")) {
                localDriver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("firefox")) {
                localDriver = new FirefoxDriver();
            }
        }

        if (localDriver != null) {
            driverThreadLocal.set(localDriver);
            getDriver().manage().window().maximize();

            // Initialize pages using the ThreadLocal safe driver instance
            commonUtilities = new CommonUtilities(getDriver());
            homePage = new HomePage(getDriver());

            commonUtilities.naviagtetoUrl(getDriver(), "https://www.sreenidhirajakrishnan.com/practice");
        }
    }

    @Test
    public void run(){
        System.out.println("Test is running");
    }

    @Test(description = "tc1", dataProvider = "testData")
    public void tc1_BasicFormFill(Map<String, Object> testData){
        // ALWAYS pass getDriver() instead of the unmanaged global class variable
        homePage.basicFormFill(getDriver(), testData);
    }

    @Test(description = "tc2")
    public void tc2_ButtonInteraction(){
        homePage.buttonInteraction(getDriver());
    }

    @Test(description = "tc3")
    public void tc3_CheckBoxInteraction(){
        homePage.CheckBoxInteraction(getDriver());
    }

    // Changed to @AfterClass to safely tear down the browser assigned to this test execution
    @AfterClass
    public void tearDown() {
        if (getDriver() != null) {
            commonUtilities.quiturl(getDriver());
            driverThreadLocal.remove(); // Clean up memory allocation for thread stability
        }
    }
}