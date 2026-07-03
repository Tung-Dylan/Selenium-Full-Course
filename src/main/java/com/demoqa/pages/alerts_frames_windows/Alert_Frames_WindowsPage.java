package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static utilities.JavaScriptUtility.clickJS;
import static utilities.JavaScriptUtility.scrollToElementJS;

public class Alert_Frames_WindowsPage extends HomePage {

    private By modalDialogsMenuItem = By.xpath("//li[@id='item-4']//span[text()='Modal Dialogs']");
    private By alertsMenuItem = By.xpath("//span[text()='Alerts']");
    private By framesMenuItem = By.xpath("//span[text()='Frames']");
    private By browserWindowsMenuItem = By.xpath("//span[text()='Browser Windows']");

    public ModalDialogsPage clickModalDalogs() {
        scrollToElementJS(modalDialogsMenuItem);
        clickJS(modalDialogsMenuItem);
        return new ModalDialogsPage();
    }

    public AlertsPage clickAlerts(){
        scrollToElementJS(alertsMenuItem);
        clickJS(alertsMenuItem);
        return new AlertsPage();
    }

    public FramesPage clickFrames(){
        scrollToElementJS(framesMenuItem);
        clickJS(framesMenuItem);
        return new FramesPage();
    }

    public BrowserWindowsPage clickBrowserWindows(){
        scrollToElementJS(browserWindowsMenuItem);
        clickJS(browserWindowsMenuItem);
        return new BrowserWindowsPage();
    }
}
