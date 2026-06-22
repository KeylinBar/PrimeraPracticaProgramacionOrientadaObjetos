public abstract class Usuario {
    private String cedula;
    private String correoElectronico;
    private String contrasenia;
    private String nombreCompleto;

    public Usuario(String nombreCompleto, String cedula, String correoElectronico, String contrasenia){
        this.nombreCompleto=nombreCompleto;
        this.cedula=cedula;
        this.correoElectronico=correoElectronico;
        this.contrasenia=contrasenia;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public String getCedula() {
        return cedula;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia){
        this.contrasenia=contrasenia;
    }

    @Override
    public String toString(){
        return nombreCompleto+" - "+correoElectronico;
    }
}
