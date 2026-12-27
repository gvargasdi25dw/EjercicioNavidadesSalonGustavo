import java.util.Date;

public class Visita {
    private Cliente cliente;
    private Date fecha;
    private double importe;

    //Constructor
    public Visita(Cliente cliente, Date fecha) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.importe = 0.0;
    }

    //AnyadirImporte
    public void anyadirImporte(double importe){
        this.importe = importe - (importe * cliente.getDescuento());
    }

    //Getters
    public Cliente getCliente(){
        return cliente;
    }
    public Date getFecha() {
        return fecha;
    }
    public double getImporte() {
        return importe;
    }

    //toString
    @Override
    public String toString(){
        return this.fecha + ", " + cliente.toString() + " , Importe: " + this.importe + " €";
    }
}
