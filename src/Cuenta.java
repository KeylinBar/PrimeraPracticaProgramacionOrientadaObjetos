import java.time.LocalDate;
public abstract class Cuenta {
    protected double saldo;
    protected LocalDate fechaEmison;
    protected LocalDate fechaVencimiento;
    protected double porcentajeInteres;

    public Cuenta(double saldo, LocalDate emision, LocalDate vencimiento, double interes){
        this.saldo=saldo;
        fechaEmison=emision;
        fechaVencimiento=vencimiento;
        porcentajeInteres=interes;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean vencida(){
        return !fechaVencimiento.isAfter(LocalDate.now());
    }

    public void generarInteres(){
        saldo+=saldo*porcentajeInteres/100;
    }

    public abstract void pago(double monto);
}
