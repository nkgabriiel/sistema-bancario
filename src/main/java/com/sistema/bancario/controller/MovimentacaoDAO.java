package com.sistema.bancario.controller;

import com.sistema.bancario.model.Movimentacao;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MovimentacaoDAO {
    public void registarMovimentacao(Movimentacao mov) {
        String sql = """
                INSERT INTO movimentacao (conta_id, tipo, valor, data_hora, saldo_apos_movimentacao)
                VALUES (?, ?, ?, ?, ?);
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, mov.getContaId());
            stmt.setString(2, mov.getTipo());
            stmt.setDouble(3, mov.getValor());
            stmt.setTimestamp(4, Timestamp.valueOf(mov.getHora()));
            stmt.setDouble(5, mov.getSaldoAposMovimentacao());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    mov.setId(rs.getLong(1));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar movimentação" + e.getMessage());
        }
    }

    public List<Movimentacao> listarMovimentacaoPorConta(Long contaID) {
        List<Movimentacao> listaMovimentacoes = new ArrayList<>();

        String sql = """
                SELECT * FROM movimentacao WHERE conta_id = ? ORDER BY data_hora ASC;
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, contaID);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                listaMovimentacoes.add(new Movimentacao(
                        rs.getLong("conta_id"),
                        rs.getString("tipo"),
                        rs.getDouble("valor"),
                        rs.getDouble("saldo_apos_movimentacao")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar movimentação." + e.getMessage());
        }
        return listaMovimentacoes;
    }
}
