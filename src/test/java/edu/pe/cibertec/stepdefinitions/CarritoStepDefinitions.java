package edu.pe.cibertec.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static org.hamcrest.Matchers.containsString;

public class CarritoStepDefinitions {

    private static final Target BTN_ADD_TO_CART = Target.the("botón añadir al carrito")
            .locatedBy("(//button[contains(@onclick, 'cart.add')])[1]");

    private static final Target LBL_CART_TOTAL = Target.the("total del carrito")
            .locatedBy("#cart-total");

    private static final Target BTN_VIEW_CART = Target.the("enlace carrito")
            .locatedBy("//a[@title='Shopping Cart']");

    private static final Target TABLE_CART_ITEMS = Target.the("items del carrito")
            .locatedBy("//div[@id='content']//table");

    @When("the user adds the product {string} to the cart")
    public void agregarAlCarrito(String producto) {
        theActorInTheSpotlight().attemptsTo(
                Enter.theValue(producto).into(By.name("search")).thenHit(Keys.ENTER),
                Click.on(BTN_ADD_TO_CART),
                // CRUCIAL: Esperar a que el carrito cambie de "0 item(s)" a "1 item(s)"
                WaitUntil.the(LBL_CART_TOTAL, containsText("1 item(s)")).forNoMoreThan(5).seconds()
        );
    }

    @Then("the cart should show {string}")
    public void verificarCarrito(String cantidadEsperada) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(LBL_CART_TOTAL), containsString(cantidadEsperada))
        );
    }

    @And("navigates to the cart")
    public void navigatesToCart() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(BTN_VIEW_CART)
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void verifyProductInList(String nombreProducto) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(TABLE_CART_ITEMS), containsString(nombreProducto))
        );
    }
}