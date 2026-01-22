package tests;

import annotations.TestRailCase;
import base.BaseTest;
import listeners.TestRailListener;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestRailListener.class)
public class BrowserAndGoogleTest extends BaseTest {

    // =========================
    // C38 - ChromeBrowserOpenDemo
    // =========================
    @Test
    @TestRailCase(id = "C38")
    public void ChromeBrowserOpenDemo() {
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Google"),
                "Browser did not open Google page");
    }

    // =========================
    // C39 - Google - Search test
    // =========================
    @Test
    @TestRailCase(id = "C39")
    public void GoogleSearchTest() {
        driver.get("https://www.google.com");

        driver.findElement(By.name("q"))
                .sendKeys("TestRail Selenium integration");

        driver.findElement(By.name("q")).submit();

        Assert.assertTrue(driver.getTitle().contains("TestRail"),
                "Search result page not loaded");
    }
}
