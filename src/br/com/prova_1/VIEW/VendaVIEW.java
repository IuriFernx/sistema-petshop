/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package br.com.prova_1.VIEW;

import java.awt.Dimension;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import br.com.prova_1.dto.VendasDTO;
import br.com.prova_1.CTR.VendaCTR;
import br.com.prova_1.dto.ProdutoDTO;
import br.com.prova_1.CTR.ProdutoCTR;
import br.com.prova_1.CTR.ResponsavelCTR;
import br.com.prova_1.dto.ResponsavelDTO;
import br.com.prova_1.dto.PetDTO;
import java.util.Date;

/**
 *
 * @author iurif
 */
public class VendaVIEW extends javax.swing.JInternalFrame {
    
    VendasDTO vendaDTO = new VendasDTO();
    VendaCTR vendaCTR = new VendaCTR();
    ProdutoDTO produtoDTO = new ProdutoDTO();
    ProdutoCTR produtoCTR = new ProdutoCTR();
    ResponsavelDTO responsavelDTO = new ResponsavelDTO();
    ResponsavelCTR responsavelCTR = new ResponsavelCTR();
    PetDTO petDTO = new PetDTO();
    
    ResultSet rs;
    DefaultTableModel modelo_jtl_consulta_responsavel;
    DefaultTableModel modelo_jtl_consultar_produtos;
    DefaultTableModel modelo_jtl_vendas;
    

    
    public void setPosicao() { // Centraliza a tela
    Dimension d = this.getDesktopPane().getSize();
    Dimension frame = this.getSize();
    
    this.setLocation(
        (d.width - frame.width) / 2,
        (d.height - frame.height) / 2
    );
    
   
    }
    
    public VendaVIEW() {
        initComponents();
        
        liberaCampos(false);
        
        modelo_jtl_consulta_responsavel =(DefaultTableModel) jtl_consulta_responsavel.getModel();
        modelo_jtl_consultar_produtos = (DefaultTableModel) jtl_consultar_produtos.getModel();
        modelo_jtl_vendas = (DefaultTableModel) jtl_vendas.getModel();

    liberaCampos(false);
    liberaBotoes(true, false, false, true);
         

    }
    
    private void limpaCampos() {
    pesquisaNomeResponsavel.setText("");
    modelo_jtl_consulta_responsavel.setNumRows(0);
    pesquisaNomeProduto.setText("");
    modelo_jtl_consultar_produtos.setNumRows(0);
    modelo_jtl_vendas.setNumRows(0);
} // Fecha método limpaCampos()
    
    private void liberaBotoes(boolean a, boolean b, boolean c, boolean d){
    btnNovo.setEnabled(a);
    btnSalvar.setEnabled(b);
    btnCancelar.setEnabled(c);
    btnSair.setEnabled(d);
}
    
    private void liberaCampos(boolean a){
    pesquisaNomeResponsavel.setEnabled(a);
    btnPesquisa.setEnabled(a);
    jtl_consulta_responsavel.setEnabled(a);
    btnPesquisaProduto.setEnabled(a);
    jtl_consultar_produtos.setEnabled(a);
    btnAdicionar.setEnabled(a);
    btnExcluir.setEnabled(a);
    jtl_vendas.setEnabled(a);
    ValorCompra.setText("0.00");
    pesquisaNomeProduto.setEnabled(a);
}//Fecha método liberaCampos(boolean a)
    
    private void gravar() {
    vendaDTO.setData_venda(new Date());
    vendaDTO.setVal_venda(Double.parseDouble(ValorCompra.getText()));
    responsavelDTO.setId_dono(Integer.parseInt(String.valueOf(
            jtl_consulta_responsavel.getValueAt(jtl_consulta_responsavel.getSelectedRow(), 0))));

    JOptionPane.showMessageDialog(null, 
            vendaCTR.inserirVenda(vendaDTO, responsavelDTO, jtl_vendas)
    );
} // Fecha método gravar()
    
    private void preencheTabelaResponsavel(String nome) {
    try {
        modelo_jtl_consulta_responsavel.setNumRows(0);
        
        responsavelDTO.setNome_dono(nome); 
        
       
        rs = responsavelCTR.consultaResponsavel(responsavelDTO, 1);

        while (rs.next()) {
            modelo_jtl_consulta_responsavel.addRow(new Object[]{
                rs.getString("id_dono"), 
                rs.getString("nome_dono")
            });
        }
    } catch (Exception erTab) {
        System.out.println("Erro ao preencher tabela: " + erTab.getMessage());
    } finally {
        responsavelCTR.CloseDB();
    }
        
} // Fecha método preencheTabelaResponsavel()
    
