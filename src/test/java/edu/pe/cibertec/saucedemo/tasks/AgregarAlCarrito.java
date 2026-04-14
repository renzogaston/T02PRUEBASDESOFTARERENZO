package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class AgregarAlCarrito {

    public static Performable elProductoLlamado(String nombreProducto) {
        return Task.where("{0} agrega el producto '" + nombreProducto + "' al carrito",
                Click.on(Target.the("boton agregar al carrito del producto " + nombreProducto)
                        .locatedBy(CarritoPage.botonParaAgregarProductoAlCarrito(nombreProducto)))
        );
    }

    private AgregarAlCarrito() {}
}
