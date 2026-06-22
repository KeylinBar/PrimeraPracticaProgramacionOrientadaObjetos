import java.util.ArrayList;
public class Cliente extends Usuario{
    private String sexo;
    private String profesion;
    private String direccion;

    private ArrayList<Cuenta> cuentas;

    public Cliente(String nombre, String cedula, String correo, String pass, String sexo, String profesion, String direccion) {
        super(nombre,cedula,correo,pass);
        this.sexo=sexo;
        this.profesion=profesion;
        this.direccion=direccion;

        cuentas=new ArrayList<>();
    }

    public void agregarCuenta(Cuenta cuenta){
        cuentas.add(cuenta);
    }

    public double saldoConsolidado(){
        double total=0;

        for (Cuenta c: cuentas){
            if (c instanceof CuentaCredito)
                total-=c.getSaldo();
            else
                total+=c.getSaldo();
        }

        return total;
    }
}
