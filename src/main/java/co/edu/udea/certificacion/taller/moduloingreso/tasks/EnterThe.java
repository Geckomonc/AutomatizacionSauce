package co.edu.udea.certificacion.taller.moduloingreso.tasks;

import co.edu.udea.certificacion.taller.moduloingreso.interactions.AuthenticateThe;
import co.edu.udea.certificacion.taller.moduloingreso.models.User;
import co.edu.udea.certificacion.taller.moduloingreso.utils.Wait;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class EnterThe implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(AuthenticateThe.buyer());
    }

    public static EnterThe information(){
        return Tasks.instrumented(EnterThe.class);
    }
}
