package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/",
        glue = {"Stepdefinition","Hooks"},
        plugin = {"pretty", "html:target/cucumber-report.html" },
        tags = "@UI" , // or no tags here and control tags from Maven command

monochrome = true
)

public class TestRunner {

}