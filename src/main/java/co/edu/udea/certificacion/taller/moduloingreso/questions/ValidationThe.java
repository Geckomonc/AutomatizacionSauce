package co.edu.udea.certificacion.taller.moduloingreso.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static co.edu.udea.certificacion.taller.moduloingreso.userinterfaces.SauceLabPageObject.TITLE_LOG_IN;

public class ValidationThe implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        String msgFromPage = BrowseTheWeb.as(actor).find(TITLE_LOG_IN).getText();
        if(msgFromPage.contains("Products")){
            return true;
        }
        return false;
    }

    public static ValidationThe productsPage(){
        return new ValidationThe();
    }
}