    private void preencheTabelaProduto(String nome_prod) {
   
    DefaultTableModel modelo_jtl_consultar_produtos = (DefaultTableModel) jtl_consultar_produtos.getModel();
    
    try {
        
        modelo_jtl_consultar_produtos.setNumRows(0);
        produtoDTO.setNome(nome_prod); 
     
        rs = produtoCTR.consultaProduto(produtoDTO, 1);
        
            while (rs.next()) {
            modelo_jtl_consultar_produtos.addRow(new Object[]{
                rs.getString("id_produto"),
                rs.getString("nome_produto"),
                rs.getString("preco") 
            });
        }
    } catch (Exception erTab) {
        System.out.println("Erro ao preencher tabela de produtos: " + erTab.getMessage());
    }
} // Fecha método preencheTabelaProduto
    
    
    private void adicionaProdutoSelecionado(int id_produto, String nome_produto, double p_venda_prod) {
    try {
        modelo_jtl_vendas.addRow(new Object[]{
            id_produto,
            nome_produto,
            p_venda_prod,
            ""
        });
    }
    catch (Exception erTab) {
        System.out.println("Erro AdicionaProduto: " + erTab);
    }
} // Fecha método adicionaProdutoSelecionado()
    
    private void removeProdutoSelecionado(int linha_selecionada){
    try{
        if(linha_selecionada >= 0){
            modelo_jtl_vendas.removeRow(linha_selecionada);
            calculaTotalVenda();
        }
    }
    catch(Exception erTab){
        System.out.println("Erro SQL: " + erTab);
    }
}//Fecha método removeProdutoSelecionado()
    
    private void calculaTotalVenda() {
   
        try {
        double total = 0;
        for (int cont = 0; cont < jtl_vendas.getRowCount(); cont++) {
            total += (Double.parseDouble(String.valueOf(
                   jtl_vendas.getValueAt(cont, 2))) *
                    Integer.parseInt(String.valueOf(
                    jtl_vendas.getValueAt(cont, 3))));
        }
       ValorCompra.setText(String.valueOf(total));
    } catch (Exception erTab) {
        System.out.println("Erro calculaTotalVenda " );
    }
}

    private boolean verificaPreenchimento() {

    if (jtl_consulta_responsavel.getSelectedRowCount() <= 0) {
        JOptionPane.showMessageDialog(null, "Deve ser selecionado um Responsavel");
        jtl_consulta_responsavel.requestFocus();
        return false;
    }

    if (jtl_vendas.getRowCount() <= 0) {
        JOptionPane.showMessageDialog(null, "É necessário adicionar pelo menos um produto no pedido");
        jtl_vendas.requestFocus();
        return false;
    }

    int verifica = 0;

    for (int cont = 0; cont < jtl_vendas.getRowCount(); cont++) {
        if (String.valueOf(jtl_vendas.getValueAt(cont, 3)).equalsIgnoreCase("null")) {
            verifica++;
        }
    }

    if (verifica > 0) {
        JOptionPane.showMessageDialog(null, "A quantidade de cada produto vendido deve ser informada");
        jtl_vendas.requestFocus();
        return false;
    }
    
       

    return true;
}

    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jToggleButton1 = new javax.swing.JToggleButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        pesquisaNomeResponsavel = new javax.swing.JTextField();
        btnPesquisa = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtl_consulta_responsavel = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        ValorCompra = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        pesquisaNomeProduto = new javax.swing.JTextField();
        btnPesquisaProduto = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtl_consultar_produtos = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jtl_vendas = new javax.swing.JTable();
        btnAdicionar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        jLabel2.setText("jLabel2");

        jToggleButton1.setText("jToggleButton1");

        jLabel5.setText("jLabel5");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Eras Demi ITC", 1, 40)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(150, 104, 172));
        jLabel1.setText("Venda de Produtos");

        jPanel2.setBackground(new java.awt.Color(228, 223, 223));

