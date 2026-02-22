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

//    public boolean addProductToCompare(String expectedName, String expectedMemory) {
//        // Sonuç satırları gelmeden devam etme
//        if (!isElementExist(SearchPageLocators.resultRows)) {
//            return false;
//        }
//
//        List<WebElement> rows = driver.findElements(SearchPageLocators.resultRows);
//
//        String expectedNameLower = expectedName.trim().toLowerCase(Locale.ROOT);
//        String expectedMemoryLower = expectedMemory.trim().toLowerCase(Locale.ROOT);
//
//        for (WebElement row : rows) {
//            // Reklam satırını atla
//            boolean sponsored = !row.findElements(SearchPageLocators.sponsored).isEmpty();
//            if (sponsored) {
//                continue;
//            }
//
//            String name = row.findElement(SearchPageLocators.productName)
//                    .getText().trim().toLowerCase(Locale.ROOT);
//
//            String memory = row.findElement(SearchPageLocators.productMemory)
//                    .getText().trim().toLowerCase(Locale.ROOT);
//
//            if (name.contains(expectedNameLower) && memory.contains(expectedMemoryLower)) {
//                row.findElement(SearchPageLocators.addCompareButton).click();
//                return true;
//            }
//        }
//
//        return false;
//    }

    public boolean addProductToCompare(String expectedName, String expectedMemory) {
        if (!isElementExist(SearchPageLocators.resultRows, 10)) {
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

}

