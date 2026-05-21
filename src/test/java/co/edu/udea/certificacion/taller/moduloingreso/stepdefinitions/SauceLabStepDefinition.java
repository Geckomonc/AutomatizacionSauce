package co.edu.udea.certificacion.taller.moduloingreso.stepdefinitions;

import co.edu.udea.certificacion.taller.moduloingreso.questions.ValidationThe;
import co.edu.udea.certificacion.taller.moduloingreso.tasks.EnterThe;
import co.edu.udea.certificacion.taller.moduloingreso.tasks.OpenThe;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class SauceLabStepDefinition {

    public final Actor Buyer = Actor.named("John");

    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        Buyer.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("user");
    }
    /*
    @Given("This method is responsible for parameterizing the instantiation of chromedriver")
    public void thisMethodIsResponsibleForParameterizingTheInstantiationOfChromedriver()
    {         OnStage.theActorInTheSpotlight().wasAbleTo(Open.browserOn().thePageNamed("pages.swaglabsUrl"));    }
    */

    @Given("I am in the main page")
    public void iAmInTheMainPage() {
        Buyer.attemptsTo(OpenThe.browser());
    }
    @When("I try to enter with my credentials")
    public void iTryToEnterWithMyCredentials() {
        Buyer.attemptsTo(EnterThe.information());
    }
    @Then("I can see the products")
    public void iCanSeeTheProducts() {
        GivenWhenThen.then(Buyer).should(seeThat(ValidationThe.productsPage()));
    }
}
