package view;

import java.time.LocalDate;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

import controller.ClienteController;
import exception.ClienteException;
import model.Cliente;

public class ClienteView {
    private ClienteController clienteController;
    Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {
        int menu;
        do {

            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Buscar Clientes");
            System.out.println("4 - Atualizar Clientes");
            System.out.println("5 - Remover Cliente");
            System.out.println("0 - Sair");
            menu = Integer.parseInt(scanner.nextLine());

            switch (menu) {
                case 1:
                    System.out.println("Digite o seu nome: ");
                    String nome = scanner.nextLine();

                    System.out.println("Digite seu CPF: ");
                    String cpf = scanner.nextLine();

                    System.out.println("Digite sua data de nascimento: ");
                    String data = scanner.nextLine();
                    LocalDate dtaNasc = LocalDate.parse(data, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    System.out.println("Digite seu telefone: ");
                    String telefone = scanner.nextLine();
                    clienteController.cadastrarCliente(nome, cpf, dtaNasc, telefone);

                    System.out.println("Cliente Adicionado");
                    break;

                case 2:
                    for (Cliente c : clienteController.listarClientes()) {
                        System.out.println(c);
                    }
                    break;

                case 3:
                    System.out.println("Digite o ID do cliente que deseja buscar: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    try {
                        Cliente c = clienteController.buscarPorId(id);
                        System.out.println(c);
                    } catch (ClienteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Digite o ID do cliente que deseja atualizar: ");
                    id = Integer.parseInt(scanner.nextLine());

                    System.out.println("Digite o nome: ");
                    nome = scanner.nextLine();

                    System.out.println("Digite o telefone: ");
                    telefone = scanner.nextLine();

                    try {
                        clienteController.atualizarCliente(id, nome, telefone);
                    } catch (ClienteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Digite o ID do cliente que deseja remover: ");
                    id = Integer.parseInt(scanner.nextLine());

                    try {
                        clienteController.removerCliente(id);
                    } catch (ClienteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                default:

                    break;
            }
        } while (menu != 0);
    }
}
