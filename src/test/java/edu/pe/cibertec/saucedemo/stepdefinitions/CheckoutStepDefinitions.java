package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerificarResumen;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;
//------------------------------------------------------3
public class CheckoutStepDefinitions {

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void sheProceedsToCheckout(String firstName, String lastName, String postalCode) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.SHOPPING_CART_LINK),
                Click.on("#checkout"), 
                CompletarCheckout.conDatos(firstName, lastName, postalCode)
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void sheVerifiesTheOrderSummary(String expectedTotal) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarResumen.totalEs(expectedTotal)
        );
    }

    @And("she completes the order")
    public void sheCompletesTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }

    @Then("she should see the confirmation message {string}")
    public void sheShouldSeeConfirmationMessage(String message) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(CheckoutPage.CONFIRMATION_MESSAGE), equalTo(message))
        );
    }

    @And("the checkout form should remain visible")
    public void checkoutFormShouldRemainVisible() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Visibility.of(CheckoutPage.CHECKOUT_CONTAINER), is(true))
        );
    }
}