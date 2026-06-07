package model;

import java.time.LocalDateTime;

public class Reserva {
    private int id;
    private LocalDateTime horarioCorte;
    private Cliente cliente;
    // private Barbeiro barbeiro;
    private String status;

    public Reserva(int id, LocalDateTime horarioCorte, Cliente cliente,String status) {
        this.id = id;
        this.horarioCorte = horarioCorte;
        this.cliente = cliente;
        this.status = "ATIVA";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getHorarioCorte() {
        return horarioCorte;
    }

    public void setHorarioCorte(LocalDateTime horarioCorte) {
        this.horarioCorte = horarioCorte;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reserva [id=" + id + ", horarioCorte=" + horarioCorte + ", cliente=" + cliente + "]";
    }

}
