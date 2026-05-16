package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\diksh\\IdeaProjects\\BDDcucumber\\src\\test\\java\\Features\\REx3_Product_E2E.feature",
        glue={"Steps","Hooks"},
        publish = true)

public class SwagLabRunner extends AbstractTestNGCucumberTests {
}