        jPanel4.setBackground(new java.awt.Color(228, 223, 223));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Selecione o Responsável", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Eras Demi ITC", 1, 14), new java.awt.Color(150, 104, 172))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(150, 104, 172));
        jLabel3.setText("Nome:");

        pesquisaNomeResponsavel.setNextFocusableComponent(pesquisaNomeProduto);

        btnPesquisa.setBackground(new java.awt.Color(204, 204, 255));
        btnPesquisa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/encontrando.png"))); // NOI18N
        btnPesquisa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisaActionPerformed(evt);
            }
        });

        jtl_consulta_responsavel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome"
            }
        ));
        jScrollPane1.setViewportView(jtl_consulta_responsavel);

        jLabel4.setFont(new java.awt.Font("Eras Demi ITC", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(150, 104, 172));
        jLabel4.setText("Valor Total: ");

        ValorCompra.setFont(new java.awt.Font("Eras Demi ITC", 1, 36)); // NOI18N
        ValorCompra.setText("0.00");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pesquisaNomeResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ValorCompra)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(pesquisaNomeResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnPesquisa)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(ValorCompra))
                .addContainerGap(73, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(228, 223, 223));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        jPanel5.setBackground(new java.awt.Color(228, 223, 223));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Selecione o Produto", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Eras Demi ITC", 1, 14), new java.awt.Color(150, 104, 172))); // NOI18N
        jPanel5.setForeground(new java.awt.Color(228, 223, 223));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(150, 104, 172));
        jLabel6.setText("Nome do Produto:");

        pesquisaNomeProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesquisaNomeProdutoActionPerformed(evt);
            }
        });

        btnPesquisaProduto.setBackground(new java.awt.Color(204, 204, 255));
        btnPesquisaProduto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/encontrando.png"))); // NOI18N
        btnPesquisaProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisaProdutoActionPerformed(evt);
            }
        });

        jtl_consultar_produtos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Preço"
            }
        ));
        jScrollPane2.setViewportView(jtl_consultar_produtos);

        jtl_vendas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Valor", "Quantidade"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jtl_vendas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtl_vendasKeyReleased(evt);
            }
        });
        jScrollPane3.setViewportView(jtl_vendas);
        if (jtl_vendas.getColumnModel().getColumnCount() > 0) {
            jtl_vendas.getColumnModel().getColumn(0).setResizable(false);
            jtl_vendas.getColumnModel().getColumn(1).setResizable(false);
            jtl_vendas.getColumnModel().getColumn(2).setResizable(false);
            jtl_vendas.getColumnModel().getColumn(3).setResizable(false);
        }

        btnAdicionar.setBackground(new java.awt.Color(153, 255, 153));
        btnAdicionar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAdicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/add.png"))); // NOI18N
        btnAdicionar.setText("Adicionar");
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });

        btnExcluir.setBackground(new java.awt.Color(255, 102, 102));
        btnExcluir.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/bin (1).png"))); // NOI18N
        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pesquisaNomeProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnPesquisaProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(btnAdicionar)
                        .addGap(27, 27, 27)
                        .addComponent(btnExcluir)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(pesquisaNomeProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnPesquisaProduto)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExcluir)
                    .addComponent(btnAdicionar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        btnNovo.setBackground(new java.awt.Color(216, 105, 253));
        btnNovo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNovo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/pegada.png"))); // NOI18N
        btnNovo.setText("Novo");
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnSalvar.setBackground(new java.awt.Color(153, 153, 255));
        btnSalvar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/salvar.png"))); // NOI18N
        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnCancelar.setBackground(new java.awt.Color(255, 255, 164));
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/cancelar.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        btnSair.setBackground(new java.awt.Color(255, 204, 153));
        btnSair.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sair.png"))); // NOI18N
        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairActionPerformed(evt);
            }
        });

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/venda.logo.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(129, 129, 129)
                                .addComponent(btnNovo)
                                .addGap(55, 55, 55)
                                .addComponent(btnSalvar)
                                .addGap(41, 41, 41))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(btnCancelar)
                                .addGap(48, 48, 48)
                                .addComponent(btnSair))
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(180, 180, 180)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSalvar)
                    .addComponent(btnNovo)
                    .addComponent(btnCancelar)
                    .addComponent(btnSair))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnSairActionPerformed

    private void pesquisaNomeProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisaNomeProdutoActionPerformed
        preencheTabelaProduto(pesquisaNomeProduto.getText());
    }//GEN-LAST:event_pesquisaNomeProdutoActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
       if(verificaPreenchimento()){
            gravar();
            limpaCampos();
            liberaCampos(false);
            liberaBotoes(true, false, false, true);
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        liberaCampos(true);
        liberaBotoes(false, true, true, true);
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        limpaCampos();
        liberaCampos(false);
        modelo_jtl_consulta_responsavel.setNumRows(0);
        modelo_jtl_consultar_produtos.setNumRows(0);
        liberaBotoes(true, false, false, true);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnPesquisaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisaActionPerformed
        preencheTabelaResponsavel(pesquisaNomeResponsavel.getText());
    }//GEN-LAST:event_btnPesquisaActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
       
    adicionaProdutoSelecionado(
        Integer.parseInt(String.valueOf(jtl_consultar_produtos.getValueAt(
            jtl_consultar_produtos.getSelectedRow(), 0))),
        String.valueOf(jtl_consultar_produtos.getValueAt(jtl_consultar_produtos.getSelectedRow(), 1)),
        Double.parseDouble(String.valueOf(jtl_consultar_produtos.getValueAt(
            jtl_consultar_produtos.getSelectedRow(), 2))) 
    );


    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
         removeProdutoSelecionado(jtl_vendas.getSelectedRow());
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void jtl_vendasKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtl_vendasKeyReleased
       if(evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER){
            calculaTotalVenda();
        }
    }//GEN-LAST:event_jtl_vendasKeyReleased

    private void btnPesquisaProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisaProdutoActionPerformed
        preencheTabelaProduto(pesquisaNomeProduto.getText());
    }//GEN-LAST:event_btnPesquisaProdutoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ValorCompra;
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPesquisa;
    private javax.swing.JButton btnPesquisaProduto;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JTable jtl_consulta_responsavel;
    private javax.swing.JTable jtl_consultar_produtos;
    private javax.swing.JTable jtl_vendas;
    private javax.swing.JTextField pesquisaNomeProduto;
    private javax.swing.JTextField pesquisaNomeResponsavel;
    // End of variables declaration//GEN-END:variables
}
