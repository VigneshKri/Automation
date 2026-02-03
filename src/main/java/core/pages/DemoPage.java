package core.pages;

import com.microsoft.playwright.Locator;
import core.constants.Constants;
import core.BasePage;

public class DemoPage extends BasePage {
    private final Locator userName;
    private final Locator emailAddress;
    private final Locator dynamicButton;
    private final Locator address;
    private final Locator genderRadioButton;
    private final Locator daysCheckbox;
    private final Locator countryDropdown;
    private final Locator mouseHover;
    private final Locator mobilesLocator;

    public DemoPage() {
        userName = getPageObject().locator("#name"); // assuming the ID is 'name'
        emailAddress = getPageObject().locator("//input[@id='email']");
        dynamicButton = getPageObject().locator("//button[@name='start']");
        address = getPageObject().locator("#textarea");
        genderRadioButton = getPageObject().locator("//input[@id='male']");
        daysCheckbox = getPageObject().locator("//input[@id='monday']");
        countryDropdown = getPageObject().locator("#country");
        mouseHover = getPageObject().locator("//button[@class='dropbtn']");
        mobilesLocator = getPageObject().locator("//a[text()='Mobiles']");
    }

    public void navigateToDemo() {
        getPageObject().navigate(Constants.BASE_URL);
    }

    public void fillName(String value) {
        waitAndFill(userName, value);
    }

    public void fillEmail(String value) {
        waitAndFill(emailAddress, value);
    }

    public void clickDynamicButton() {
        waitAndClick(dynamicButton);
    }

    public String getNameText() {
        return waitAndGetText(userName);
    }

    public String getEmailText() {
        return waitAndGetText(emailAddress);
    }

    public void fillAddress(String value) {
        waitAndFill(address, value);
    }

    public String getAddressText() {
        return waitAndGetText(address);
    }

    public void selectGenderRadioButton() {
        waitAndClick(genderRadioButton);
    }

    public void selectDays() {
        waitAndClick(daysCheckbox);
    }

    public void selectCountryDropdown(String value) {
        selectDropdownValue(countryDropdown, value);
    }

    public void mouseHoverOnButton() {
        hoverOnElement(mouseHover);
    }

    public boolean isMobilesVisible() {
        return isElementVisible(mobilesLocator);
    }
}

