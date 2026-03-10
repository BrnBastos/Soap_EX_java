package exercicio.publisher;

import javax.xml.ws.Endpoint;
import exercicio.service.ReservaService;

public class PublicadorReserva {

    public static void main(String[] args) {
        Endpoint.publish(
                "http://localhost:8081/reserva",
                new ReservaService()
        );

        System.out.println("Web Service de Reserva publicado com sucesso!");
        System.out.println("Acesse o WSDL em: http://localhost:8081/reserva?wsdl");
    }
}