import java.time.LocalDate;
public class CuentaCredito extends Cuenta{
    private double limiteCredito;
    private String tipo;

    public CuentaCredito(double limite, String tipo, LocalDate e, LocalDate v, double interes){

        super(0, e, v, interes);
        limiteCredito=limite;
        this.tipo=tipo;
    }

    public void abono(double monto){
        saldo-=monto;
        if (saldo<0)
            saldo=0;
    }

    @Override
    public void pago(double monto){
        if (vencida())
            return;
        if (saldo+monto<=limiteCredito)
            saldo+=monto;
    }
}
