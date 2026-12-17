/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.DAO;

/**
 *
 * @author iurif
 */import java.sql.*;
import javax.swing.JOptionPane;
import br.com.prova_1.dto.PetDTO;
public class PetDAO {
    
    public PetDAO(){
        
    }
    
    private ResultSet rs = null; // Atributo para realizar pesquisas;
    private Statement stmt = null; // Manipular banco de dados;
    
    public boolean insereAnimal(PetDTO cadastroPetDTO){
       try{
          ConexaoDAO.ConnectBD();
          stmt = ConexaoDAO.con.createStatement();
          
          // Adicionado id_dono na inserção e removido aspas de ints
          String comando = "INSERT INTO cadastroanimal (nome, especie, raca, sexo, "
            + "cor, porte, idade, peso, data_nasc, id_dono) VALUES ("
            + "'" + cadastroPetDTO.getNome() + "', "
            + "'" + cadastroPetDTO.getEspecie() + "', "
            + "'" + cadastroPetDTO.getRaca() + "', "
            + "'" + cadastroPetDTO.getSexo() + "', "
            + "'" + cadastroPetDTO.getCor() + "', "
            + "'" + cadastroPetDTO.getPorte() + "', "
            + cadastroPetDTO.getIdade() + ", "
            + cadastroPetDTO.getPeso() + ", "
            + "'" + cadastroPetDTO.getData_nasc() + "', "
            + cadastroPetDTO.getId_dono() 
            + ")";
          
        
          stmt.executeUpdate(comando);
          ConexaoDAO.con.commit(); 
          stmt.close(); 
          return true;
      } 
      catch(Exception e){
          JOptionPane.showMessageDialog(null, "ERRO SQL: " + e.getMessage());
          return false;
      }
      finally{
          ConexaoDAO.CloseBD();
      }
  }
    
    public ResultSet consultarAnimal(PetDTO petDTO, int opc) {
    try {
        ConexaoDAO.ConnectBD(); 
        stmt = ConexaoDAO.con.createStatement(); 
        String comando = "";

        switch (opc) {
            case 1:
                comando = "SELECT c.* " +
                           "FROM cadastroanimal c " +
                           "WHERE nome like '" + petDTO.getNome() + "%'" +
                           "order by c.nome";
                break;

            
            case 2:
                comando =  "SELECT c.* " +
                           "FROM cadastroanimal c " +
                           "WHERE id_animal = " + petDTO.getId_animal();
                break;
                
            case 3:
                comando = "SELECT c.id_animal, c.nome" +
                        "from cadastroanimal c ";
            
        }

        rs = stmt.executeQuery(comando);
        return rs;

    } catch (Exception e) {
        System.out.println("Erro no DAO: " + e.getMessage());
        return rs;
    }
}
    
    public boolean alterarPet (PetDTO petDTO){
        try{
            ConexaoDAO.ConnectBD();
            
            stmt = ConexaoDAO.con.createStatement();
            
             String comando = "Update cadastroanimal set " 
                     + "nome = '" + petDTO.getNome() + "', "
                     + "especie = '" + petDTO.getEspecie() + "', "
                     + "raca = '" + petDTO.getRaca() + "', "
                     + "sexo = '" + petDTO.getSexo() + "', "
                     + "cor= '" + petDTO.getCor() + "', "
                     + "porte = '" + petDTO.getPorte() + "', "
                     + "idade = '" + petDTO.getIdade() + "', "
                     + "peso = '" + petDTO.getPeso() + "', "
                     + "data_nasc = '" + petDTO.getData_nasc() + "' "
                     + "where id_animal = " + petDTO.getId_animal();
             
             stmt.execute(comando.toUpperCase());
             
             ConexaoDAO.con.commit();
             
             stmt.close();
             return true;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return false;
        }
        finally{
            ConexaoDAO.CloseBD();
        }
    }
    public boolean excluirAnimal(PetDTO petDTO) {
      try{
        ConexaoDAO.ConnectBD();
        
        stmt = ConexaoDAO.con.createStatement();
        
        String comando = "Delete from cadastroanimal where id_animal =" 
                + petDTO.getId_animal();
        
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
}// Fecha Pet DAO;
  
