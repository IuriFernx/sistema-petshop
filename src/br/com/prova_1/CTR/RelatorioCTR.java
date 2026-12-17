/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.CTR;

/**
 *
 * @author iurif
 */import java.sql.*;
import br.com.prova_1.DAO.ConexaoDAO;
import java.io.InputStream;
import java.util.Map;
import javax.swing.JFrame;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.swing.JRViewer;
public class RelatorioCTR {
    
    public RelatorioCTR(){
        
    }
    
    public JFrame abrirRelatorio (String relatorio, String titulo, Map parametros){
        try{
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream
        ("br/com/prova_1/rels/"+relatorio+ ".jasper");
            
           JasperPrint print = JasperFillManager.fillReport(inputStream, parametros, getConexao() );
           
           CloseDB();
           
           JRViewer viewer = new JRViewer(print); // montando a visualização do relatorio;
      
           JFrame frameRelatorio = new JFrame(titulo); // cria um frame para exibir o relatorio;
           
           frameRelatorio.add(viewer); // adiciona JRViewer na VIEW
           
           frameRelatorio.setExtendedState(JFrame.DISPOSE_ON_CLOSE); // Maximiza para ocupar a tela toda
           
           return frameRelatorio; // Retorna com o relatorio para ser mostrado na VIEW;
        }
        catch(Exception e){
            System.out.println("Erro ao abrir relatório!!");
            System.out.println(e.getMessage());
            return null;
        } // fecha catch();
    } // Fecha o abre relatorio;
    
    public Connection getConexao(){
        return ConexaoDAO.ConnectDBRels();
    }// Fecha getConexao():
    
    public void CloseDB(){
        ConexaoDAO.CloseBD();
    }// Fecha CloseDB();
    
    
}
