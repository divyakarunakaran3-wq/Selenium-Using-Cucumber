package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources", glue ="stepDefinition", tags = "@divya",
    monochrome = true
   )

public class RunnerClass extends AbstractTestNGCucumberTests {



}
