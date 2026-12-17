/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.CTR;

/**
 *
 * @author iurif
 */import br.com.prova_1.dto.VendasDTO;
import br.com.prova_1.DAO.ConexaoDAO;
import br.com.prova_1.DAO.VendaDAO;
import br.com.prova_1.dto.ResponsavelDTO;
import javax.swing.JTable;
public class VendaCTR {
    VendaDAO vendaDAO = new VendaDAO();
    
    public VendaCTR(){
    }
    
      public String inserirVenda (VendasDTO vendaDTO, ResponsavelDTO responsavelDTO, JTable produtos){
            try{
                if(vendaDAO.inserirVenda(vendaDTO, responsavelDTO, produtos)){
                    return "Venda Cadastrada com sucesso!!";
                }else{
                    return "Venda NÃO cadastrada!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Venda NÃO cadastrada!!";
            }
      }
      
      public void CloseDB(){
          ConexaoDAO.CloseBD();
      }
    
}
