package exercicio.service;

import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebService;

import exercicio.model.Reserva;

@WebService
public interface IReservaService {

    @WebMethod
    Reserva reservarEquipamento(String nomeProfessor, String equipamento);

    @WebMethod
    List<Reserva> listarReservas();

    @WebMethod
    boolean cancelarReserva(int idReserva);
}