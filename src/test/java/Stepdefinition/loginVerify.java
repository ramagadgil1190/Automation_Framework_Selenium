package Stepdefinition;

import Pages.loginPage;
import Utils.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;


public class loginVerify extends BaseClass {

    loginPage login = new loginPage();

    @Given("User is on login page")
    public void user_is_on_login_page() throws InterruptedException {
        if(isElementPresent(login.searchbox)) {
            System.out.println("searchbox field is present");
        } else {
            System.out.println("searchbox field is NOT present");
        }
        Thread.sleep(5);
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("User should be able see homepage")
    public void user_should_be_able_see_homepage() throws InterruptedException {
        if(isElementPresent(login.searchbox)) {
            System.out.println("searchbox field is present");
        } else {
            System.out.println("searchbox field is NOT present");
        }
        // Write code here that turns the phrase above into concrete actions
    }



}
