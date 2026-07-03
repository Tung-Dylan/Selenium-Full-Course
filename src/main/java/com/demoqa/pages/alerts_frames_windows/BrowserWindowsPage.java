package com.demoqa.pages.alerts_frames_windows;

import org.openqa.selenium.By;

import java.util.Set;

import static utilities.JavaScriptUtility.clickJS;
import static utilities.SwitchToUtility.switchToWindow;

public class BrowserWindowsPage extends Alert_Frames_WindowsPage{
    private By newWindowButton = By.xpath("//*[@id=\"windowButton\"]");

    public void clickNewWindowButton(){
        clickJS(newWindowButton);
    }

    public void switchToNewWindow(){
        //Step 1 : Get the Current "Main" Window Handle
        String currentHandle = driver.getWindowHandle();
        System.out.println("Main Window ID: " + currentHandle + "\n");

        //Step 2 : Get All Window Handle
        Set<String> allHandles = driver.getWindowHandles();
        System.out.println("# of Open Windows: " + allHandles.size());
        for (String handle : allHandles){
            if (currentHandle.equals(handle)){
                System.out.println("1st Window ID: " + handle);
            }
            else{
                switchToWindow(handle);
                System.out.println("2nd Window ID: " + handle);
            }
        }

        //Step 3 : Switch To The New Window Using The Window Handle
    }
}
