package ModeloDominio;

import java.util.ArrayList;
import java.util.List;


public class Socio {
    private String nombre;
    private String cedula;
    private ArrayList <Cuenta> cuenta;

    public Socio(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cuenta = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }
}