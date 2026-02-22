package org.example.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//direkt instantiate edilmesin diye abstract
public abstract class BaseTest {

    protected WebDriver driver;

    //tarayıcı açma
    @BeforeEach
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    //tarayıcı kapatma
    @AfterEach
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
    }

}
