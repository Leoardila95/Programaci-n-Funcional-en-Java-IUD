package GestionCooperativa;
import ModeloDominio.Socio;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Cooperativa {
    private List<Socio> socios = new ArrayList<>();
//metodo que permita inscribir una lista de socios a la cooperativa

    public void inscribirSocios(List<Socio> nuevosSocios) {
        socios.addAll(nuevosSocios);
    }

//metodo que retorne una lista de nombres de socios usando streams
    public List<String> obtenerNombresSocios() {
        return socios.stream()
                     .map(Socio::getNombre)
                     .collect(Collectors.toList());
    }
}