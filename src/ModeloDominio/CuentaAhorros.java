
package ModeloDominio;

public class CuentaAhorros extends Cuenta {
    private Double interesAsociado;

    public CuentaAhorros(String numeroCuenta, Double saldo) {
        super(numeroCuenta, saldo);
    }

    @Override
    public void aplicarInteres() {
        if (interesAsociado != null && saldo != null) {
            saldo += saldo * interesAsociado;
        }
    }

}
