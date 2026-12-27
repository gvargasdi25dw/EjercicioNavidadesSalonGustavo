public class Cliente {
    private String nombre;
    private String dni;
    private boolean socio;
    private String membresia;

    //Constructor 1
    public Cliente(String nombre, String dni, boolean socio, String membresia) {
        this.nombre = nombre;
        this.dni = dni;
        this.socio = socio;
        this.membresia = membresia;
    }

    //Constructor2
    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

}
