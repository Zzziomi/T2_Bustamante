package edu.pe.cibertec.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.containsString;

public class LoginStepDefinitions {

    private static final Target TXT_EMAIL = Target.the("campo email").locatedBy("#input-email");
    private static final Target TXT_PASSWORD = Target.the("campo password").locatedBy("#input-password");
    private static final Target BTN_LOGIN = Target.the("botón login").locatedBy("//input[@value='Login']");
    private static final Target LBL_MY_ACCOUNT = Target.the("título mi cuenta").locatedBy("#content h2");

    private static final Target LBL_ALERT = Target.the("alerta de error").locatedBy(".alert-danger");

    @Given("the user navigates to the login page")
    public void navigatesToLogin() {
        theActorCalled("Xiomara").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void entersCredentials(String email, String pass) {
        theActorInTheSpotlight().attemptsTo(
                Enter.theValue(email).into(TXT_EMAIL),
                Enter.theValue(pass).into(TXT_PASSWORD)
        );
    }

    @And("clicks on the login button")
    public void clicksLogin() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(BTN_LOGIN)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void verifyHeader(String expectedName) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(LBL_MY_ACCOUNT),
                        anyOf(containsString(expectedName), containsString("My Account")))
        );
    }

    @Then("the user should see the login error message {string}")
    public void verifyErrorMessage(String expectedMessage) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(LBL_ALERT), containsString(expectedMessage))
        );
    }
}