package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class grid {

    @Test
    public void test() throws MalformedURLException {
        ChromeOptions options = new ChromeOptions();

        WebDriver driver = new RemoteWebDriver(
                new URL("http://localhost:4444"),
                options
        );

        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        Assert.assertTrue(driver.getTitle().contains("Selenium"));
    }

    @Test
    @Parameters("browser")
    public void testMultipleBrowser(String browser) throws Exception{
        WebDriver driver;

        if(browser.equalsIgnoreCase("chrome")){

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    new ChromeOptions()
            );

        } else if(browser.equalsIgnoreCase("edge")){

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    new EdgeOptions()
            );

        } else {

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    new FirefoxOptions()
            );
        }

        System.out.println(
                "Browser: " + browser +
                        " | Thread ID: " +
                        Thread.currentThread().getId()
        );

        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        Assert.assertTrue(driver.getTitle().contains("Selenium"));
    }
}
