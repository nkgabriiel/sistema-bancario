package com.sistema.bancario.model;

import com.sistema.bancario.controller.ContaDAO;
import com.sistema.bancario.controller.MovimentacaoDAO;

import java.util.List;

public class BancoB implements Banco {
    private static final double limiteMaximo = 500.0;

    private final ContaDAO contaDAO = new ContaDAO();
    private final MovimentacaoDAO movDao = new MovimentacaoDAO();

    @Override
    public void sacar(Conta conta, double valor) {
        if (valor <= 0) {
            System.out.println("Insira um valor de saque válido.");
            return;
        }

        if (valor > conta.getSaldo()) {
            System.out.println("O valor de saque não pode ser maior que o valor possuído na conta.");
            return;
        }

        if (valor > limiteMaximo) {
            System.out.println("Saque impossibilitado pelo limite máximo da conta.");
            return;
        }

        conta.setSaldo(conta.getSaldo() - valor);
        contaDAO.atualizarSaldo(conta);

        Movimentacao mov = new Movimentacao(conta.getId(), "SAQUE", valor, conta.getSaldo());
        movDao.registarMovimentacao(mov);

        System.out.printf("Saque de valor %f realizado. Saldo atual: %f", valor, conta.getSaldo());
    }

    @Override
    public void depositar(Conta conta, double valor) {
        if (valor <= 0) {
            System.out.println("Insira um valor válido para depósito.");
            return;
        }

        if(valor > limiteMaximo) {
            System.out.println("Impossível depositar um valor maior que o limite máximo.");
            return;
        }

        conta.setSaldo(conta.getSaldo() + valor);
        contaDAO.atualizarSaldo(conta);

        Movimentacao mov = new Movimentacao (conta.getId(), "DEPÓSITO", valor, conta.getSaldo());
        movDao.registarMovimentacao(mov);

        System.out.printf("Depósito de %f realizado. Saldo atual: %f", valor, conta.getSaldo());
    }

    @Override
    public void extrato(Conta conta) {
        System.out.println("\n=== EXTRATO BANCO B ===");
        System.out.printf("CPF: %s\n", conta.getCpf());
        System.out.printf("Saldo atual: R$ %.2f\n", conta.getSaldo());
        System.out.println("---------------------------------");

        List<Movimentacao> movs = movDao.listarMovimentacaoPorConta(conta.getId());

        if (movs.isEmpty()) {
            System.out.println(" Nenhuma movimentação encontrada.");
            System.out.println("---------------------------------");
            return;
        }

        for (Movimentacao mov : movs) {
            System.out.printf("> %s - R$ %.2f | Saldo pós: R$ %.2f\n",
                    mov.getTipo(),
                    mov.getValor(),
                    mov.getSaldoAposMovimentacao());
        }
        System.out.println("=================================");
    }
}
