/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.CTR;

/**
 *
 * @author iurif
 */ import br.com.prova_1.DAO.ConexaoDAO;
import br.com.prova_1.DAO.FuncionarioDAO;
import br.com.prova_1.dto.FuncionarioDTO;
import java.sql.ResultSet;
public class FuncionarioCTR {
    
    FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    
    public FuncionarioCTR(){
        
    }
    
    public String inserirFuncionario(FuncionarioDTO funcionarioDTO){
        try{
            if(funcionarioDAO.inserirFuncionario(funcionarioDTO)){
                return "Funcionario cadastrado com sucesso!!!";
            } else {
                return "Funcionario NÃO cadastrado!!!";
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
            return "Funcionario NÃO Cadastrado";
        }
    }
    
    public String alterarFuncionario(FuncionarioDTO funcionarioDTO){
        try{
            if(funcionarioDAO.alterarFuncionario(funcionarioDTO)){
                return "Funcionario Alterado com Sucesso!!!";
            } else {
                return "Funcionario NÃO alterado!!!";
            }
        } catch (Exception e){
            System.out.println(e.getMessage());
            return "Funcionario NÃO alterado!!!";
        }
    }
    
    public String excluiFuncionario(FuncionarioDTO funcionarioDTO){
        try{
            if(funcionarioDAO.excluirFuncionario(funcionarioDTO)){
                return "Funcionario Excluido com Sucesso!!!";
            } else {
                return "Funcionario NÃo excluido!!!";
            }
        } catch (Exception e){
            System.out.println(e.getMessage());
            return "Funcionario NÃO excluido!!!";
        }
    }
    
    public ResultSet consultarFuncionario (FuncionarioDTO funcionarioDTO, int opc){
        ResultSet rs = null;
        
        rs = funcionarioDAO.consultarFuncionario(funcionarioDTO, opc);
        return rs;
    }
    
    public String logarFuncionario(FuncionarioDTO funcionarioDTO){
        return funcionarioDAO.logarFuncionario(funcionarioDTO);
    }
    
    public void CloseBD(){
        ConexaoDAO.CloseBD();
    }
    
}
