package org.example.pages;

import org.example.base.AbstractPage;
import org.example.objectrepository.ComparePageLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Locale;

public class ComparePage extends AbstractPage {
    public ComparePage(WebDriver driver) {
        super(driver);
    }

    public boolean waitUntilLoaded() {
        return waitUntilUrlContains("karsilastir");
    }

    private String normalize(String text) {
        return text.toLowerCase(Locale.ROOT)
                .replace('\u00A0', ' ')
                .replaceAll("\\s+", " ")
                .trim();
    }

    private String normalizeCapacity(String text) {
        return normalize(text)
                .replace("(", "")
                .replace(")", "")
                .replace(" ", "");
    }

    public boolean hasComparedPair(String expectedName, String expectedCapacity) {
        List<WebElement> cards = driver.findElements(ComparePageLocators.comparedProductCards);

        String expectedNameNorm = normalize(expectedName);
        String expectedCapNorm = normalizeCapacity(expectedCapacity);

        for (WebElement card : cards) {
            List<WebElement> nameEls = card.findElements(ComparePageLocators.comparedProductNameInCard);
            List<WebElement> capEls = card.findElements(ComparePageLocators.comparedProductCapacityInCard);

            if (nameEls.isEmpty() || capEls.isEmpty()) {
                continue;
            }

            String actualName = normalize(nameEls.get(0).getText());
            String actualCap = normalizeCapacity(capEls.get(0).getText());

            // aynı kartta name + capacity birlikte doğrulanır
            if (actualName.contains(expectedNameNorm) && actualCap.contains(expectedCapNorm)) {
                return true;
            }
        }

        return false;
    }

    public boolean areComparedPairsCorrect(String name1, String cap1, String name2, String cap2) {
        if (!waitUntilLoaded()) {
            return false;
        }
        return hasComparedPair(name1, cap1) && hasComparedPair(name2, cap2);
    }

}
