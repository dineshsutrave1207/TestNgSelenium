package com.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.util.Properties;

public class BasePage {
    WebDriver driver ;

    public BasePage() {
    }

    public WebDriver setDriver() {
            driver = new ChromeDriver();
        return driver;
    }

    public WebDriver getDriver(){
        return setDriver();
    }

    public String readDataFromPropertyFile(String key){
        // Read data from config file
        String value = "";
        Properties prop = new Properties();
        File filepath = new File("src/test/resources/config.properties");
        try {
            prop.load(new java.io.FileInputStream(filepath));
            value = prop.getProperty(key);
            System.out.println("Value for key " + key + " is: " + value);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return value;
    }
}
