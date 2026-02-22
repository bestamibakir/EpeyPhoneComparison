package org.example.objectrepository;

import org.openqa.selenium.By;

public class SearchPageLocators {
    public static final By resultRows = By.cssSelector("ul.metin.row");
    public static final By sponsored = By.cssSelector(".sponsormetni");
    public static final By productName = By.cssSelector("a.urunadi");
    //public static final By productMemory = By.cssSelector("div.detay.cell > span.aile");
    public static final By productMemory = By.cssSelector("div.detay.cell span.aile");
    public static final By addCompareButton = By.cssSelector("div.kiyasla");
    public static final By compareButton = By.xpath("//div[@id='kiyasla']//a[contains(@class,'button') and contains(.,'Seçilenleri Karşılaştır')]");

}
