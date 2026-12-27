import java.util.Date;

public class SalonPrueba {
    static void main() {
        //Crear salon con 10 clientes como maximo
        Salon salon = new Salon(10, 100);

        //anade 3 clientes
        Cliente c1 = new Cliente("Ana","11111111A");
        Cliente c2 = new Cliente("Gustavo","22222222K");
        Cliente c3 = new Cliente("Carlos","33333333F");

        salon.anyadirCliente(c1);
        salon.anyadirCliente(c2);
        salon.anyadirCliente(c3);

        //Hacer socio a dos clientes, uno premium y otro oro
        salon.setMembresiaCliente("22222222K","Premium");
        salon.setMembresiaCliente("11111111A","Oro");

        //Anadir una visita para cada cliente
        Date hoy = new Date();
        salon.anyadirVisita("11111111A", hoy);
        salon.anyadirVisita("22222222k", hoy);
        salon.anyadirVisita("33333333F", hoy);

        //Mostrar todas las visitas
        salon.getVisitasCliente("11111111A")[0].anyadirImporte(100);
        salon.getVisitasCliente("22222222K")[0].anyadirImporte(100);
        salon.getVisitasCliente("33333333F")[0].anyadirImporte(100);

        salon.mostrarVisitas();
    }
}
