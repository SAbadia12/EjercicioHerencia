public class CuentaAhorros extends Cuenta {

    protected boolean activa;

    public CuentaAhorros(float saldo) {
        super(saldo);
        if (saldo < 10000) {
            activa = false;
        } else {
            activa = true;
        }
    }

    @Override
    public void retirar(float cantidad) {
        if (activa) {
            super.retirar(cantidad);
        }

    }

    @Override
    public void consignar(float cantidad) {

        if (activa) {
            super.consignar(cantidad);
        }
    }

    @Override
    public void extractoMensual() {
        super.extractoMensual();
    }

    public void imprimir() {

    }

}
