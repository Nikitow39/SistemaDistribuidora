package Distribuidora;

import Controller.BebidaController;
import Controller.ConsultaBebidaController;
import Service.DistribuidoraMock;
import View.BebidaView;
import View.ConsultaBebidaView;

import java.util.Scanner;

public class TesteAluno1 {

    public static void main(String[] args) {
        // 1. Instancia a Distribuidora falsa (Mock)
        DistribuidoraMock mock = new DistribuidoraMock();

        // 2. Instancia os Controllers injetando o mock via construtor
        BebidaController bebidaController = new BebidaController(mock);
        ConsultaBebidaController consultaController = new ConsultaBebidaController(mock);

        // 3. Instancia as Views injetando os controllers
        BebidaView bebidaView = new BebidaView(bebidaController);
        ConsultaBebidaView consultaView = new ConsultaBebidaView(consultaController);

        // 4. Cria um menu raiz provisório apenas para testar as duas views
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("Iniciando ambiente de testes do ALUNO 1...");

        do {
            System.out.println("\n=== MOCK DE TESTE: ALUNO 1 ===");
            System.out.println("1. Acessar Menu de Cadastro de Bebidas");
            System.out.println("2. Acessar Menu de Consulta de Bebidas");
            System.out.println("0. Sair do Teste");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    // Chama a view do primeiro MVC
                    bebidaView.exibirMenu();
                    break;
                case 2:
                    // Chama a view do segundo MVC
                    consultaView.exibirMenu();
                    break;
                case 0:
                    System.out.println("Encerrando testes...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}