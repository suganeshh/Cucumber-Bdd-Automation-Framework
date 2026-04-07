package Runner;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

	features="src/test/resources/features",
	glue="stepDefinitions",
	plugin={"pretty","html:target/Ecommerce-report.html"},
	monochrome = true

	)

	public class Runners  {

	}

