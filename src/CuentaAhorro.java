import java.time.LocalDate;
public class CuentaAhorro extends Cuenta{
    public CuentaAhorro(double saldo, LocalDate emision, LocalDate vencimiento, double interes){
        super(saldo, emision, vencimiento, interes);
        if (saldo<100)
            throw new IllegalArgumentException("Saldo mínimo 100");
    }

    @Override
    public void pago(double monto) {

        if (vencida()) {
            System.out.println("Cuenta vencida");
            return;
        }

        if (saldo - monto >= 100) {
            saldo -= monto;
        }
    }
}
