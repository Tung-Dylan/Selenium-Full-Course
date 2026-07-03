package part3_4.com.demoqa.test.part4.alerts;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import static utilities.SwitchToUtility.*;

@Test
public class AlertsTest extends BaseTest {

    public void testInformationAlert(){
        String expectedAlertText = "You clicked a button";
        var alertsPage = homePage.goToAlertsFramesWindowsCard().clickAlerts();
        alertsPage.clickInformationAlertButton();
        Assert.assertEquals(getAlertText(), expectedAlertText, "\nActual & Expected Messages Do Not Match");

        acceptAlert();
    }

    public void testConfirmationAlert(){
        var alertPage = homePage.goToAlertsFramesWindowsCard().clickAlerts();
        alertPage.clickConfirmationAlertButton();
        dismissAlert();
        String actualConfirmationResult = alertPage.getConfirmationResult();
        String expectedConfirmationResult = "You selected Cancel";

        Assert.assertEquals(actualConfirmationResult, expectedConfirmationResult, "\nYou Did Not Select Cancel");
    }

    public void testPromptAlert(){
        String alertText = "Selenium With Java";
        var alertsPage = homePage.goToAlertsFramesWindowsCard().clickAlerts();
        alertsPage.clickPromtAlertButton();
        setAlertText(alertText);
        acceptAlert();

        String actualResult = alertsPage.getPromptAlertResult();
        Assert.assertEquals(actualResult,"You entered " + alertText,"\nActual & Expected Results Do Not Match");
    }
}
