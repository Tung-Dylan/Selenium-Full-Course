package com.demoqa.pages.elements;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.clickJS;
import static utilities.JavaScriptUtility.scrollToElementJS;

public class ElementsPage extends HomePage {

    private By webTablesMenuItem = By.xpath("//li[@id='item-3']/a/span[text()='Web Tables']");
    private By linksMenuItem = By.xpath("//li[@id='item-5']/a/span[text()='Links']");
    private By dynamicPropertiesMenuItem = By.xpath("//*[@id=\"item-8\"]/a");
    private By textBoxMenuItem = By.xpath("//li[@id='item-0']//span[normalize-space()='Text Box']");

    public WebTablesPage clickWebTables(){
        delay(3000);
        click(webTablesMenuItem);
        return new WebTablesPage();
    }

    public LinksPage clickLinks(){
        delay(3000);
        click(linksMenuItem);
        return new LinksPage();
    }

    public DynamicPropertiesPage clickDynamicProperties(){
        scrollToElementJS(dynamicPropertiesMenuItem);
        clickJS(dynamicPropertiesMenuItem);
        return new DynamicPropertiesPage();
    }

    public TextBoxPage clickTextBox(){
        scrollToElementJS(textBoxMenuItem);
        clickJS(textBoxMenuItem);
        return new TextBoxPage();
    }
}
