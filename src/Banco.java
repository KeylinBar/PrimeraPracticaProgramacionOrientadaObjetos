import java.util.ArrayList;
public class Banco {
    private Administrador admin;
    private ArrayList<Cliente> clientes;

    public Banco() {
        clientes = new ArrayList<>();
    }

    public void crearAdmin(Administrador a) {
        if (this.admin == null) {
            this.admin = admin;
        }
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void eliminarCliente(String cedula) {

        for (int i = 0; i < clientes.size(); i++) {

            if (clientes.get(i).getCedula().equals(cedula)) {
                clientes.remove(i);
                return;
            }

        }
    }
}