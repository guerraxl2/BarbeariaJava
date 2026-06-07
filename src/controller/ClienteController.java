package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import exception.ClienteException;
import model.Cliente;

public class ClienteController {
    private List<Cliente> clientes = new ArrayList<>();
    private int proximoId;

    public void cadastrarCliente(String nome, String cpf,LocalDate dtaNasc, String telefone){
        Cliente c = new Cliente(++proximoId, nome, cpf, dtaNasc, telefone);
        clientes.add(c);
    }

    public List<Cliente> listarClientes(){
        return clientes;
    }

    public Cliente buscarPorId(int id) throws ClienteException{
        return clientes.stream()
               .filter(c -> c.getId() == id)
               .findFirst()
               .orElseThrow(() -> new ClienteException("Cliente não encontrado"));
    }

    public void removerCliente(int id) throws ClienteException{
        Cliente c = buscarPorId(id);
        clientes.remove(c);
    }

    public void atualizarCliente(int id, String nome, String telefone) throws ClienteException{
        Cliente c = buscarPorId(id);
        c.setNome(nome);
        c.setTelefone(telefone);
    }

    
}
