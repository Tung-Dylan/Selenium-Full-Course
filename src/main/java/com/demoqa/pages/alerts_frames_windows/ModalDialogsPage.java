package com.demoqa.pages.alerts_frames_windows;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ModalDialogsPage extends Alert_Frames_WindowsPage{

    private By smallModalButton = By.xpath("//*[@id='showSmallModal']");
    private By smallModalText = By.xpath("//div[contains(@class,'modal-body')]");
    private By closeButton = By.xpath("//*[@id='closeSmallModal']");

    public void clickSmallModalButton(){
        click(smallModalButton);
    }

    public String getSmallModalText(){
        return find(smallModalText).getText();
    }

    public void clickCloseButotn(){
        click(closeButton);
    }
}
