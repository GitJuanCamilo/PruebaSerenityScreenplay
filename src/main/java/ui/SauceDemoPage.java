package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SauceDemoPage {
//pagina login
    public static final Target USERNAME = Target.the("username").located(By.id("user-name"));
    public static final Target PASSWORD = Target.the("password").located(By.id("password"));
    public static final Target LOGIN_BUTTON = Target.the("login button").located(By.id("login-button"));
//pagina agregar articulos
    public static final Target ADD_TO_CART = Target.the("Add to cart").located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target ADD_T_SHIRT = Target.the("Add t shirt ").located(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
    public static final Target SHOPPING_CART = Target.the("Shopping cart").located(By.className("shopping_cart_link"));
//dar clic en el bonton del carro de compras
    public static final Target CHECKOUT_BUTTON = Target.the("Checkout button").located(By.id("checkout"));
//diligenciar el formulario de compra
    public static final Target FIRST_NAME = Target.the("First name").located(By.id("first-name"));
    public static final Target LAST_NAME = Target.the("Last name").located(By.id("last-name"));
    public static final Target POSTAL_CODE = Target.the("Postal code").located(By.id("postal-code"));
    public static final Target CONTINUE_BUTTON = Target.the("Continue button").located(By.id("continue"));
//dar clic en el boton finalizar
    public static final Target FINISH_BUTTON = Target.the("Finish").located(By.id("finish"));
//mensaje de confirmacion
    public static final Target CONFIRMATION = Target.the("Texto de Confirmaciòn")
            .locatedBy("//*[@id=\"checkout_complete_container\"]/h2");

}
