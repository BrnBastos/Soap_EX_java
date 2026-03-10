package exercicio.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.jws.WebService;

import exercicio.model.Reserva;
import exercicio.service.IReservaService;

@WebService(endpointInterface = "exercicio.service.IReservaService")
public class ReservaService implements IReservaService {

    private List<Reserva> reservas = new ArrayList<>();
    private int contadorId = 1;

    @Override
    public Reserva reservarEquipamento(String nomeProfessor, String equipamento) {
        for (Reserva reserva : reservas) {
            if (reserva.getEquipamento().equalsIgnoreCase(equipamento)) {
                throw new RuntimeException("Equipamento já está reservado.");
            }
        }

        Reserva novaReserva = new Reserva(contadorId, nomeProfessor, equipamento);
        reservas.add(novaReserva);
        contadorId++;

        return novaReserva;
    }

    @Override
    public List<Reserva> listarReservas() {
        return reservas;
    }

    @Override
    public boolean cancelarReserva(int idReserva) {
        Iterator<Reserva> iterator = reservas.iterator();

        while (iterator.hasNext()) {
            Reserva reserva = iterator.next();

            if (reserva.getIdReserva() == idReserva) {
                iterator.remove();
                return true;
            }
        }

        return false;
    }
}
