package com.sistema.bancario.controller;

import com.sistema.bancario.model.Conta;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class ContaDAO {
    public void criarConta(Conta conta) {
        String sql = """
                INSERT IGNORE INTO conta (cpf, banco, saldo)
                VALUES (?, ?, ?);
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, conta.getCpf());
            stmt.setString(2, conta.getBanco());
            stmt.setDouble(3, conta.getSaldo());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    conta.setId(rs.getLong(1));
                }
            }
            System.out.println("Conta criada com sucesso!");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar conta" + e.getMessage());
        }
    }

    public List<Conta> listarContas() {
        List<Conta> contas = new ArrayList<>();

        String sql = """
                        SELECT * FROM conta;
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Conta conta = new Conta(
                        rs.getString("cpf"),
                        rs.getString("banco"),
                        rs.getDouble("saldo")
                );

                conta.setId(rs.getLong("id"));
                contas.add(conta);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar contas" + e.getMessage());
        }

        return contas;
    }

    public void atualizarSaldo(Conta conta) {
        String sql = """
                UPDATE conta SET saldo = ? WHERE id = ?;
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, conta.getSaldo());
            stmt.setLong(2, conta.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar saldo." + e.getMessage());
        }
    }

    public void deletarConta(Long id) {
        String sql = """
                DELETE FROM conta WHERE id = ?;
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
            System.out.println("Conta deletada com sucesso.");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar conta." + e.getMessage());
        }
    }

}

