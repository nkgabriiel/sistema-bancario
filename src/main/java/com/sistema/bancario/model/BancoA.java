package com.sistema.bancario.model;

import com.sistema.bancario.controller.ContaDAO;
import com.sistema.bancario.controller.MovimentacaoDAO;

import java.util.List;

public class BancoA implements Banco {

    private final ContaDAO contaDao = new ContaDAO();
    private final MovimentacaoDAO movDao = new MovimentacaoDAO();

    @Override
    public void sacar(Conta conta, double valor) {
        if (valor > conta.getSaldo()) {
            System.err.println("Impossível sacar um valor maior que o da conta.");
            return;
        }

        if (valor <= 0) {
            System.err.println("Impossível sacar um valor zerado ou negativo.");
            return;
        }

        conta.setSaldo(conta.getSaldo() - valor);
        contaDao.atualizarSaldo(conta);

        Movimentacao mov = new Movimentacao(conta.getId(), "SAQUE", valor, conta.getSaldo());
        movDao.registarMovimentacao(mov);

        System.out.printf("Saque de %f realizado. Saldo restante: %f", valor, conta.getSaldo());
    }

    @Override
    public void depositar(Conta conta, double valor) {
        if (valor <= 0) {
            System.err.println("Digite um valor válido para depositar.");
            return;
        }

        conta.setSaldo(conta.getSaldo() + valor);
        contaDao.atualizarSaldo(conta);

        Movimentacao mov = new Movimentacao(conta.getId(), "DEPOSITO", valor, conta.getSaldo());
        movDao.registarMovimentacao(mov);

        System.out.printf("Depósito de %f realizado. Valor atual: %f", valor, conta.getSaldo());
    }

    @Override
    public void extrato(Conta conta) {
        System.out.println("Extrato Banco A");
        System.out.println("CPF: " + conta.getCpf());
        System.out.println("Saldo atual: " + conta.getSaldo());
        List<Movimentacao> movs = movDao.listarMovimentacaoPorConta(conta.getId());

        if (movs.isEmpty()) {
            System.out.println("Nenhuma movimentação encontrada.");
            return;
        }

        for (Movimentacao mov : movs) {
            System.out.println(mov);
        }
    }

    public void transferenciaConta(Conta contaOrigem, Conta contaDestino, double valor) {
        if (valor <= 0) {
            System.err.println("Impossível transferir valor inválido.");
            return;
        }

        if (valor > contaOrigem.getSaldo()) {
            System.err.println("Impossível transferir valor maior que o possuído na conta.");
            return;
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo() - valor);
        contaDao.atualizarSaldo(contaOrigem);
        Movimentacao saida = new Movimentacao(contaOrigem.getId(), "TRANSFERENCIA_SAIDA", valor, contaOrigem.getSaldo());
        movDao.registarMovimentacao(saida);

        contaDestino.setSaldo(contaDestino.getSaldo() + valor);
        contaDao.atualizarSaldo(contaDestino);
        Movimentacao entrada = new Movimentacao(contaDestino.getId(), "TRANSFERENCIA_ENTRADA", valor, contaDestino.getSaldo());
        movDao.registarMovimentacao(entrada);

        System.out.printf("Transferência de %f realizada.\n", valor);
        System.out.printf("Conta origem: (CPF: %s): saldo: %f\n", contaOrigem.getCpf(), contaOrigem.getSaldo());
        System.out.printf("Conta Destino (CPF: %s): saldo  %f\n", contaDestino.getCpf(), contaDestino.getSaldo());

    }
}
