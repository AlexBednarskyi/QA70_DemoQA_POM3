package com.demoqa.tests;

import com.demoqa.core.TestBase;
import com.demoqa.pages.herokuapp.NestedFramesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NestedFramesTests extends TestBase {

    @Test
    public void leftFrame_containsLEFT() {
        NestedFramesPage framesPage = new NestedFramesPage(driver);
        framesPage.open();
        Assert.assertEquals(framesPage.getLeftFrameText(), "LEFT");
    }

    @Test
    public void middleFrame_containsMIDDLE() {
        NestedFramesPage framesPage = new NestedFramesPage(driver);
        framesPage.open();
        Assert.assertEquals(framesPage.getMiddleFrameText(), "MIDDLE");
    }

    @Test
    public void rightFrame_containsRIGHT() {
        NestedFramesPage framesPage = new NestedFramesPage(driver);
        framesPage.open();
        Assert.assertEquals(framesPage.getRightFrameText(), "RIGHT");
    }

    @Test
    public void bottomFrame_containsBOTTOM() {
        NestedFramesPage framesPage = new NestedFramesPage(driver);
        framesPage.open();
        Assert.assertEquals(framesPage.getBottomFrameText(), "BOTTOM");
    }
}
