package Runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/cucumber",
        glue = "StepDefinitions",
        tags = "",  // Se pasan por CLI con -Dcucumber.filter.tags
        plugin = {
                "pretty",                                        // Consola
                "html:target/cucumber-reports/index.html",       // Reporte HTML
                "json:target/cucumber-reports/cucumber.json",    // JSON
                "junit:target/cucumber-reports/junit.xml",       // JUnit
                "rerun:target/failed_scenarios.txt"              // Reintentos
        }
)
public class GlobalRunner {
}