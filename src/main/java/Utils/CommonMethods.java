package Utils;

import org.openqa.selenium.By;

import static Utils.DriverFactory.driver;

public class CommonMethods {
    public boolean isElementPresent(By locator) {
        return driver.get().findElements(By.id("searchbox")).size() > 0;
    }
}
