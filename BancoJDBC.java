/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.bancojdbc.bancojdbc;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
/**
 *
 * @author laboratorio
 */
public class BancoJDBC {

    public static void main(String[] args) {
        

        Connection conexao = Conexao.conectar();

        Scanner entrada = new Scanner(System.in);
        int opcao;

do {

        System.out.println("===== BANCO JDBC =====");

        System.out.println("1 - Inserir empregado");
        System.out.println("2 - Alterar salário");
        System.out.println("3 - Consultar empregados");
        System.out.println("4 - Excluir empregado");
        System.out.println("5 - Sair");

        System.out.print("Escolha uma opção: ");

         opcao = entrada.nextInt();
        
        switch (opcao) {

    case 1:
       entrada.nextLine();

    System.out.print("Digite a matrícula: ");
    int matricula = entrada.nextInt();
    entrada.nextLine();

    System.out.print("Digite o nome: ");
    String nome = entrada.nextLine();

    System.out.print("Digite o telefone: ");
    String telefone = entrada.nextLine();

    System.out.print("Digite o salário: ");
    float salario = entrada.nextFloat();

    String sql = "INSERT INTO Empregado (matricula, nome, telefone, salario) VALUES (?, ?, ?, ?)";

    try {
        PreparedStatement stmt = conexao.prepareStatement(sql);

        stmt.setInt(1, matricula);
        stmt.setString(2, nome);
        stmt.setString(3, telefone);
        stmt.setFloat(4, salario);

        stmt.executeUpdate();

        System.out.println("Empregado cadastrado com sucesso!");

        stmt.close();

    } catch (SQLException e) {
        System.out.println("Erro ao cadastrar empregado: " + e.getMessage());
    }

        break;

    case 2:
      System.out.print("Digite a matrícula do empregado: ");
    int matriculaAlt = entrada.nextInt();

    System.out.print("Digite o novo salário: ");
    float novoSalario = entrada.nextFloat();

    String sqlAlt = "UPDATE Empregado SET salario = ? WHERE matricula = ?";

    try {
        PreparedStatement stmt = conexao.prepareStatement(sqlAlt);

        stmt.setFloat(1, novoSalario);
        stmt.setInt(2, matriculaAlt);

        int linhas = stmt.executeUpdate();

        if (linhas > 0) {
            System.out.println("Salário alterado com sucesso!");
        } else {
            System.out.println("Empregado não encontrado!");
        }

        stmt.close();

    } catch (SQLException e) {
        System.out.println("Erro ao alterar salário: " + e.getMessage());
    }

        break;

    case 3:
       String sqlConsulta = "SELECT * FROM Empregado";

    try {
        PreparedStatement stmt = conexao.prepareStatement(sqlConsulta);

        ResultSet resultado = stmt.executeQuery();

        System.out.println("\n===== LISTA DE EMPREGADOS =====");

        while (resultado.next()) {

            System.out.println("Matrícula: " + resultado.getInt("matricula"));
            System.out.println("Nome: " + resultado.getString("nome"));
            System.out.println("Telefone: " + resultado.getString("telefone"));
            System.out.println("Salário: " + resultado.getFloat("salario"));
            System.out.println("-----------------------------");
        }

        resultado.close();
        stmt.close();

    } catch (SQLException e) {
        System.out.println("Erro na consulta: " + e.getMessage());
    }

        break;

    case 4:
        System.out.print("Digite a matrícula do empregado que deseja excluir: ");
    int matriculaExc = entrada.nextInt();

    String sqlExc = "DELETE FROM Empregado WHERE matricula = ?";

    try {
        PreparedStatement stmt = conexao.prepareStatement(sqlExc);

        stmt.setInt(1, matriculaExc);

        int linhas = stmt.executeUpdate();

        if (linhas > 0) {
            System.out.println("Empregado excluído com sucesso!");
        } else {
            System.out.println("Empregado não encontrado!");
        }

        stmt.close();

    } catch (SQLException e) {
        System.out.println("Erro ao excluir empregado: " + e.getMessage());
    }
        break;

    case 5:
        System.out.println("Saindo do sistema...");
        break;

    default:
        System.out.println("Opção inválida!");
        break;
}

} while (opcao != 5); // Repete o menu
try {
    conexao.close();
    System.out.println("Conexão com o banco encerrada!");
} catch (SQLException e) {
    System.out.println("Erro ao fechar conexão: " + e.getMessage());

    }  
    
}
}
