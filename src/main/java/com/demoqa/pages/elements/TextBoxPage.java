package com.demoqa.pages.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import static utilities.ActionsUtility.sendKeys;
import static utilities.GetUtility.getText;
import static utilities.JavaScriptUtility.clickJS;
import static utilities.JavaScriptUtility.scrollToElementJS;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class TextBoxPage extends ElementsPage{

    private By fullNameField = By.xpath("//input[@id='userName' and @placeholder='Full Name']");
    private By currentAddressField = By.xpath("//textarea[@id='currentAddress']");
    private By submitButton = By.id("submit");
    private By currentAddressResult = By.xpath("//div[@id='output']");

    public void setFullName(String name){
        scrollToElementJS(fullNameField);
        sendKeys(find(fullNameField), name);
    }

    public void setEmail(String email){
        setFullName(Keys.chord(Keys.TAB + email));
    }

    public void setCurrentAddress(String address){
        find(currentAddressField).sendKeys(address + Keys.ENTER);
    }

    public void clickSubmitButton(){
        scrollToElementJS(submitButton);
        clickJS(submitButton);
    }

    public String getCurrentAddress(){
        explicitWaitUntilVisible(5, currentAddressResult);
        return getText(currentAddressResult);
    }
}
