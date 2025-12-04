package com.demoqa.pages.herokuapp;

import com.demoqa.core.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JsAlertsPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/javascript_alerts";

    private By jsAlertBtn   = By.xpath("//button[text()='Click for JS Alert']");
    private By jsConfirmBtn = By.xpath("//button[text()='Click for JS Confirm']");
    private By jsPromptBtn  = By.xpath("//button[text()='Click for JS Prompt']");
    private By resultText   = By.id("result");

    public JsAlertsPage(WebDriver driver) {
        super(driver);
    }

    public JsAlertsPage open() {
        driver.get(URL);
        return this;
    }

    public void clickJsAlert()   { driver.findElement(jsAlertBtn).click(); }
    public void clickJsConfirm() { driver.findElement(jsConfirmBtn).click(); }
    public void clickJsPrompt()  { driver.findElement(jsPromptBtn).click(); }

    public String getResultText() {
        return driver.findElement(resultText).getText().trim();
    }

    public String getAlertText() {
        Alert alert = driver.switchTo().alert();
        return alert.getText();
    }

    public void acceptAlert()  { driver.switchTo().alert().accept(); }
    public void dismissAlert() { driver.switchTo().alert().dismiss(); }

    public void sendTextToAlert(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
    }
}