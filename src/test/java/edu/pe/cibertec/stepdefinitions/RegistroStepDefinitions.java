package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.RegistrarseComo;
import edu.pe.cibertec.screenplay.ui.RegistroPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import net.serenitybdd.screenplay.questions.Text;

public class RegistroStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user navigates to the register page")
    public void elUsuarioNavegaAlRegistro() {
        OnStage.theActorCalled("Xiomara").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register")
        );
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void llenaElFormulario(String nom, String ape, String mail, String tel, String pass) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarseComo.conDatos(nom, ape, mail, tel, pass)
        );
    }

    @And("accepts the privacy policy")
    public void aceptaPoliticaPrivacidad() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(RegistroPage.CHECKBOX_PRIVACY)
        );
    }

    @And("clicks on continue")
    public void clicEnContinuar() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(RegistroPage.BUTTON_CONTINUE)
        );
    }

    private static final Target LBL_SUCCESS = Target.the("título de éxito")
            .locatedBy("//div[@id='content']/h1");

    @Then("the registration should be successful with message {string}")
    public void verifyRegistrationSuccess(String message) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(LBL_SUCCESS), containsString(message))
        );
    }
}