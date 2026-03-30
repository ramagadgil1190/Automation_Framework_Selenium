package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class BaseClass {

    protected WebDriver driver;

    public void launchBrowser() {

       // driver = new ChromeDriver();

        String url = ConfigReader.getProperty("baseUrl");

        driver.get(url);
    }

    public boolean isElementPresent(By locator) {
        return DriverFactory.getDriver().findElements(locator).isEmpty();

    }

    public void SendText(By locator, String searchtext) {
        DriverFactory.getDriver().findElement(locator).sendKeys(searchtext);
    }
        public void tearDown() {

        driver.quit();

    }

    public void sendenter(By locator){
         DriverFactory.getDriver().findElement(locator).sendKeys(Keys.ENTER);



    }

}