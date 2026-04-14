package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.ProductosPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.SelectFromOptions;

public class OrdenarProductos {

    public static Performable porOpcionDeOrdenamiento(String opcionOrdenamientoVisible) {
        return Task.where("{0} ordena los productos por '" + opcionOrdenamientoVisible + "'",
                SelectFromOptions.byVisibleText(opcionOrdenamientoVisible)
                        .from(Target.the("selector de ordenamiento de productos")
                                .locatedBy(ProductosPage.SELECTOR_ORDENAMIENTO))
        );
    }
    private OrdenarProductos() {

    }
}
