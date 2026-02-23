package org.example.objectrepository;

import org.openqa.selenium.By;

public class ComparePageLocators {
    public static final By comparedProductCards = By.cssSelector("div#satir.font16.tcenter.bold div.deger");

    public static final By comparedProductNameInCard = By.cssSelector("a:not(.aile)");

    public static final By comparedProductCapacityInCard = By.cssSelector("a.aile");
}
