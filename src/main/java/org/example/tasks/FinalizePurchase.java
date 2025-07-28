package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import ui.SauceDemoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;


public class FinalizePurchase implements Task {
    public static FinalizePurchase andCheckout () {
        return instrumented(FinalizePurchase.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(SauceDemoPage.FINISH_BUTTON)
        );

    }

}
