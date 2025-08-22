package main;

import facade.SistemaEstoqueFacade;
import model.Produto;
import strategy.EstrategiaDeOrdenacao;
import strategy.OrdenacaoPorCategoria;
import strategy.OrdenacaoPorDataDeValidade;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaEstoqueFacade sistema = new SistemaEstoqueFacade();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            exibirMenu();
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Consome a quebra de linha

            switch (opcao) {
                case 1:
                    cadastrarProduto(sistema, scanner);
                    break;
                case 2:
                    removerProduto(sistema, scanner);
                    break;
                case 3:
                    atualizarProduto(sistema, scanner);
                    break;
                case 4:
                    gerarRelatorio(sistema, scanner);
                    break;
                case 5:
                    System.out.println("Saindo do sistema. Até mais!");
                    return; // Encerra a aplicação
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n--- Sistema de Controle de Estoque Doméstico ---");
        System.out.println("1. Cadastrar produto");
        System.out.println("2. Remover produto");
        System.out.println("3. Atualizar produto");
        System.out.println("4. Gerar relatório de produtos");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarProduto(SistemaEstoqueFacade sistema, Scanner scanner) {
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Data de validade (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        try {
            Date dataValidade = new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
            sistema.cadastrarProduto(new Produto(nome, categoria, quantidade, dataValidade));
        } catch (ParseException e) {
            System.out.println("Formato de data inválido. O produto não foi cadastrado.");
        }
    }

    private static void removerProduto(SistemaEstoqueFacade sistema, Scanner scanner) {
        System.out.print("Nome do produto a ser removido: ");
        String nome = scanner.nextLine();
        sistema.removerProduto(nome);
    }

    private static void atualizarProduto(SistemaEstoqueFacade sistema, Scanner scanner) {
        System.out.print("Nome do produto a ser atualizado: ");
        String nome = scanner.nextLine();
        System.out.print("Nova quantidade: ");
        int novaQuantidade = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nova data de validade (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        try {
            Date novaData = new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
            sistema.atualizarProduto(nome, novaQuantidade, novaData);
        } catch (ParseException e) {
            System.out.println("Formato de data inválido. O produto não foi atualizado.");
        }
    }

    private static void gerarRelatorio(SistemaEstoqueFacade sistema, Scanner scanner) {
        System.out.println("--- Opções de Relatório ---");
        System.out.println("1. Ordenar por Categoria");
        System.out.println("2. Ordenar por Data de Validade");
        System.out.print("Escolha uma opção de ordenação: ");

        int opcao = scanner.nextInt();
        EstrategiaDeOrdenacao estrategia;

        switch (opcao) {
            case 1:
                estrategia = new OrdenacaoPorCategoria();
                break;
            case 2:
                estrategia = new OrdenacaoPorDataDeValidade();
                break;
            default:
                System.out.println("Opção de ordenação inválida. Usando ordenação padrão por categoria.");
                estrategia = new OrdenacaoPorCategoria();
        }

        sistema.gerarRelatorio(estrategia);
    }
}