package com.sistema.bancario.model;

public interface Banco {

    public void sacar(Conta conta, double valor);

    public void depositar(Conta conta, double valor);

    public void extrato(Conta conta);

}
