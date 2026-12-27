import java.util.Date;

public class Salon {
    private Cliente[] clientes;
    private Visita[] visitas;
    private int numClientes;
    private int numVisitas;

    public Salon(int maxNumClientes, int maxNumVisitas) {
        this.clientes = new Cliente[maxNumClientes];
        this.visitas = new Visita[maxNumVisitas];
        this.numClientes = 0;
        this.numVisitas = 0;
    }

    public Cliente getCliente(String dni){
        for (int i = 0; i < this.numClientes; i++) {
            if (this.clientes[i].getDni().equalsIgnoreCase(dni)){
                return clientes[i];
            }
        }
        return null;
    }

    //Metodo anyadirCliente para anadir el cliente al salon.
    public void anyadirCliente(Cliente c){
        if (this.numClientes < this.clientes.length){
            this.clientes[this.numClientes++] = c;
        }
    }

    //Metodo bajaCliente para dar de baja a un socio.
    public void bajaCliente(String dni){
        Cliente c = getCliente(dni);
        if (c != null){
            c.setSocio(false);
            c.setMembresia("");
        }
    }

    //Metodo setMebresiaCliente, para cambiar el tipo de membresia
    public void setMembresiaCliente(String dni, String membresia){
        Cliente c = getCliente(dni);
        if (c != null){
            c.setSocio(true);
            c.setMembresia(membresia);
        }
    }

    //Metodo anyadirVisita, para anadir una visita al salon.
    public void anyadirVisita(String dni, Date fecha){
        Cliente c = getCliente(dni);
        if (c != null && this.numVisitas < this.visitas.length){
            this.visitas[this.numVisitas++] = new Visita(c, fecha);
        }
    }

    public Visita[] getVisitasCliente(String dni){
        int cont = 0;
        for (int i = 0; i < this.numVisitas; i++) {
            if (this.visitas[i].getCliente().getDni().equals(dni)) {
                cont++;
            }
        }
        Visita[] resultado = new Visita[cont];
        int j = 0;
        for (int i = 0; i < this.numVisitas; i++) {
            if (this.visitas[i].getCliente().getDni().equals(dni)){
                resultado[j++] = this.visitas[i];
            }
        }
        return resultado;
    }

    public void mostrarClientes(){
        for (int i = 0; i < this.numClientes; i++) {
            System.out.println(this.clientes[i]);
        }
    }

    public void mostrarVisitas(){
        for (int i = 0; i < this.numVisitas; i++) {
            System.out.println(this.visitas[i]);
        }
    }
}
