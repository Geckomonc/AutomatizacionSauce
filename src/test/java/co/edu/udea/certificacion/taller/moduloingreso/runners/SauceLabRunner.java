package co.edu.udea.certificacion.taller.moduloingreso.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/log_in_user.feature",
        glue = "co.edu.udea.certificacion.taller.moduloingreso.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class SauceLabRunner {}