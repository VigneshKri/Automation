package core;

import com.microsoft.playwright.Locator;

public class BasePage extends BaseFramework {

    protected BasePage() {
    }

    protected void waitAndClick(Locator locator) {
        locator.click();
    }

    protected void waitAndFill(Locator locator, String value) {
        locator.fill(value);
    }

    //for textbox and <input> <textarea> and <select>
    protected String waitAndGetText(Locator locator) {
        return locator.inputValue();
    }

    protected void selectDropdownValue(Locator locator, String value) {
        locator.selectOption(value);
    }

    protected void hoverOnElement(Locator locator) {
        locator.hover();
    }

    protected boolean isElementVisible(Locator locator) {
        return locator.isVisible();
    }
}
