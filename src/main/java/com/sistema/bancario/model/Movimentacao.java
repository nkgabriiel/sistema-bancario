package com.sistema.bancario.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao {
    private Long id;
    private Long contaId;
    private String tipo;
    private double valor;
    private LocalDateTime hora;
    private double saldoAposMovimentacao;


    public Movimentacao() {
    }

    public Movimentacao(Long contaId, String tipo, double valor, double saldoAposMovimentacao) {
        this.contaId = contaId;
        this.tipo = tipo;
        this.valor = valor;
        this.hora = LocalDateTime.now();
        this.saldoAposMovimentacao = saldoAposMovimentacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getContaId() {
        return contaId;
    }

    public void setContaId(Long contaId) {
        this.contaId = contaId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDateTime getHora() {
        return hora;
    }

    public void setHora(LocalDateTime hora) {
        this.hora = hora;
    }

    public double getSaldoAposMovimentacao() {
        return saldoAposMovimentacao;
    }

    public void setSaldoAposMovimentacao(double saldoAposMovimentacao) {
        this.saldoAposMovimentacao = saldoAposMovimentacao;
    }

    @Override
    public String toString() {
        // Formata a data para ficar no padrão brasileiro (ex: 24/04/2026 15:30)
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return String.format("%s - %s: R$ %.2f | Saldo após: R$ %.2f",
                hora.format(formatador),
                tipo,
                valor,
                saldoAposMovimentacao);
    }
}
