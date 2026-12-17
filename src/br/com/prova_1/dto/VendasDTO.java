/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.prova_1.dto;

/**
 *
 * @author iurif
 */import java.util.Date;
public class VendasDTO {
    private int id_venda;
    private double val_venda;
    private Date data_venda;

    public int getId_venda() {
        return id_venda;
    }

    public void setId_venda(int id_venda) {
        this.id_venda = id_venda;
    }

    public double getVal_venda() {
        return val_venda;
    }

    public void setVal_venda(double val_venda) {
        this.val_venda = val_venda;
    }

    public Date getData_venda() {
        return data_venda;
    }

    public void setData_venda(Date data_venda) {
        this.data_venda = data_venda;
    }
    
    
}
