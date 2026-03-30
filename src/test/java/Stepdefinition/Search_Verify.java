package Stepdefinition;
import Pages.loginPage;
import Utils.BaseClass;
import Utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class Search_Verify extends BaseClass{
    loginPage login = new loginPage();

    @When("User search product using desired keyword in search")
    public void user_search_product_using_desired_keyword_in_search() throws InterruptedException {

        SendText(login.searchbox,"iPhone 17 Pro Max 256 GB: 17.42 cm (6.9″) Display with Promotion, A19 Pro Chip, Best Battery Life in Any iPhone Ever, Pro Fusion Camera System, Center Stage Front Camera; Deep Blue");
        sendenter(login.searchbox);
        Thread.sleep(5);

    }
    @Then("User should be able to see the list of products as per search criteria")
    public void user_should_be_able_to_see_the_list_of_products_as_per_search_criteria() throws InterruptedException {
        Thread.sleep(5);

        if(DriverFactory.getDriver().findElement(By.xpath("//*[contains(text(),'iPhone 17 Pro Max 256 GB: 17.42 cm (6.9″) Display with Promotion, A19 Pro Chip, Best Battery Life in Any iPhone Ever, Pro Fusion Camera System, Center Stage Front Camera; Deep Blue')]")).isDisplayed());
        {
            System.out.print("Search is correct");
        }
       }
    }

