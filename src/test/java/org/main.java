package org;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


import java.net.MalformedURLException;
import java.net.URL;

public class main {
    public AndroidDriver driver;
    @BeforeTest
    public void setup() throws MalformedURLException {
        String appiumServerUrl = "http://127.0.0.1:4723/";
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:automationName", "uiautomator2");
        dc.setCapability("appium:udid","d7bddca3");
        dc.setCapability("appium:noReset", true);
        dc.setCapability("appium:app", System.getProperty("user.dir")+"/Apps/ApiDemos-debug.apk");
//        dc.setCapability(CapabilityType.BROWSER_NAME, "Chrome");
        driver= new AndroidDriver(new URL(appiumServerUrl),dc);

    }
    @Test
    public void tests() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("Accessibility")
        )).click();
        System.out.println("Accessibility clicked");
//        driver.findElement(AppiumBy.accessibilityId("Accessibility")).click();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Custom View"))).click();
//        driver.findElement(AppiumBy.accessibilityId("Custom View")).click();
        System.out.println("Custom View clicked");
        String title= String.valueOf(wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text='Accessibility/Custom View']"))).getText());
//         String title = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Accessibility/Custom View']")).getText();

        System.out.println("Title is: " + title);
//        Thread.sleep(2000);



    }
    @AfterTest
    public void close(){
        driver.quit();
    }
}

