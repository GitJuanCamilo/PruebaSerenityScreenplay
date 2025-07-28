package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import ui.SauceDemoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;


public class AddProductsToCart implements Task {

    private final String product1;
    private final String product2;

    public AddProductsToCart(String product1, String product2){
        this.product1 = product1;
        this.product2 = product2;
    }

    public static AddProductsToCart conProductos(String product1, String product2) {
        return instrumented(AddProductsToCart.class, product1, product2);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        Target target1 = mapearProducto(product1);
        Target target2 = mapearProducto(product2);

        actor.attemptsTo(
                Click.on(target1),
                Click.on(target2),
                Click.on(SauceDemoPage.SHOPPING_CART),
                Click.on(SauceDemoPage.CHECKOUT_BUTTON)
        );

    }

    private Target mapearProducto(String nombreProducto) {
        switch (nombreProducto.toLowerCase()) {
            case "morral":
                return SauceDemoPage.ADD_TO_CART;
            case "camiseta":
                return SauceDemoPage.ADD_T_SHIRT;
            default:
                throw new IllegalArgumentException("Producto no reconocido: " + nombreProducto);
        }
    }
}
