package Hooks;

import Utils.BaseClass;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.chrome.ChromeDriver;
import com.aventstack.extentreports.*;
import Reports.ExtentManager;
import Utils.ScreenshotUtil;
import static Utils.DriverFactory.getDriver;
import static Utils.DriverFactory.initDriver;

public class Hooks extends BaseClass {
    public static ExtentReports extent = ExtentManager.getInstance();
    public static ExtentTest test;
    @Before("@UI")
    public void setUp(Scenario scenario) {

        String chrome = "chrome";
        initDriver(chrome);
        driver = getDriver();
        launchBrowser();
        test = extent.createTest(scenario.getName());

    }

    @After("@UI")
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {

            test.fail("Scenario Failed");

            String path = ScreenshotUtil.capture(driver, scenario.getName());

            try {
                test.fail("scenario failed");

                test.fail("Screenshot",
                        MediaEntityBuilder.createScreenCaptureFromPath(path).build());

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            test.pass("Scenario Passed");
        }

        driver.quit();
    }

    @AfterAll
    public static void flushReport() {
        extent.flush();
    }
}