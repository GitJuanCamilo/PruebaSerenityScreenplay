package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidarTextoElementoQuestion implements Question<String> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ValidarTextoElementoQuestion.class);

    private final Target elemento;

    public ValidarTextoElementoQuestion(Target elemento) {

        this.elemento = elemento;
    }

    @Override
    public String answeredBy(Actor actor) {
        String textoElemento = Text.of(elemento).viewedBy(actor).asString();
        LOGGER.info("Se valida el texto del elemento: {}", textoElemento);
        return textoElemento;
    }

    public static ValidarTextoElementoQuestion delElemento(Target elemento) {
        return new ValidarTextoElementoQuestion(elemento);
    }
}

