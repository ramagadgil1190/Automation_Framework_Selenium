package Stepdefinition;
import Pages.SearchPage;
import Pages.loginPage;
import Utils.BaseClass;
import Utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class AddToCart_Functionality extends BaseClass {
    loginPage login = new loginPage();
    SearchPage searchPage = new SearchPage();

    @When("User click on Add to cart button for selected item")
    public void user_click_on_add_to_cart_button_for_selected_item() throws InterruptedException {
        Thread.sleep(5);
        DriverFactory.getDriver().findElement(By.xpath("//h2[contains(@*,'iPhone 17 Pro Max 256 GB: 17.42 cm (6.9″) Display with Promotion, A19 Pro Chip, Best Battery Life in Any iPhone Ever, Pro Fusion Camera System, Center Stage Front Camera; Deep Blue')]/ancestor::div[contains(@class,'a-section a-spacing-small a-spacing-top-small')]//button[@name='submit.addToCart']")).click();
    }
    @Then("User should be able to see the same product in Cart")
    public void user_should_be_able_to_see_the_same_product_in_cart() throws InterruptedException {
        Thread.sleep(5);
    }


}