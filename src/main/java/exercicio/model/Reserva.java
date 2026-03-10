package exercicio.model;

public class Reserva {

    private int idReserva;
    private String nomeProfessor;
    private String equipamento;

    public Reserva() {
    }

    public Reserva(int idReserva, String nomeProfessor, String equipamento) {
        this.idReserva = idReserva;
        this.nomeProfessor = nomeProfessor;
        this.equipamento = equipamento;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public String getNomeProfessor() {
        return nomeProfessor;
    }

    public void setNomeProfessor(String nomeProfessor) {
        this.nomeProfessor = nomeProfessor;
    }

    public String getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(String equipamento) {
        this.equipamento = equipamento;
    }
}
