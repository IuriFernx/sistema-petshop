/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.DAO;

import br.com.prova_1.dto.PetDTO;
/**
 *
 * @author iurif
 */import java.sql.*;
import javax.swing.JOptionPane;
import br.com.prova_1.dto.ResponsavelDTO;
public class ResponsavelDAO {
    
     public ResponsavelDAO(){   
}
     private ResultSet rs = null;
     private Statement stmt = null;
     
    public boolean InsereResponsavel(ResponsavelDTO responsavelDTO){
        try{
            ConexaoDAO.ConnectBD();
            
            stmt = ConexaoDAO.con.createStatement();
            
            String comando = "INSERT INTO cadastroResponsavel ( nome_dono, " +
                    "telefone_dono, cpf, rua, cidade, bairro, numero) VALUES ("
                    + "'" + responsavelDTO.getNome_dono() + "', "
                    + "'" + responsavelDTO.getTelefone_dono() + "', "
                    + "'" + responsavelDTO.getCpf() + "', "
                    + "'" + responsavelDTO.getRua() + "', " 
                    + "'" + responsavelDTO.getCidade() + "', "
                    + "'" + responsavelDTO.getBairro() + "', "
                    + "'" + responsavelDTO.getNumero() + "'"
            + ")";
            
            // Executa o comando SQL no banco de dados;
          stmt.executeUpdate(comando.toUpperCase());
          
          ConexaoDAO.con.commit(); // Da um comit no banco de dados
          
          
          stmt.close(); // Fecha o statement;
          return true;
      } 
      catch(Exception e){
        JOptionPane.showMessageDialog(null, "ERRO SQL: " + e.getMessage());
    return false;
}
      finally{
          ConexaoDAO.CloseBD();
      }
            
        } // Fecha insereResponsavel;

   public ResultSet consultarResponsavel(ResponsavelDTO responsavelDTO, int opc) {
    try {

        ConexaoDAO.ConnectBD();

        stmt = ConexaoDAO.con.createStatement();

        String comando = "";

        switch (opc) {

            case 1:

                comando = "SELECT * " +
                          "FROM cadastroResponsavel " +
                          "WHERE nome_dono LIKE '" +
                          responsavelDTO.getNome_dono() + "%' " +
                          "ORDER BY nome_dono";

                break;

            case 2:

                comando = "SELECT * " +
                          "FROM cadastroResponsavel " +
                          "WHERE id_dono = " +
                          responsavelDTO.getId_dono();

                break;
        }

        rs = stmt.executeQuery(comando);

        return rs;

    } catch (Exception e) {

        System.out.println(e.getMessage());

        return rs;
    }
}
        public boolean alteraResponsavel(ResponsavelDTO responsavelDTO) {
    try {
        ConexaoDAO.ConnectBD();
        stmt = ConexaoDAO.con.createStatement();

        String comando = "UPDATE cadastroResponsavel SET "
                + "nome_dono = '" + responsavelDTO.getNome_dono() + "', "
                + "telefone_dono = '" + responsavelDTO.getTelefone_dono() + "', "
                + "cpf = '" + responsavelDTO.getCpf() + "', "
                + "cidade = '" + responsavelDTO.getCidade() + "', "
                + "bairro = '" + responsavelDTO.getBairro() + "', "
                + "rua = '" + responsavelDTO.getRua() + "', "
                + "numero = '" + responsavelDTO.getNumero() + "' " 
                + "WHERE id_dono = " + responsavelDTO.getId_dono(); 

        // Use executeUpdate para comandos de alteração
        stmt.executeUpdate(comando.toUpperCase());
        ConexaoDAO.con.commit();
        stmt.close();
        return true;
    } catch (Exception e) {
        System.out.println("Erro no DAO: " + e.getMessage());
        return false;
    } finally {
        ConexaoDAO.CloseBD();
    }
    
        }
        
        public boolean excluirResponsavel(ResponsavelDTO responsavelDTO) {
      try{
        ConexaoDAO.ConnectBD();
        
        stmt = ConexaoDAO.con.createStatement();
        
        String comando = "Delete from cadastroResponsavel where id_dono =" 
                + responsavelDTO.getId_dono();
        
        stmt.execute(comando);
        ConexaoDAO.con.commit();
        stmt.close();
        
        return true;
      }
      catch (Exception e){
          System.out.println(e.getMessage());
          return false;
      }
      finally{
          ConexaoDAO.CloseBD();
      }
  }
}// Fecha ResponsavelDAO;
