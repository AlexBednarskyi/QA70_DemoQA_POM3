package com.demoqa.pages.herokuapp;

import com.demoqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/nested_frames";

    public NestedFramesPage(WebDriver driver) {
        super(driver);
    }

    public NestedFramesPage open() {
        driver.get(URL);
        return this;
    }

    private String getBodyText() {
        return driver.findElement(By.tagName("body")).getText().trim();
    }

    public String getLeftFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");
        String text = getBodyText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getMiddleFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-middle");
        String text = driver.findElement(By.id("content")).getText().trim();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getRightFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-right");
        String text = getBodyText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getBottomFrameText() {
        driver.switchTo().frame("frame-bottom");
        String text = getBodyText();
        driver.switchTo().defaultContent();
        return text;
    }
}
