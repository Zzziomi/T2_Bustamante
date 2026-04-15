package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.RegistroPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarseComo implements Task {

    private final String nombre;
    private final String apellido;
    private final String correo;
    private final String telf;
    private final String pass;

    public RegistrarseComo(String nombre, String apellido, String correo, String telf, String pass) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telf = telf;
        this.pass = pass;
    }

    public static RegistrarseComo conDatos(String nombre, String apellido, String correo, String telf, String pass) {
        return instrumented(RegistrarseComo.class, nombre, apellido, correo, telf, pass);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(RegistroPage.INPUT_FIRSTNAME),
                Enter.theValue(apellido).into(RegistroPage.INPUT_LASTNAME),
                Enter.theValue(correo).into(RegistroPage.INPUT_EMAIL),
                Enter.theValue(telf).into(RegistroPage.INPUT_TELEPHONE),
                Enter.theValue(pass).into(RegistroPage.INPUT_PASSWORD),
                Enter.theValue(pass).into(RegistroPage.INPUT_CONFIRM)
        );
    }
}