package com.demoqa.pages.widgets;

import org.openqa.selenium.By;

import static utilities.GetUtility.getText;
import static utilities.JavaScriptUtility.clickJS;
import static utilities.WaitUtility.*;

public class ProgressBarPage extends WidgetsPage{

    private By startButton = By.xpath("//button[@id='startStopButton']");
    private By progressValue = By.xpath("//div[@id='progressBar']/div[@aria-valuenow='100']");

    public void clickStartButton(){
        clickJS(startButton);
    }

    public String getProgressValue(){
        fluentWaitUntilVisible(100, progressValue);
        return getText(progressValue);
    }
}








