package org.example.pages;

import org.example.base.AbstractPage;
import org.example.objectrepository.CommonLocators;
import org.example.objectrepository.SearchPageLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Locale;

public class SearchPage extends AbstractPage {
    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public boolean addProductToCompare(String expectedName, String expectedMemory) {
        if (!isElementExist(SearchPageLocators.resultRows)) {
            return false;
        }

        List<WebElement> rows = driver.findElements(SearchPageLocators.resultRows);

        String expectedNameLower = expectedName.trim().toLowerCase(Locale.ROOT);
        String expectedMemoryLower = expectedMemory.trim().toLowerCase(Locale.ROOT).replace(" ", "");

        for (WebElement row : rows) {
            if (!row.findElements(SearchPageLocators.sponsored).isEmpty()) {
                continue;
            }

            List<WebElement> nameEls = row.findElements(SearchPageLocators.productName);
            if (nameEls.isEmpty()) continue;

            String name = nameEls.get(0).getText().trim().toLowerCase(Locale.ROOT);
            if (!name.contains(expectedNameLower)) continue;

            List<WebElement> memoryEls = row.findElements(SearchPageLocators.productMemory);
            if (memoryEls.isEmpty()) continue;

            String memory = memoryEls.get(0).getText().trim().toLowerCase(Locale.ROOT).replace(" ", "");
            if (!memory.contains(expectedMemoryLower)) continue;

            List<WebElement> compareBtns = row.findElements(SearchPageLocators.addCompareButton);
            if (compareBtns.isEmpty()) continue;

            compareBtns.get(0).click();
            return true;
        }

        return false;
    }

    public boolean compareProducts() {
        return click(SearchPageLocators.compareButton);
    }

    public boolean searchAgain(String productName) {
        return sendKeys(CommonLocators.searchBar, productName, true);
    }

    public boolean tryOpenCompareWithSingleProductAndStayOnSearch() {
        boolean clicked = compareProducts();

        // Buton pasif/yoksa zaten beklenen davranış
        if (!clicked) {
            return true;
        }

        // Tıklanabildiyse de compare sayfasına geçmemeli
        return !waitUntilUrlContains("karsilastir", 3);
    }

}

