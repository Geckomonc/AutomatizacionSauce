package co.edu.udea.certificacion.taller.moduloingreso.interactions;

import co.edu.udea.certificacion.taller.moduloingreso.utils.Wait;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.edu.udea.certificacion.taller.moduloingreso.userinterfaces.SauceLabPageObject.*;

public class AuthenticateThe implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue("standard_user").into(INPUT_USER_TEXT));
        Wait.aLittleBitTime(2000);
        actor.attemptsTo(Enter.theValue("secret_sauce").into(INPUT_PASSWORD_TEXT));
        Wait.aLittleBitTime(2000);
        actor.attemptsTo(Click.on(BUTTON_LOG_IN));
        Wait.aLittleBitTime(2000);
    }

    public static AuthenticateThe buyer(){
        return Tasks.instrumented(AuthenticateThe.class);
    }
}