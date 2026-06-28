package com.framework.base;

import com.framework.pages.HomePage;
import com.framework.utils.CommonUtilities;
import io.qameta.allure.internal.shadowed.jackson.core.type.TypeReference;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

public class Basetest {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    protected WebDriver driver;

    // Declared here, but must be initialized inside setup AFTER driver is created
    public CommonUtilities commonUtilities;
    public HomePage homePage;

    @DataProvider(name = "testData")
    public Object[][] getJsonData(Method method) throws IOException {
        // 1. Extract the description from the test method metadata
        Test testAnnotation = method.getAnnotation(Test.class);
        String descriptionName = testAnnotation.description(); // e.g., "tc1"

        // 2. Dynamically build the file path using the description name
        File jsonFile = new File("src/test/testdata/" + descriptionName + ".json");

        // 3. Parse the matching JSON file
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> dataMap = mapper.readValue(jsonFile,
                new TypeReference<Map<String, Object>>() {});

        return new Object[][] {
                { dataMap }
        };
    }

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
        driverThreadLocal.set(driver);
        driver.manage().window().maximize();
        commonUtilities = new CommonUtilities(driver);
        homePage = new HomePage(driver);

        commonUtilities.naviagtetoUrl(driver, "https://www.sreenidhirajakrishnan.com/practice");
    }

    @Test
    public void run(){
        System.out.println("Test is running");
    }

    // This will pull src/test/testdata/tc1.json automatically
    @Test(description = "tc1", dataProvider = "testData")
    public void tc1_BasicFormFill(Map<String, Object> testData){
        homePage.basicFormFill(driver, testData);
    }

    // This will pull src/test/testdata/tc2.json automatically
    @Test(description = "tc2")
    public void tc2_ButtonInteraction(){
        homePage.buttonInteraction(driver);
    }

    // This will pull src/test/testdata/tc3.json automatically
    @Test(description = "tc3")
    public void tc3_CheckBoxInteraction(){
        homePage.CheckBoxInteraction(driver);
    }

    @AfterSuite
    public void tearDown() {
        commonUtilities.quiturl(driver);
    }
}