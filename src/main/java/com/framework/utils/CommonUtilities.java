package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v146.page.model.Screenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;

public class CommonUtilities {

    public WebDriver driver;
    public CommonUtilities(WebDriver driver){
        this.driver=driver;
    }
    public void click(WebDriver driver, By locator){
        driver.findElement(locator).click();
    }

    public void naviagtetoUrl(WebDriver driver,String url){
        driver.get(url);
    }

    public void closeurl(WebDriver driver){
        driver.close();
    }

    public void quiturl(WebDriver driver){
        driver.quit();
    }

    public void filldatainTextbox(WebDriver driver, By locator, String data){
        driver.findElement(locator).sendKeys(data);
    }

    public void enableCheckbox(WebDriver driver , By locator){
        driver.findElement(locator).click();
    }

    public void selectFromDropDownByVisibleText(WebDriver driver,By locator,String data){
        Select select = new Select(driver.findElement(locator));
        select.selectByVisibleText(data);
    }

    public void selectFromDropDownByValue(WebDriver driver,By locator,String data){
        Select select = new Select(driver.findElement(locator));
        select.selectByValue(data);
    }

    public void selectFromDropDownByIndex(WebDriver driver,By locator,int data){
        Select select = new Select(driver.findElement(locator));
        select.selectByIndex(data);
    }

    public void rightClick(WebDriver driver,By locator){
        Actions action = new Actions(driver);
        action.contextClick(driver.findElement(locator)).perform();
    }

    public void doubleClick(WebDriver driver,By locator){
        Actions action = new Actions(driver);
        action.doubleClick(driver.findElement(locator)).perform();
    }

    public void dragAndDrop(WebDriver driver,By srcLocator,By destLocator){
        Actions actions = new Actions(driver);
        actions.dragAndDrop(driver.findElement(srcLocator), driver.findElement(destLocator)).perform();
    }

    public void acceptAlert(WebDriver driver){
        driver.switchTo().alert().accept();
    }

    public void dismissAler(WebDriver driver){
        driver.switchTo().alert().dismiss();
    }

    public void fillDataInAlert(WebDriver driver,String data){
        driver.switchTo().alert().sendKeys(data);
    }

    public void switchWindowByTitle(WebDriver driver,String Title){
        Set<String> windows = driver.getWindowHandles();
        for(String window : windows) {
            driver.switchTo().window(window.toString());
            if (driver.getTitle().equals(Title)) {
                break;
            }
        }
    }

    public void switchWindowByXpath(WebDriver driver,By locator){
        Set<String> windows = driver.getWindowHandles();
        for(String window : windows) {
            driver.switchTo().window(window.toString());
            if (driver.findElement(locator).isDisplayed()) {
                break;
            }
        }
    }

    public void switchtoFrameByFrameName(WebDriver driver,String frmename){
        driver.switchTo().frame(frmename);
    }

    public void waitImplicitlyforSeconds(WebDriver driver,int seconds){
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(seconds));
    }

    public void waitForElementToBeVisible(WebDriver driver,By locator,int seconds){
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForElementToBeEnabled(WebDriver driver,By locator,int seconds){
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void clickUsingJs(WebDriver driver,By locator){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(locator));
    }

    public void scrollToElement(WebDriver driver,By locator){
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void hoverToElement(WebDriver driver, By locator){
        Actions actions = new Actions(driver);
        WebElement element = driver.findElement(locator);
        actions.moveToElement(element).perform();
    }

    public void captureScreenShot(WebDriver driver,String pagename){
    }

    public boolean isenabled(WebDriver driver,By locator){
        return driver.findElement(locator).isEnabled();
    }

}
