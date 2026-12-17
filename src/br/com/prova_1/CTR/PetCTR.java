/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.CTR;

/**
 *
 * @author iurif
 */import java.sql.ResultSet;
import br.com.prova_1.dto.PetDTO;
import br.com.prova_1.DAO.PetDAO;
import br.com.prova_1.DAO.ConexaoDAO;
public class PetCTR {
        PetDAO petDAO = new PetDAO();
        
        public String InserirPet(PetDTO PetDTO){
            try{
                if(petDAO.insereAnimal(PetDTO)){
                    return "Pet insrido com suscesso!!";
                }else{
                    return "Pet não cadastrado!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Pet NÃO cadastrado!!";
            }
            
        }
        
        public ResultSet consultaAnimal(PetDTO petDTO, int opc){
            ResultSet rs = null;
            
            rs = petDAO.consultarAnimal(petDTO, opc);
            
            return rs;
        }
        
        public void CloseDB(){
       ConexaoDAO.CloseBD(); // Metodo que fecha o banco de dados;
   }// Fecha metodo closeDB;
        public String alteraPet (PetDTO petDTO){
            try{
                if(petDAO.alterarPet(petDTO)){
                    return "Pet alterado com suscesso!!";
                }else{
                    return "Pet não alterado!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Pet NÃO alterado!!";
            }
            
        }
        
        public String excluirAnimal (PetDTO petDTO){
            try{
                if(petDAO.excluirAnimal(petDTO)){
                    return "Pet excluido com suscesso!!";
                }else{
                    return "Pet não foi excluido!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Pet NÃO excluido!!";
            }  
        }
    }// Fecha CTR
    
