public class Administrador extends Usuario {

    public Administrador(String nombreCompleto, String cedula, String correoElectronico, String contrasenia) {
        super(nombreCompleto, cedula, correoElectronico, contrasenia);
    }

    public void agregarCliente(Banco banco, Cliente cliente) {
        banco.agregarCliente(cliente);
    }

    public void eliminarCliente(Banco banco, String cedula){
        banco.eliminarCliente(cedula);
    }
}
