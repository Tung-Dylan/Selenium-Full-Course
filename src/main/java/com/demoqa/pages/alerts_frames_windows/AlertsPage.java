package com.demoqa.pages.alerts_frames_windows;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.clickJS;

public class AlertsPage extends Alert_Frames_WindowsPage{
    private By informationAlertButton = By.xpath("//*[@id=\"alertButton\"]");
    private By confirmationAlertButton = By.xpath("//*[@id=\"confirmButton\"]");
    private By confirmationResult = By.xpath("//*[@id=\"confirmResult\"]");
    private By promptAlertButton = By.xpath("//*[@id=\"promtButton\"]");
    private By promptResult = By.xpath("//*[@id=\"promptResult\"]");

    public void clickInformationAlertButton(){
        clickJS(informationAlertButton);
    }

    public void clickConfirmationAlertButton(){
        clickJS(confirmationAlertButton);
    }

    public String getConfirmationResult(){
        return find(confirmationResult).getText();
    }

    public void clickPromtAlertButton(){
        clickJS(promptAlertButton);
    }

    public String getPromptAlertResult(){
        return find(promptResult).getText();
    }
}
