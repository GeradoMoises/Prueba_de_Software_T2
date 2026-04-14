package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.Target;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;
//-------------------------------------------2
public class CarritoStepDefinitions {
	@And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String expectedCount) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(CarritoPage.CART_BADGE), equalTo(expectedCount))
        );
    }

    @And("the cart should contain {string} and {string}")
    public void theCartShouldContain(String prod1, String prod2) {
  
        OnStage.theActorInTheSpotlight().attemptsTo(
            net.serenitybdd.screenplay.playwright.interactions.Click.on(Target.the("Cart Link").locatedBy(CarritoPage.SHOPPING_CART_LINK))
        );
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.ofEach(CarritoPage.CART_ITEM_NAME), hasItems(prod1, prod2))
        );
    }

    @And("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String productName) {
       
        OnStage.theActorInTheSpotlight().attemptsTo(
            EliminarDelCarrito.elProducto(productName)
        );
    }

    @And("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            net.serenitybdd.screenplay.playwright.interactions.Click.on(Target.the("Shopping Cart Icon").locatedBy(CarritoPage.SHOPPING_CART_LINK))
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.ofEach(CarritoPage.CART_ITEM_NAME), contains(productName))
        );
    }
}