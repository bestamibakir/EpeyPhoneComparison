package org.example.base;

import org.example.utility.ConfigReader;
import org.openqa.selenium.*;

import java.time.Duration;

public class AbstractPage {

    protected final WebDriver driver;
    protected final WaitHelper helper;

    public AbstractPage(WebDriver driver){
        this.driver = driver;
        this.helper = new WaitHelper(driver, Duration.ofSeconds(Integer.parseInt(ConfigReader.get("timeout.default"))));
    }

    public void navigateTo(String url){
        try{
            if (driver != null){
                driver.get(url);
            }
        } catch (Exception e) {
            System.out.println("Url açılırken hata " + e.getMessage());
        }
    }

    public boolean isElementExist(By by){
        return isElementExist(by, Integer.parseInt(ConfigReader.get("timeout.default")));
    }

    public boolean isElementExist(By by, int timeInSec){
        try{
            helper.presence(by,timeInSec);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean waitUntilUrlContains(String text) {
        return helper.urlContains(text);
    }

    public boolean waitUntilUrlContains(String text, int timeInSec) {
        return helper.urlContains(text, timeInSec);
    }

    public boolean click(By by){
        try{
            // element tıklanabilir olana kadar bekler
            WebElement element = helper.clickable(by);
            element.click();
            return true;
        } catch (TimeoutException e) {
            System.out.println("Element zamanında tıklanabilir olmadı " + e.getMessage());
            return false;
        } catch (ElementNotInteractableException |
        NoSuchElementException e){
            System.out.println("Elemente tıklanamadı " + e.getMessage());
            return false;
        }
    }

    public boolean sendKeys(By by, String text, boolean pressEnter){

        try{
            // element görünür olana kadar bekle
            WebElement element = helper.visible(by);

            if(!element.isEnabled()){
                System.out.println("Element aktif değil " + by);
                return false;
            }

            element.clear();
            element.sendKeys(text);

            if (pressEnter){
                element.sendKeys(Keys.ENTER);
            }

            return true;

        } catch (TimeoutException e) {
            System.out.println("Element görünür değil " + e.getMessage());
            return false;
        } catch (InvalidElementStateException | NoSuchElementException e) {
            System.out.println("Text yazılamadı " + e.getMessage());
            return false;
        }

    }

}
