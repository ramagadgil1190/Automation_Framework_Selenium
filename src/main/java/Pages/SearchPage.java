package Pages;

import Utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static Utils.DriverFactory.driver;
import static Utils.DriverFactory.getDriver;

public class SearchPage {

    public WebElement getElementByText(String text) {
        return getDriver().findElement(
                By.xpath("//button[contains(text(),'" + text + "')]")
        );
    }
    public WebElement AddToCart() {
        return DriverFactory.getDriver().findElement(By.xpath("//button[contains(text(),'Add to cart')][1]"));


    }
}
