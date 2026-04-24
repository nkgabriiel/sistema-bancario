package com.sistema.bancario.view;

import com.sistema.bancario.controller.ContaDAO;
import com.sistema.bancario.model.Banco;
import com.sistema.bancario.model.BancoA;
import com.sistema.bancario.model.BancoB;
import com.sistema.bancario.model.Conta;

import java.util.List;
import java.util.Scanner;

public class MenuView {

    private final Scanner scanner = new Scanner(System.in);
    private final ContaDAO contaDAO = new ContaDAO();
    private final BancoA bancoA = new BancoA();
    private final BancoB bancoB = new BancoB();

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n=== BANCO ===");
            System.out.println("1 - Nova conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir (Banco A)");
            System.out.println("5 - Extrato");
            System.out.println("6 - Listar Contas");
            System.out.println("0 - Sair");
            System.out.print(">> ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> depositar();
                case 3 -> sacar();
                case 4 -> transferir();
                case 5 -> extrato();
                case 6 -> listarContas();
                case 0 -> System.out.println("Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void criarConta() {
        System.out.print("CPF: ");
        String cpf = scanner.nextLine().trim();

        System.out.print("Banco (A/B): ");
        String banco = scanner.nextLine().trim().toUpperCase();
        if (!banco.equals("A") && !banco.equals("B")) {
            System.out.println("Banco inválido.");
            return;
        }

        System.out.print("Saldo inicial: R$ ");
        double saldo = Double.parseDouble(scanner.nextLine());

        Conta c = new Conta(cpf, "Banco" + banco, saldo);

        contaDAO.criarConta(c);
        System.out.println("Processo finalizado para o CPF: " + c.getCpf());
    }

    private void depositar() {
        Conta c = selecionarConta("Selecione a conta:");
        if (c == null) return;
        System.out.print("Valor: R$ ");
        getBanco(c).depositar(c, Double.parseDouble(scanner.nextLine()));
    }

    private void sacar() {
        Conta c = selecionarConta("Selecione a conta:");
        if (c == null) return;
        System.out.print("Valor: R$ ");
        getBanco(c).sacar(c,Double.parseDouble(scanner.nextLine()));
    }

    private void transferir() {
        Conta origem = selecionarConta("Conta origem:");
        if (origem == null) return;
        if (!origem.getBanco().equals("BancoA")) {
            System.out.println("Transferência disponível apenas no Banco A.");
            return;
        }

        Conta destino = selecionarConta("Conta destino:");
        if (destino == null) return;

        System.out.print("Valor: R$ ");
        bancoA.transferenciaConta(origem, destino, Double.parseDouble(scanner.nextLine()));
    }

    private void extrato() {
        Conta c = selecionarConta("Selecione a conta:");
        if (c == null) return;
        getBanco(c).extrato(c);
    }

    private void listarContas() {
        System.out.println("\n Lista de Contas Cadastradas");
        List<Conta> contas = contaDAO.listarContas();

        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada no momento.");
            return;
        }

        for (Conta c : contas) {
            System.out.printf("CPF: %s | %s | Saldo: R$ %f%n",
                    c.getCpf(), c.getBanco(), c.getSaldo());
        }
        System.out.println("---------------");
    }


    private Conta selecionarConta(String titulo) {
        List<Conta> contas = contaDAO.listarContas();

        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return null;
        }

        System.out.println("\n" + titulo);
        for (int i = 0; i < contas.size(); i++) {
            Conta c = contas.get(i);
            System.out.printf("  %d - CPF: %s | %s | Saldo: R$ %f%n",
                    i + 1, c.getCpf(), c.getBanco(), c.getSaldo());
        }
        System.out.print(">> ");

        int escolha = Integer.parseInt(scanner.nextLine());
        if (escolha < 1 || escolha > contas.size()) {
            System.out.println("Opção inválida.");
            return null;
        }
        return contas.get(escolha - 1);
    }

    private Banco getBanco(Conta c) {
        return c.getBanco().equals("BancoA") ? bancoA : bancoB;
    }
}