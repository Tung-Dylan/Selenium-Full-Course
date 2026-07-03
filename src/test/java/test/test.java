package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
public class test {

    @Test
    public void testInfiniteScroll(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/infinite-scroll.html");
        driver.manage().window().maximize();

        JavascriptExecutor jsc = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By tagName = By.tagName("p");
        List<WebElement> paragraphs = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tagName,0));
        int initialParagraphSize = paragraphs.size(); //20
        Assert.assertEquals(initialParagraphSize,20);

        WebElement lastParagraph = driver.findElement(By.xpath(String.format("//p[%d]", initialParagraphSize)));
        String script = "arguments[0].scrollIntoView()";
        jsc.executeScript(script, lastParagraph);

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tagName, initialParagraphSize));
    }

    @Test
    public void testColorPicker(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        driver.manage().window().maximize();
        JavascriptExecutor jsc = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement colorPicker = driver.findElement(By.name("my-colors"));
        String initialColor = colorPicker.getDomAttribute("value");

        Color redCOlor = new Color(255,0,0,1);
        String script = String.format("arguments[0].setAttribute('value','%s');", redCOlor.asHex()); // #ff0000
        jsc.executeScript(script, colorPicker);

        String updateColor = colorPicker.getDomAttribute("value");
        Assert.assertNotEquals(updateColor, initialColor);
        Assert.assertEquals(Color.fromString(updateColor), redCOlor);
    }

    @Test
    public void testEnablingHiddenElement(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        driver.manage().window().maximize();
        JavascriptExecutor jsc = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement hiddenElement = driver.findElement(By.cssSelector("input[name='my-hidden']"));
        Assert.assertFalse(hiddenElement.isDisplayed());

        jsc.executeScript("arguments[0].removeAttribute('type');", hiddenElement);
        Assert.assertTrue(hiddenElement.isDisplayed());
    }

    @Test
    public void testAsyncScript(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        driver.manage().window().maximize();
        JavascriptExecutor jsc = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Duration pause = Duration.ofSeconds(2);
        String script = "const callback = arguments[arguments.length - 1];" +
                "window.setTimeout(callback, arguments[0]);";

        long initMilliSeconds = System.currentTimeMillis();
        jsc.executeAsyncScript(script, pause.toMillis());
        Duration elapsedTime = Duration.ofMillis(System.currentTimeMillis() - initMilliSeconds);
        Assert.assertTrue(!elapsedTime.minus(pause).isNegative());
    }
}












