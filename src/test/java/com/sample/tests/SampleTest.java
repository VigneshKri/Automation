package com.sample.tests;

import com.sample.BaseTest;
import core.model.LoginData;
import core.pages.DemoPage;
import core.reports.ExtentLogger;
import core.utils.TestDataUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {
    
    @Test(description = "Verify demo page form functionality with dynamic elements", groups = {"smoke", "regression"})
    public void sampleTest() {
        ExtentLogger.assignAuthor("QA Team");
        ExtentLogger.assignCategory("Smoke", "Regression");
        
        LoginData loginData = TestDataUtils.generateLoginData();
        ExtentLogger.info("Generated test data - Name: " + loginData.getName() + ", Email: " + loginData.getEmail());

        ExtentLogger.step("Navigate to Demo page");
        getPage(DemoPage.class).navigateToDemo();
        
        ExtentLogger.step("Fill in user name");
        getPage(DemoPage.class).fillName(loginData.getName());
        
        ExtentLogger.step("Fill in email address");
        getPage(DemoPage.class).fillEmail(loginData.getEmail());
        
        ExtentLogger.step("Click dynamic button");
        getPage(DemoPage.class).clickDynamicButton();
        
        ExtentLogger.step("Verify name text matches input");
        Assert.assertEquals(getPage(DemoPage.class).getNameText(), loginData.getName(),
                "Name text does not match");
        ExtentLogger.pass("Name verification passed");
        
        ExtentLogger.step("Verify email text matches input");
        Assert.assertEquals(getPage(DemoPage.class).getEmailText(), loginData.getEmail(),
                "Email text does not match");
        ExtentLogger.pass("Email verification passed");
        
        ExtentLogger.step("Fill in address");
        getPage(DemoPage.class).fillAddress(loginData.getAddress());
        
        ExtentLogger.step("Verify address text matches input");
        Assert.assertEquals(getPage(DemoPage.class).getAddressText(), loginData.getAddress(),
                "Address text does not match");
        ExtentLogger.pass("Address verification passed");
        
        ExtentLogger.step("Select gender radio button");
        getPage(DemoPage.class).selectGenderRadioButton();
        
        ExtentLogger.step("Select days from dropdown");
        getPage(DemoPage.class).selectDays();
        
        ExtentLogger.step("Select country from dropdown: " + loginData.getDropdownValue());
        getPage(DemoPage.class).selectCountryDropdown(loginData.getDropdownValue());
        
        ExtentLogger.step("Mouse hover on button");
        getPage(DemoPage.class).mouseHoverOnButton();
        
        ExtentLogger.step("Verify Mobiles link is visible on hover");
        Assert.assertTrue(getPage(DemoPage.class).isMobilesVisible(),
                "Mobiles link is not visible on mouse hover");
        ExtentLogger.pass("Mobiles visibility verification passed");
        
        ExtentLogger.pass("Sample test completed successfully");
    }
}
