/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.DAO;
import java.sql.*;
/**
 *
 * @author iurif
 */
public class ConexaoDAO {
    public static Connection con = null;
    
    public ConexaoDAO(){
        
    }
    
    public static Connection ConnectDBRels(){
        ConnectBD();
        return con;
    }
    public static void ConnectBD(){
        try{
            String dsn = "prova_2"; // Nome igual do projeto do BD;
            String user = "postgres"; // nome do usuário para se conectar;
            String senha = "postdba"; //  Senha para logar;

            String url = "jdbc:postgresql://localhost:5432/" + dsn;

            // Criando a conexão
            con = DriverManager.getConnection(url, user, senha);

            // Desativando auto commit
            con.setAutoCommit(false);

            if(con != null){
                System.out.println("Conexão aberta com sucesso!");
            }

        }catch (SQLException e){
            System.out.println("Problema ao abrir a base de dados! " + e.getMessage());
        }
        
            }
    public static void CloseBD(){ // Fecha o banco de dados, emitindo uma mensagem no console;
        try{
            con.close();
        }catch (Exception e){
            System.out.println("Problema com a base de dados!!" + e.getMessage());
        }
    }
}
