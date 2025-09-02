public class Cuenta {
    protected float saldo;
    protected int numeroConsignaciones = 0;
    protected int numeroRetiros = 0;
    protected final float TASA_ANUAL = 0.1f;
    protected float tasaMensual;
    protected float comisionMensual = 0;

    public Cuenta(float saldo) {
        this.saldo = saldo;
    }

    public void consignar(float cantidad) {
        saldo += cantidad;
        numeroConsignaciones += 1;
    }

    public void retirar(float cantidad) {
        if (cantidad < saldo) {
            saldo -= cantidad;
            numeroRetiros += 1;
        }else{
            System.out.println("Saldo insuficiente");
        }
    }

    public void calcularInteres() {
        tasaMensual = TASA_ANUAL/12;
        float intereseMensual = saldo * tasaMensual;
        saldo += intereseMensual;
    }

    public void extractoMensual() {
        saldo -= comisionMensual;
        calcularInteres();
    }

    public void imprimir(){
        
    }
}
