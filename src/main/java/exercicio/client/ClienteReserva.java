package exercicio.client;

import java.net.URL;
import java.util.List;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;

import exercicio.model.Reserva;
import exercicio.service.IReservaService;

public class ClienteReserva {

    public static void main(String[] args) throws Exception {

        URL url = new URL("http://localhost:8081/reserva?wsdl");

        QName qname = new QName(
                "http://service.exercicio/",
                "ReservaServiceService"
        );

        Service service = Service.create(url, qname);

        IReservaService reservaService = service.getPort(IReservaService.class);

        Reserva reserva1 = reservaService.reservarEquipamento("Professor Bruno", "Projetor");
        System.out.println("Reserva criada:");
        System.out.println("ID: " + reserva1.getIdReserva());
        System.out.println("Professor: " + reserva1.getNomeProfessor());
        System.out.println("Equipamento: " + reserva1.getEquipamento());

        System.out.println("\nLista de reservas:");
        List<Reserva> reservas = reservaService.listarReservas();

        for (Reserva reserva : reservas) {
            System.out.println("-------------------");
            System.out.println("ID: " + reserva.getIdReserva());
            System.out.println("Professor: " + reserva.getNomeProfessor());
            System.out.println("Equipamento: " + reserva.getEquipamento());
        }

        boolean cancelada = reservaService.cancelarReserva(reserva1.getIdReserva());
        System.out.println("\nReserva cancelada? " + cancelada);

        System.out.println("\nLista de reservas após cancelamento:");
        reservas = reservaService.listarReservas();

        for (Reserva reserva : reservas) {
            System.out.println("-------------------");
            System.out.println("ID: " + reserva.getIdReserva());
            System.out.println("Professor: " + reserva.getNomeProfessor());
            System.out.println("Equipamento: " + reserva.getEquipamento());
        }
    }
}
