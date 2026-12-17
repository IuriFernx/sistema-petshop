/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.DAO;

/**
 *
 * @author iurif
 */import java.sql.*;
import br.com.prova_1.dto.ProdutoDTO;
public class ProdutoDAO {
    
    public ProdutoDAO(){   
}
     private ResultSet rs = null;
     private Statement stmt = null;
     
    public boolean InsereProduto(ProdutoDTO produtoDTO){
        try{
            ConexaoDAO.ConnectBD();
            
            stmt = ConexaoDAO.con.createStatement();
            
            String comando = "INSERT INTO produto "
                + "(nome_produto, codigo, descricao, preco) VALUES ("
                + "'" + produtoDTO.getNome() + "', "
                + "'" + produtoDTO.getCodigo() + "', "
                + "'" + produtoDTO.getDescricao() + "', "
                + produtoDTO.getPreco() + ")";
            
            // Executa o comando SQL no banco de dados;
          stmt.execute(comando);
          
          ConexaoDAO.con.commit(); // Da um comit no banco de dados
          
          
          stmt.close(); // Fecha o statement;
          return true;
      } 
      catch(Exception e){
        System.out.println("ERRO: " + e.getMessage());
    return false;
}
      finally{
          ConexaoDAO.CloseBD();
      }
            
        } // Fecha insereServico;
    
    public boolean alterarProduto(ProdutoDTO produtoDTO){
        
        try{
            ConexaoDAO.ConnectBD();
            stmt = ConexaoDAO.con.createStatement();
            
            String comando = "UPDATE produto SET "
            + "nome_produto = '" + produtoDTO.getNome() + "', "
            + "codigo = '" + produtoDTO.getCodigo() + "', "
            + "descricao = '" + produtoDTO.getDescricao() + "', "
            + "preco = " + produtoDTO.getPreco() + " "
            + "WHERE id_produto = " + produtoDTO.getId_produto();
            
                    stmt.execute(comando.toUpperCase()); // Executa comando no banco de dados;
                    ConexaoDAO.con.commit(); // Da um comit;
                    stmt.close(); // fecha stmt
                    
                    return true;
                    
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                        return false;
                        
                    }finally{
            ConexaoDAO.CloseBD(); // Idependente de erros na exucução o banco de dados é fechado;
        }
    } // Fecha alterarServico();
    
    public boolean excluirproduto(ProdutoDTO produtoDTO) {
    try {
        ConexaoDAO.ConnectBD();
        stmt = ConexaoDAO.con.createStatement();

        String comando = "DELETE FROM produto WHERE id_produto = "
                + produtoDTO.getId_produto();

        stmt.execute(comando); // Executa o comando no banco de dados;
        ConexaoDAO.con.commit(); // Da um commit no banco;

        return true; 

    } catch (Exception e) {
        System.out.println(e.getMessage());
        return false;
    }finally {
        ConexaoDAO.CloseBD(); // Fecha o banco de dados
    }
 } // Fecha escluirServiços();
    
   public ResultSet consultarProduto(ProdutoDTO produtoDTO, int opcao) {
    try {
        ConexaoDAO.ConnectBD();
        stmt = ConexaoDAO.con.createStatement();

        String comando = "";

        switch (opcao) {

            // Consultar por nome
            case 1:
                comando = "SELECT * " +
                           "FROM produto " +
                           "WHERE nome_produto ILIKE '" 
                           + produtoDTO.getNome() + "%'";
                break;

            // Consultar por preço
            case 2:
                comando =  "SELECT * " +
                           "FROM produto " +
                           "WHERE preco = " 
                           + produtoDTO.getPreco(); 
                break;

            // Consultar por ID
            case 3:
                comando = "SELECT * " +
                           "FROM produto " +
                           "WHERE id_produto = " 
                           + produtoDTO.getId_produto();
                
                 System.out.println("SQL: " + comando);
                break;
        }

        rs = stmt.executeQuery(comando);
        return rs;

    } catch (Exception e) {
        System.out.println("Erro consultar produto: " + e.getMessage());
        return null;
    }
}// Fecha consultarServico();
    
}// Fecha ServicoDAO();
