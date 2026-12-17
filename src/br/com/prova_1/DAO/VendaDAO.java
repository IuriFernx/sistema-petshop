/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.DAO;

/**
 *
 * @author iurif
 */import br.com.prova_1.dto.VendasDTO;
import br.com.prova_1.dto.ResponsavelDTO;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JTable;
public class VendaDAO {
    
    private ResultSet rs = null;

Statement stmt = null;
Statement stmt1 = null;
SimpleDateFormat date = new SimpleDateFormat("dd/MM/yyyy");

public boolean inserirVenda(VendasDTO vendaDTO, ResponsavelDTO clienteDTO, JTable produtos){
    try{
        ConexaoDAO.ConnectBD();
        
        stmt = ConexaoDAO.con.createStatement();
        stmt1 = ConexaoDAO.con.createStatement();
        
       String comando1 = "Insert into vendas (dat_venda, val_venda, id_dono) values ( "
                    + "to_date('" + date.format(vendaDTO.getData_venda()) + "', 'DD/MM/YYYY'), "
                    + vendaDTO.getVal_venda() + ", "
                    + clienteDTO.getId_dono() + ")";
        
        stmt.execute(comando1.toUpperCase(), Statement.RETURN_GENERATED_KEYS);
        rs = stmt.getGeneratedKeys();
        rs.next();
        
        for(int cont= 0; cont < produtos.getRowCount(); cont++){
            String comando2 = "Insert into venda_produto (id_venda, id_produto, "
                    + "val_venda, qtd_prod) values ( "
                    + rs.getInt("id_venda") + ", "
                    + produtos.getValueAt(cont, 0) + ", "
                    + produtos.getValueAt(cont, 2) + ", "
                    + produtos.getValueAt(cont, 3) + "); ";
            
            stmt1.execute(comando2);
        }
        ConexaoDAO.con.commit();
        
        stmt.close();
        stmt1.close();
        rs.close();
        return true;
    }
    catch (Exception e){
        System.out.println(e.getMessage());
        return false;
    } finally{
        ConexaoDAO.CloseBD();
    }
}

}
