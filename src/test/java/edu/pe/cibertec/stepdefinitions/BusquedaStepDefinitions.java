package edu.pe.cibertec.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.questions.Text;
import org.openqa.selenium.Keys;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class BusquedaStepDefinitions {

    private static final Target TXT_SEARCH = Target.the("buscador").locatedBy("//input[@name='search']");

    private static final Target LBL_PRODUCT = Target.the("nombre producto").locatedBy("//div[@class='product-thumb']//h4/a");

    private static final Target LBL_MESSAGE_NOT_FOUND = Target.the("mensaje de no resultados")
            .locatedBy("//div[@id='content']/p[not(label)]");

    @Given("the user is on the OpenCart home page")
    public void onHomePage() {
        theActorCalled("Xiomara").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/")
        );
    }

    @When("the user searches for the product {string}")
    public void searchesFor(String producto) {
        theActorInTheSpotlight().attemptsTo(
                Enter.theValue(producto).into(TXT_SEARCH).thenHit(Keys.ENTER)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void verifyProductResult(String expectedName) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(LBL_PRODUCT), containsString(expectedName))
        );
    }

    @Then("the user should see the message {string}")
    public void verifyNoProductMessage(String expectedMessage) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(LBL_MESSAGE_NOT_FOUND), containsString(expectedMessage))
        );
    }
}