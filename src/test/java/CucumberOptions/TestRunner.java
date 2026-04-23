package CucumberOptions;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key =GLUE_PROPERTY_NAME,value="StepDefinitions,Hooks")
@ConfigurationParameter(key="cucumber.plugin",value="pretty,json:target/cucumber-reports.json,html:target/cucumber-reports.html,rerun:target/failed_scenarios.txt")
@ConfigurationParameter(key="cucumber.execution.dry-run",value="false")
@ConfigurationParameter(key="cucumber.filter.tags",value="@smoke")
public class TestRunner {

}
