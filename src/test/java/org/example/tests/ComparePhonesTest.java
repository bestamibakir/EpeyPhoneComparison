package org.example.tests;

import org.example.pages.ComparePage;
import org.example.pages.HomePage;
import org.example.pages.SearchPage;
import org.example.utility.ConfigReader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ComparePhonesTest extends BaseTest{

    public static final String IPHONE_1TB = "Apple iPhone 17 Pro Max";
    public static final String SAMSUNG_1TB = "Samsung Galaxy S25 Ultra";
    public static final String EXPECTED_CAPACITY = "1 TB";

    @Test
    void shouldCompareIphone17ProMaxAndS25Ultra1Tb() {
        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ComparePage compare = new ComparePage(driver);

        home.navigateTo(ConfigReader.get("base.url"));

        assertTrue(home.waitUntilReady(), "Ana sayfa hazır değil");
        assertTrue(home.searchFor(IPHONE_1TB), "iPhone araması başarısız");
        assertTrue(search.addProductToCompare(IPHONE_1TB, EXPECTED_CAPACITY),
                "iPhone karşılaştırmaya eklenemedi");

        assertTrue(search.searchAgain(SAMSUNG_1TB), "Samsung araması başarısız");
        assertTrue(search.addProductToCompare(SAMSUNG_1TB, EXPECTED_CAPACITY),
                "Samsung karşılaştırmaya eklenemedi");

        assertTrue(search.compareProducts(), "Karşılaştır butonuna tıklanamadı");
        assertTrue(compare.waitUntilLoaded(), "Karşılaştırma sayfası yüklenmedi");
    }

}
