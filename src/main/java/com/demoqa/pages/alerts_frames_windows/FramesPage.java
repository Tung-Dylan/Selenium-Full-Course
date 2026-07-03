package com.demoqa.pages.alerts_frames_windows;

import org.openqa.selenium.By;

import static utilities.SwitchToUtility.*;

public class FramesPage extends Alert_Frames_WindowsPage{
    private By textInFrame = By.xpath("//*[@id=\"sampleHeading\"]");
    private String iFrameBigBox = "frame1";
    private By headerFramesText = By.xpath("//*[@id=\"framesWrapper\"]/h1");
    private By iFrameSmallBox = By.xpath("//div[@id=\"frame2Wrapper\"]/iframe");

    private void switchToBigBox(){
        //driver.switchTo().frame(iFrameBigBox);
        switchToFramesString(iFrameBigBox);
    }

    private void switchToSmallBox(){
        //switchToFrameIndex(1);
        switchToFrameElement(find(iFrameSmallBox));
    }

    public String getHeaderFramesText(){
        return find(headerFramesText).getText();
    }

    public String getTextInBigFrame(){
        switchToBigBox();
        String bigFrameText = find(textInFrame).getText();
        System.out.println("Big Frame Text : " + bigFrameText);

        //driver.switchTo().parentFrame();
        //driver.switchTo().defaultContent();
        switchToDefaultContent();
        return bigFrameText;
    }

    public String getTextInSmallFrame(){
        switchToSmallBox();
        String smallFrameText = find(textInFrame).getText();
        System.out.println("Small Frame Text: " + smallFrameText);
        switchToDefaultContent();
        return smallFrameText;
    }
}
