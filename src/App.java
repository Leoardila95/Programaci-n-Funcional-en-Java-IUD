import java.util.ArrayList;
import java.util.List;
import java.util.stream.*;

import ModeloDominio.Cuenta;
import ModeloDominio.Socio;
import java.util.Scanner;


public class App {

    public static void main(String[] args) {

        //Crear una lista de socios y permitir al usuario inscribir nuevos socios
        List<Socio> socios = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número de socios a inscribir: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Consumir la nueva línea

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el nombre del socio " + (i + 1) + ": ");
            String nombre = scanner.nextLine();
            System.out.print("Ingrese la cédula del socio " + (i + 1) + ": ");
            String cedula = scanner.nextLine();
            socios.add(new Socio(nombre, cedula));
        }
        System.out.println("Socios inscritos exitosamente.");

        //metodo que permita inscribir una lista de socios a la cooperativa
        List<String> nombresSocios = socios.stream()
                .map(Socio::getNombre)
                .collect(Collectors.toList());
        System.out.println("Nombres de los socios inscritos: " + nombresSocios);

        // Crear una lista de cuentas
        List<Cuenta> cuentas = new ArrayList<>();

        cuentas.add(new Cuenta("001", 1500.0));
        cuentas.add(new Cuenta("002", 800.0));
        cuentas.add(new Cuenta("003", 2500.0));

        double valorFiltro = 500000.0;
        List<Cuenta> cuentasFiltradas = cuentas.stream()
                .filter(c -> c.getSaldo() > valorFiltro)
                .collect(Collectors.toList());

        System.out.println("Cuentas con saldo mayor a " + valorFiltro + ":");
        cuentasFiltradas.forEach(c ->
                System.out.println("Cuenta: " + c.getNumeroCuenta() + " - Saldo: " + c.getSaldo())
        );

    }

    //reduce
    public static double sumarSaldosReduce(List<Cuenta> cuentas) {
        return cuentas.stream()
                .map(Cuenta::getSaldo)
                .reduce(0.0, Double::sum);
    }

}
