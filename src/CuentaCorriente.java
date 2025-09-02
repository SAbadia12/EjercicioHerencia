public class CuentaCorriente extends Cuenta {
    public CuentaCorriente(float saldo) {
        super(saldo);
    }

    @Override
    public void retirar(float cantidad) {
        super.retirar(cantidad);
    }

    @Override
    public void consignar(float cantidad) {
        super.consignar(cantidad);
    }

    @Override
    public void extractoMensual() {
        super.extractoMensual();
        ;
    }

    public void imprimir() {

    }
}
