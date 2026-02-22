package org.example.pages;

import org.example.base.AbstractPage;
import org.openqa.selenium.WebDriver;

public class ComparePage extends AbstractPage {
    public ComparePage(WebDriver driver) {
        super(driver);
    }

    public boolean waitUntilLoaded() {
        return waitUntilUrlContains("karsilastir");
    }
}
