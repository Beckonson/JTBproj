package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
// we need runwith option to run cucumber with jnit
@RunWith(Cucumber.class)
@CucumberOptions(
        // provide the path of the file to run
        features = "src/test/resources/features/features/",
        //glue is the keyword used to find the gherikin
        glue = "steps",
        //dryrun true for steps gen and false for actual execution
        dryRun = false,
        tags = "@smoke"

)

public class RunnerClass {

}
