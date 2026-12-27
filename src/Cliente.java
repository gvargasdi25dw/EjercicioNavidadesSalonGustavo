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
        this.socio = false;
        this.membresia = "";
    }

    //Getter y setters
    public String getNombre() {
        return this.nombre;
    }

    public String getDni() {
        return this.dni;
    }

    public boolean esSocio() {
        return this.socio;
    }

    public String getMembresia() {
        return this.membresia;
    }

    public void setSocio(boolean socio){
        this.socio = socio;
    }

    public void setMembresia(String membresia) {
        this.membresia = membresia;
    }

    //funcion descuento
    public double getDescuento(){
        if (!this.socio){
            return 0;
        }
        if ("Premium".equalsIgnoreCase(membresia)){
            return 0.20;
        } else if ("Oro".equalsIgnoreCase(membresia)) {
            return 0.15;
        } else if ("Platino".equalsIgnoreCase(membresia)) {
            return 0.10;
        }
        return 0;
    }

    @Override
    public String toString(){
        if (socio){
            return "Nombre: " + this.nombre + " Dni: " + this.dni + " Tipo de membresia: " + this.membresia;
        }
        return "Nombre: " + this.nombre + " Dni: " + this.dni +  " -No es socio";
    }
}
