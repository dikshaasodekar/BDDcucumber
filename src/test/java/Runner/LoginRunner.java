package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

import static org.testng.reporters.jq.BasePanel.C;

@CucumberOptions(
        features ="C:\\Users\\diksh\\IdeaProjects\\BDDcucumber\\src\\test\\java\\Features\\Ex12_RerunFailedScenarios.feature",
        glue={"Steps","Hooks"},
        //tags="@regression",
        //tags="@sanity or @smoke",
        //tags="@Smoke and @regression",
        //tags ="not @smoke",
        publish=true,
//        plugin = {"pretty","html:Reports/cucumber-reports/SampleReport.html"},
    plugin = {"rerun:target/FailedScenariosFiles/failed.txt"}
)
public class LoginRunner extends AbstractTestNGCucumberTests {
}
