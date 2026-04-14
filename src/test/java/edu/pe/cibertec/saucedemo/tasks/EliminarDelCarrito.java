package edu.pe.cibertec.saucedemo.tasks;
//-----------------------------------------------------2
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class EliminarDelCarrito {
	public static Performable elProducto(String productName) {
        String id = CarritoPage.formatId(productName);
        return Task.where("{0} elimina '" + productName + "' del carrito",
                Click.on(Target.the("Botón eliminar " + productName)
                        .locatedBy(String.format(CarritoPage.REMOVE_BTN, id)))
        );
    }
}
