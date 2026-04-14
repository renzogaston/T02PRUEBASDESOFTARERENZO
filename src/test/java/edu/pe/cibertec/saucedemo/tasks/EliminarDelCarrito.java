package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class EliminarDelCarrito {

    public static Performable elProductoLlamado(String nombreProducto) {
        return Task.where("{0} elimina el producto '" + nombreProducto + "' del carrito",
                Click.on(Target.the("boton remover del carrito del producto " + nombreProducto)
                        .locatedBy(CarritoPage.botonParaRemoverProductoDelCarrito(nombreProducto)))
        );
    }

    private EliminarDelCarrito() {

    }
}
