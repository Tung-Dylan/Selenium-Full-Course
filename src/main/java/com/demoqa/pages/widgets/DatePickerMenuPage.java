package com.demoqa.pages.widgets;

import org.openqa.selenium.By;

import static utilities.DropDownUtility.selectByVisibleText;
import static utilities.JavaScriptUtility.clickJS;

public class DatePickerMenuPage extends WidgetsPage{
    private By selectDateField = By.id("datePickerMonthYearInput");
    private By monthDropDown = By.cssSelector(".react-datepicker__month-select");
    private By yearDropDown = By.cssSelector(".react-datepicker__year-select");
    private By dayValue(String day){
        String formattedDay = String.format("%03d", Integer.parseInt(day));
        return By.cssSelector(".react-datepicker__day--" + formattedDay);
    }

    public void clickDay(String day){
        clickJS(dayValue(day));
    }

    public boolean isDayInMonth(String day){
        return find(dayValue(day)).isDisplayed();
    }

    public void clickSelectDate(){
        clickJS(selectDateField);
    }

    public String getDate(){
        return find(selectDateField).getAttribute("value");
    }

    public void selectMonth(String month){
        selectByVisibleText(monthDropDown, month);
    }

    public void selectYear(String year){
        selectByVisibleText(yearDropDown, year);
    }
}
