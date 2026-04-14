package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.ProductosPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class VerificarDetalle {

    public static Performable abriendoElProductoLlamado(String nombreProducto) {
        return Task.where("{0} abre el detalle del producto '" + nombreProducto + "'",
                Click.on(Target.the("enlace del producto " + nombreProducto)
                        .locatedBy(ProductosPage.enlaceDelProductoConNombre(nombreProducto)))
        );
    }
    private VerificarDetalle() {
    }
}
