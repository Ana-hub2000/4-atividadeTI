package dao;

import java.sql.*;

public class DAO {
    protected Connection conexao;

    public DAO() {
        conexao = null;
    }

    public boolean conectar() {

        String serverName = "trabalinhodeti.mysql.database.azure.com";
        String mydatabase = "faculdade";
        int porta = 3306;

        String url = "jdbc:mysql://trabalinhodeti.mysql.database.azure.com:3306/faculdade?useSSL=true&requireSSL=true&serverTimezone=UTC";

String username = "Anadev@trabalinhodeti";
String password = "Senhati123";

        boolean status = false;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexao = DriverManager.getConnection(url, username, password);

            status = (conexao != null);

            System.out.println("Conexão efetuada com MySQL!");

        } catch (ClassNotFoundException e) {

            System.err.println("Driver MySQL não encontrado: " + e.getMessage());

        } catch (SQLException e) {

            System.err.println("Erro de conexão: " + e.getMessage());
        }

        return status;
    }

    public boolean close() {

        boolean status = false;

        try {

            conexao.close();
            status = true;

        } catch (SQLException e) {

            System.err.println(e.getMessage());
        }

        return status;
    }
}