package ModeloDominio;
import java.util.List;
import java.util.Scanner;

public class Cuenta {
    protected String numeroCuenta;
    protected Double saldo;

    public Cuenta(String numeroCuenta, Double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;

    }

    public void aplicarInteres() {
    }

    public Double getSaldo() {
        return saldo;
    }
    //metodo que permita depositar dinero en la cuenta
    Scanner scanner = new Scanner(System.in);
    public void depositar() {
        System.out.println("Ingrese el monto a depositar:");
        Double monto = scanner.nextDouble();
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Monto inválido. El depósito debe ser mayor que cero.");
        }
    }

        //metodo que permita retirar dinero de una lista de cuentas
    public void retirarDeCuentas(List<Cuenta> cuentas) {
        for (Cuenta cuenta : cuentas) {
            System.out.println("Cuenta: " + cuenta.numeroCuenta + " - Saldo actual: " + cuenta.getSaldo());
            System.out.print("Ingrese el monto a retirar: ");
            double montoRetiro = scanner.nextDouble();
            if (cuenta.saldo >= montoRetiro) {
                cuenta.saldo -= montoRetiro;
            } else {
                System.out.println("Saldo insuficiente.");
            }
        }
    }
}
