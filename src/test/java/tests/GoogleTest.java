package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleTitle() {
        driver.get("https://www.google.com");

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Google"));
    }
}

