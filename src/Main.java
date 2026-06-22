import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {

        System.out.println("=== INICIO ====");

        Banco banco =
                new Banco();

        Administrador admin =
                new Administrador("Keylin", "111","admin@gmail.com","Admin123!");
        banco.crearAdmin(admin);

        System.out.println("Administrador creado");

        Cliente cliente =
                new Cliente("Ana","222","ana@gmail.com","Ana123!!","F","Ingeniera","Alajuela");
        System.out.println("Cliente creado");

        CuentaAhorro ahorro =
                new CuentaAhorro(500,LocalDate.now(),LocalDate.of(2028,1,1),5);
        System.out.println("Saldo inicial: " + ahorro.getSaldo());

        ahorro.pago(100);
        System.out.println("Después del pago:" + ahorro.getSaldo());

        ahorro.generarInteres();
        System.out.println("Después del interés: " + ahorro.getSaldo());

        cliente.agregarCuenta(ahorro);
        System.out.println("Cuenta agregada al cliente");

        System.out.println(cliente.saldoConsolidado());

    }
}