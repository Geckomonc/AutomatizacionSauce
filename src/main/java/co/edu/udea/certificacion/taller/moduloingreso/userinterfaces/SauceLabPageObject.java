package co.edu.udea.certificacion.taller.moduloingreso.userinterfaces;


import net.serenitybdd.screenplay.targets.Target;
//import net.thucydides.core.annotations.findby.By;
import org.openqa.selenium.By;

public class SauceLabPageObject {
    public static final Target INPUT_USER_TEXT = Target.the("Text user").locatedBy("//*[@name='user-name']");
    public static final Target INPUT_PASSWORD_TEXT = Target.the("Text password").located(By.id("password"));
    public static final Target BUTTON_LOG_IN = Target.the("Button log in").located(By.name("login-button"));
    public static final Target TITLE_LOG_IN = Target.the("Title log in").locatedBy("//*[@id='header_container']/div[2]/span");
}