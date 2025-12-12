package com.orangehrmlive.demo.steps;


import com.orangehrmlive.demo.utilities.Utility;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Created by Jay Vaghani
 */
public class Hooks extends Utility {

    @Before
    public void setup() {
        // Launch browser before each scenario
        selectBrowser(PropertyReader.getInstance().getProperty("browser"));
    }

    @After
    public void tearDown(Scenario scenario) {
        // Take screenshot if scenario fails
        if (scenario.isFailed()) {
            final byte[] screenshot = getScreenshot();
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        // Close browser after each scenario
        closeBrowser();
    }

    // ================= Helper Method =================
    private byte[] getScreenshot() {
        // Cast driver to TakesScreenshot
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}




