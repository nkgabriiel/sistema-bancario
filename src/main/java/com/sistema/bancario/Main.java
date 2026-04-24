package com.sistema.bancario;

import com.sistema.bancario.controller.ConnectionFactory;
import com.sistema.bancario.view.MenuView;

import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) {
        try {
            ConnectionFactory.getConnection();

            MenuView menu = new MenuView();
            menu.exibirMenu();
        } catch (Exception e) {
            System.err.println("Erro crítico: " + e.getMessage());
        }
    }
}