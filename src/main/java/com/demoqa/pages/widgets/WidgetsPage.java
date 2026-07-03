package com.demoqa.pages.widgets;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.clickJS;
import static utilities.JavaScriptUtility.scrollToElementJS;

public class WidgetsPage extends HomePage {

    private By selectMenuItem = By.xpath("//li[@id='item-8']//span[text()='Select Menu']");
    private By datePicckerMenuItem = By.xpath("//span[text()='Date Picker']");
    private By progressBarMenuItem = By.xpath("//span[text()='Progress Bar']");
    private By sliderMenuItem = By.xpath("//span[text()='Slider']");

    public SelectMenuPage clickSelectMenu(){
        scrollToElementJS(selectMenuItem);
        clickJS(selectMenuItem);
        return new SelectMenuPage();
    }

    public DatePickerMenuPage clickDatePicker(){
        scrollToElementJS(datePicckerMenuItem);
        clickJS(datePicckerMenuItem);
        return new DatePickerMenuPage();
    }

    public ProgressBarPage clickProgressBar(){
        scrollToElementJS(progressBarMenuItem);
        clickJS(progressBarMenuItem);
        return new ProgressBarPage();
    }

    public SliderPage clickSlider(){
        scrollToElementJS(sliderMenuItem);
        clickJS(sliderMenuItem);
        return new SliderPage();
    }
}
