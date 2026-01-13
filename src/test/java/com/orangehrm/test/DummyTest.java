package com.orangehrm.test;

import com.orangehrm.base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DummyTest extends BaseClass {

    @Test
    public void dummyTest(){
        String title = getDriver().getTitle();
        Assert.assertEquals(title, "OrangeHRM", "Dummy Test Failed");

        System.out.println("Test Passed");
    }
}
