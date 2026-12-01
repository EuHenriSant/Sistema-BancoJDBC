/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bancojdbc.bancojdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author laboratorio
 */
public class Conexao {
    public static Connection conectar() {

        Connection conexao = null;

        try {
            String url = "jdbc:mysql://localhost:3306/BancoJDBC";
            String usuario = "root";
            String senha = "";

            conexao = DriverManager.getConnection(
                url, usuario, senha
            );

            System.out.println("Conectado ao MySQL!");

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        return conexao;
    }

}
