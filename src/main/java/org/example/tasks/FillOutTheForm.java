package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import ui.SauceDemoPage;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FillOutTheForm implements Task {
    private final String firstname;
    private final String lastname;
    private final String postalcode;

    public FillOutTheForm(String firstname, String lastname, String postalcode){
        this.firstname = firstname;
        this.lastname = lastname;
        this.postalcode = postalcode;

    }



    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstname).into(SauceDemoPage.FIRST_NAME),
                Enter.theValue(lastname).into(SauceDemoPage.LAST_NAME),
                Enter.theValue(postalcode).into(SauceDemoPage.POSTAL_CODE),
                Click.on(SauceDemoPage.CONTINUE_BUTTON)
        );
    }

    public static Task form (String firstname, String lastname, String postalcode) {
        return instrumented(FillOutTheForm.class, firstname, lastname, postalcode);
    }
}
