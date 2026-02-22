package org.example.pages;

import org.example.base.AbstractPage;
import org.example.objectrepository.CommonLocators;
import org.openqa.selenium.WebDriver;

public class HomePage extends AbstractPage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean waitUntilReady() {
        return isElementExist(CommonLocators.searchBar, 10);
    }

    public boolean searchFor(String productName) {
        return sendKeys(CommonLocators.searchBar, productName, true);
    }

}
