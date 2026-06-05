package View;

import Controller.BebidaController;
import Model.Bebida;
import java.util.List;
import java.util.Scanner;

public class BebidaView {
    private BebidaController controller;
    private Scanner scanner;

    public BebidaView(BebidaController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao = 0;
        do {
            System.out.println("\n--- MENU CADASTRO DE BEBIDAS ---");
            System.out.println("1. Cadastrar Cerveja");
            System.out.println("2. Cadastrar Refrigerante");
            System.out.println("3. Listar todas as Bebidas");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    cadastrarCerveja();
                    break;
                case 2:
                    cadastrarRefrigerante();
                    break;
                case 3:
                    listarBebidas();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarCerveja() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        System.out.print("Teor Alcoólico (%): ");
        double teor = scanner.nextDouble();
        scanner.nextLine(); // Limpar o buffer
        System.out.print("Tipo da Cerveja (Ex: IPA, Pilsen): ");
        String tipo = scanner.nextLine();

        controller.cadastrarCerveja(codigo, nome, preco, teor, tipo);
        System.out.println("Cerveja cadastrada com sucesso!");
    }

    private void cadastrarRefrigerante() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine(); // Limpar o buffer
        System.out.print("Contém açúcar? (S/N): ");
        boolean acucar = scanner.nextLine().equalsIgnoreCase("S");
        System.out.print("Sabor: ");
        String sabor = scanner.nextLine();

        controller.cadastrarRefrigerante(codigo, nome, preco, acucar, sabor);
        System.out.println("Refrigerante cadastrado com sucesso!");
    }

    private void listarBebidas() {
        List<Bebida> bebidas = controller.obterTodasBebidas();
        if (bebidas.isEmpty()) {
            System.out.println("Nenhuma bebida cadastrada.");
        } else {
            System.out.println("\n--- LISTA DE BEBIDAS ---");
            for (Bebida b : bebidas) {
                System.out.println(b.getDescricaoBebida());
            }
        }
    }
}