/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.CTR;

/**
 *
 * @author iurif
 */import java.sql.ResultSet;
import br.com.prova_1.DAO.ConexaoDAO;
import br.com.prova_1.DAO.ProdutoDAO;
import br.com.prova_1.dto.ProdutoDTO;
public class ProdutoCTR {
    ProdutoDAO produtoDAO = new ProdutoDAO();
        
        public String InserirProduto(ProdutoDTO produtoDTO){
            try{
                if(produtoDAO.InsereProduto(produtoDTO)){
                    return "Produto insrido com suscesso!!";
                }else{
                    return "Produto não cadastrado!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Produto NÃO cadastrado!!";
            }
            
        }// Fecha InserirServiço();
        
        public void CloseDB(){
       ConexaoDAO.CloseBD(); // Metodo que fecha o banco de dados;
   }// Fecha metodo closeDB;
    
       public ResultSet consultaProduto(ProdutoDTO produtoDTO, int opc){
            ResultSet rs = null;
            
            rs = produtoDAO.consultarProduto(produtoDTO, opc);
            
            return rs;
        }
            
       public String alteraProduto(ProdutoDTO produtoDTO){
            try{
                if(produtoDAO.alterarProduto(produtoDTO)){
                    return "Dados do produto alterado com suscesso!!";
                }else{
                    return "Dados do produto não alterado!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Produto NÃO alterado!!";
            }
            
        }// Fecha altereServiço();
       
        public String excluirProduto (ProdutoDTO produtoDTO){
            try{
                if(produtoDAO.excluirproduto(produtoDTO)){
                    return "Produto excluido com suscesso!!";
                }else{
                    return "Produto não foi excluido!!";
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                return "Produto NÃO excluido!!";
            }  
        }
} // Fecha ServicosCTR();
