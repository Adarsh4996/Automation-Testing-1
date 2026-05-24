package ecommerceproject.cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/java/ecommerceproject/cucumber",glue = "ecommerceproject.stepdefination",
    monochrome=true,tags ="@ErrorValidation",plugin={"html:target/cucumber.html"}
)
public class TestngTestRunner extends AbstractTestNGCucumberTests{

}
