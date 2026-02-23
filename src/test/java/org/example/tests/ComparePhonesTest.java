package org.example.tests;

import org.example.pages.ComparePage;
import org.example.pages.HomePage;
import org.example.pages.SearchPage;
import org.example.utility.ConfigReader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ComparePhonesTest extends BaseTest{

    public static final String IPHONE_MODEL = "Apple iPhone 17 Pro Max";
    public static final String SAMSUNG_MODEL = "Samsung Galaxy S25 Ultra";
    public static final String EXPECTED_CAPACITY = "1 TB";

    // happy path
    @Test
    void shouldCompareIphone17ProMaxAndS25Ultra1Tb() {
        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ComparePage compare = new ComparePage(driver);

        home.navigateTo(ConfigReader.get("base.url"));

        //home, search ve compare'deki metodlar boolean döndükleri için
        //assertTrue kontrol amaçlı
        assertTrue(home.waitUntilReady(), "Ana sayfa hazır değil");

        assertTrue(home.searchFor(IPHONE_MODEL), "iPhone araması başarısız");
        assertTrue(search.addProductToCompare(IPHONE_MODEL, EXPECTED_CAPACITY),
                "iPhone karşılaştırmaya eklenemedi");

        assertTrue(search.searchAgain(SAMSUNG_MODEL), "Samsung araması başarısız");
        assertTrue(search.addProductToCompare(SAMSUNG_MODEL, EXPECTED_CAPACITY),
                "Samsung karşılaştırmaya eklenemedi");

        assertTrue(search.compareProducts(), "Karşılaştır butonuna tıklanamadı");
        assertTrue(compare.waitUntilLoaded(), "Karşılaştırma sayfası yüklenmedi");

        assertTrue(compare.areComparedPairsCorrect(IPHONE_MODEL, EXPECTED_CAPACITY, SAMSUNG_MODEL, EXPECTED_CAPACITY),
                "Karşılaştırma kartlarında beklenen ürün+kapasite çiftleri yok"
        );
    }

    @Test
    void shouldNotOpenCompareWithSingleProduct() {
        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);

        home.navigateTo(ConfigReader.get("base.url"));

        assertTrue(home.waitUntilReady(), "Ana sayfa hazır değil");
        assertTrue(home.searchFor(IPHONE_MODEL), "iPhone araması başarısız");
        assertTrue(search.addProductToCompare(IPHONE_MODEL, EXPECTED_CAPACITY),
                "iPhone karşılaştırmaya eklenemedi");

        assertTrue(search.tryOpenCompareWithSingleProductAndStayOnSearch(),
                "Tek ürün ekliyken compare sayfasına geçilmemeliydi");
    }

    // negative test
    @Test
    void shouldNotAddProductWhenCapacityIsWrong() {
        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);

        String wrongCapacity = "99 TB"; // bilerek yanlış

        home.navigateTo(ConfigReader.get("base.url"));

        assertTrue(home.waitUntilReady(), "Ana sayfa hazır değil");
        assertTrue(home.searchFor(IPHONE_MODEL), "iPhone araması başarısız");

        assertFalse(
                search.addProductToCompare(IPHONE_MODEL, wrongCapacity),
                "Kapasite yanlışken ürün karşılaştırmaya eklenmemeliydi"
        );
    }

}
