package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class multipleBrowser {

    @Test
    @Parameters("browser")
    public void testTitle(String browser){
        System.out.println(
                "Browser: " + browser +
                        " | Thread ID: " + Thread.currentThread().getId()
        );
        WebDriver driver;

        if(browser.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        }
        else if(browser.equalsIgnoreCase("edge")){
            driver = new EdgeDriver();
        }
        else{
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        Assert.assertTrue(driver.getTitle().contains("Selenium WebDriver"));
    }
}
