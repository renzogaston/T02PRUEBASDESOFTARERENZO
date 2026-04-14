package edu.pe.cibertec.saucedemo.ui;

public class CarritoPage {

    public static final String CONTADOR_ITEMS_ICONO_CARRITO = ".shopping_cart_badge";
    public static final String ICONO_CARRITO = ".shopping_cart_link";
    public static final String NOMBRE_ITEM_LISTA_CARRITO = ".cart_item .inventory_item_name";
    public static String botonParaAgregarProductoAlCarrito(String nombreProducto) {
        return "[data-test='add-to-cart-" + convertirNombreAFormatoDataTest
                (nombreProducto) + "']";
    }
    public static String botonParaRemoverProductoDelCarrito(String nombreProducto) {
        return "[data-test='remove-" + convertirNombreAFormatoDataTest
                (nombreProducto) + "']";
    }
    public static String itemDelCarritoConNombre(String nombreProducto) {
        return ".cart_item .inventory_item_name:has-text" +
                "(\"" + nombreProducto + "\")";
    }
    private static String convertirNombreAFormatoDataTest(String nombreDelProducto) {
        return nombreDelProducto.toLowerCase()
                .replace(" ", "-");
    }
    private CarritoPage() {
    }
}
