package controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import exception.ReservaException;
import model.Reserva;
import model.Cliente;

public class ReservaController {
    private List<Reserva> reservas = new ArrayList<>();
    private int proximoId;


    public void verificarHorario(){
        //vou fzr dps de ter a parte de barbeiro
    } 

    public void criarReserva(LocalDateTime horarioCorte, Cliente cliente){
        //verificarHorario();
        Reserva r = new Reserva(++proximoId, horarioCorte, cliente, "ATIVA"); //ainda vou add o barbeiro
        reservas.add(r);
    }

    public void cancelarReserva(int id) throws ReservaException{
        Reserva r = buscarPorId(id);
        r.setStatus("CANCELADA");
    }

    public Reserva buscarPorId(int id) throws ReservaException{
        return reservas.stream()
               .filter(r -> r.getId() == id)
               .findFirst()
               .orElseThrow(() -> new ReservaException("Reserva não encontrada"));
    }

    public void atualizarReserva(int id, LocalDateTime horarioCorte) throws ReservaException{
        Reserva r = buscarPorId(id);
        r.setHorarioCorte(horarioCorte);
    }

    public List<Reserva> listarReservas(){
        return reservas;
    }

}
