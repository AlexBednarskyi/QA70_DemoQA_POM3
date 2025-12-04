package com.demoqa.tests;

import com.demoqa.core.TestBase;
import com.demoqa.pages.herokuapp.JsAlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JsAlertsTests extends TestBase {

    @Test
    public void jsAlert_accept_showsSuccessMessage() {
        JsAlertsPage alertsPage = new JsAlertsPage(driver);
        alertsPage.open();

        alertsPage.clickJsAlert();
        Assert.assertEquals(alertsPage.getAlertText(), "I am a JS Alert");
        alertsPage.acceptAlert();
        Assert.assertEquals(alertsPage.getResultText(), "You successfully clicked an alert");
    }

    @Test
    public void jsConfirm_accept_showsOk() {
        JsAlertsPage alertsPage = new JsAlertsPage(driver);
        alertsPage.open();

        alertsPage.clickJsConfirm();
        Assert.assertEquals(alertsPage.getAlertText(), "I am a JS Confirm");
        alertsPage.acceptAlert();
        Assert.assertEquals(alertsPage.getResultText(), "You clicked: Ok");
    }

    @Test
    public void jsConfirm_dismiss_showsCancel() {
        JsAlertsPage alertsPage = new JsAlertsPage(driver);
        alertsPage.open();

        alertsPage.clickJsConfirm();
        Assert.assertEquals(alertsPage.getAlertText(), "I am a JS Confirm");
        alertsPage.dismissAlert();
        Assert.assertEquals(alertsPage.getResultText(), "You clicked: Cancel");
    }

    @Test
    public void jsPrompt_accept_withText() {
        String text = "Hello QA";

        JsAlertsPage alertsPage = new JsAlertsPage(driver);
        alertsPage.open();

        alertsPage.clickJsPrompt();
        Assert.assertEquals(alertsPage.getAlertText(), "I am a JS prompt");

        alertsPage.sendTextToAlert(text);
        alertsPage.acceptAlert();

        Assert.assertEquals(alertsPage.getResultText(), "You entered: " + text);
    }

    @Test
    public void jsPrompt_dismiss_showsNull() {
        JsAlertsPage alertsPage = new JsAlertsPage(driver);
        alertsPage.open();

        alertsPage.clickJsPrompt();
        alertsPage.dismissAlert();
        Assert.assertEquals(alertsPage.getResultText(), "You entered: null");
    }
}
