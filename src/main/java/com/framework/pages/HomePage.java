package com.framework.pages;

import com.framework.base.BasePage;
import com.framework.utils.CommonUtilities;
import com.sun.source.tree.AssertTree;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class HomePage extends BasePage {

    public CommonUtilities utilities;
    public BasePage basePage = new BasePage();
    public HomePage(WebDriver driver){

        utilities = new CommonUtilities(driver);
    }
    String url = basePage.readDataFromPropertyFile("url");
    //String url = "https://www.sreenidhirajakrishnan.com/practice?utm_source=sp_auto_dm&utm_referrer=sp_auto_dm";
    final By name = By.id("text-input");
    final By password = By.id("password-input");
    final By email =By.id("email-input");
    final By textInput = By.id("textarea-input");
    final By submitButton = By.id("form-submit");
    final By singleCLickButton = By.id("single-click-btn");
    final By doubleClickButton = By.id("double-click-btn");
    final By rightCLickButton = By.id("right-click-btn");
    private final By selectAllCheckBox = By.id("select-all");
    private final By CheckBoxB = By.id("check-b");

    public void test(WebDriver driver){
        utilities.naviagtetoUrl(driver,url);
    }

    public void basicFormFill(WebDriver driver, Map<String, Object> testData){
        utilities.naviagtetoUrl(driver,url);
        utilities.filldatainTextbox(driver,name,testData.get("name").toString());
        utilities.filldatainTextbox(driver,password,"123456");
        utilities.filldatainTextbox(driver,email,"email@gmail.com");
        utilities.filldatainTextbox(driver,textInput,"This is a test message");
        utilities.click(driver,submitButton);
    }

    public void buttonInteraction(WebDriver driver){
        utilities.naviagtetoUrl(driver,url);
        utilities.rightClick(driver,rightCLickButton);
        utilities.doubleClick(driver,doubleClickButton);
        utilities.click(driver,singleCLickButton);
    }

    public void CheckBoxInteraction(WebDriver driver){
        utilities.naviagtetoUrl(driver,url);
        utilities.enableCheckbox(driver,selectAllCheckBox);
        utilities.enableCheckbox(driver,CheckBoxB);
        System.out.println(utilities.isenabled(driver,CheckBoxB) + "it is!");

    }
}
