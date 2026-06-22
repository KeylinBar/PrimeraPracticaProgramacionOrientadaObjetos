import java.time.LocalDate;
public class CuentaDebito extends Cuenta {
    public CuentaDebito(double saldo, LocalDate e, LocalDate v, double i) {
        super(saldo, e, v, i);
    }

    public void deposito(double m){
        saldo+=m;
    }

    @Override
    public void pago(double m){

        if(vencida())
            return;

        if(saldo>=m)
            saldo-=m;

    }
}