/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.CTR;

/**
 *
 * @author iurif
 */
import java.sql.ResultSet;
import br.com.prova_1.dto.ResponsavelDTO;
import br.com.prova_1.DAO.ResponsavelDAO;
import br.com.prova_1.DAO.ConexaoDAO;
import br.com.prova_1.dto.PetDTO;

public class ResponsavelCTR {
    
    ResponsavelDAO responsavelDAO = new ResponsavelDAO();
        
        public String InserirResponsavel(ResponsavelDTO responsavelDTO){
            try{
                if(responsavelDAO.InsereResponsavel(responsavelDTO)){
                    return "Responsável insrido com suscesso!!";
                }else{
                    return "Responsável não cadastrado!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Responsável NÃO cadastrado!!";
            }
            
        }// Fecha insereResponsavelCTR
        
        public void CloseDB(){
       ConexaoDAO.CloseBD(); // Metodo que fecha o banco de dados;
   }// Fecha metodo closeDB;
    
       public ResultSet consultaResponsavel(ResponsavelDTO responsavelDTO, int opc){
            ResultSet rs = null;
            
            rs = responsavelDAO.consultarResponsavel(responsavelDTO, opc);
            
            return rs;
        }
            
       public String alteraResponsavel (ResponsavelDTO responsavelDTO){
            try{
                if(responsavelDAO.alteraResponsavel(responsavelDTO)){
                    return "Dados do Responsável alterado com suscesso!!";
                }else{
                    return "Dados do Responsável não alterado!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Reponsável NÃO alterado!!";
            }
            
        }// Fecha altereResponsavel();
       
        public String excluirResponsavel (ResponsavelDTO responsavelDTO){
            try{
                if(responsavelDAO.excluirResponsavel(responsavelDTO)){
                    return "Responsavel excluido com suscesso!!";
                }else{
                    return "Responsavel não foi excluido!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Responsavel NÃO excluido!!";
            }  
        }
       
        }// Fecha ResponsavelCTR

