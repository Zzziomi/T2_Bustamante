package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {
    public static final Target INPUT_FIRSTNAME = Target.the("nombre").located(By.id("input-firstname"));
    public static final Target INPUT_LASTNAME = Target.the("apellido").located(By.id("input-lastname"));
    public static final Target INPUT_EMAIL = Target.the("correo").located(By.id("input-email"));
    public static final Target INPUT_TELEPHONE = Target.the("telefono").located(By.id("input-telephone"));
    public static final Target INPUT_PASSWORD = Target.the("password").located(By.id("input-password"));
    public static final Target INPUT_CONFIRM = Target.the("confirmar password").located(By.id("input-confirm"));

    public static final Target CHECKBOX_PRIVACY = Target.the("politica privacidad").located(By.name("agree"));
    public static final Target BUTTON_CONTINUE = Target.the("boton continuar").located(By.xpath("//input[@value='Continue']"));
    public static final Target LBL_SUCCESS = Target.the("mensaje exito").located(By.xpath("//h1"));
}