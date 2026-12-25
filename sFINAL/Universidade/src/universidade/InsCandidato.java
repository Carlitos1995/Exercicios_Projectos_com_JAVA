
package universidade;

import java.awt.event.ItemEvent;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import static universidade.Candidato.EscreverFc;
import static universidade.Candidato.lerFc;



public class InsCandidato extends javax.swing.JInternalFrame implements Serializable{
    Candidato acess=new Candidato();
    ArrayList <Candidato> listaCand;
    
    public void carregarTabela(){
        DefaultTableModel modelo= new DefaultTableModel(new Object[]{"Cod. Interno","Nome Completo","Genero","Opcao","D. Nasc","N. Telemovel","Email","Documento"},0);
        
        
        for(int i=0;i<listaCand.size();i++){
            acess.setNumeroInterno();
            String numI= Integer.toString(listaCand.get(i).getNumeroInterno());
            modelo.addRow(new Object[]{numI,listaCand.get(i).getNome(),listaCand.get(i).getGenero(),listaCand.get(i).getNumeroOpcoes(),listaCand.get(i).getDataNascimento(),listaCand.get(i).getTelefone(),listaCand.get(i).getEmail(),listaCand.get(i).getDocumento()});
        }
        tbl_cand_listar.setModel(modelo);
    }
    public InsCandidato() {
        initComponents();
        listaCand=new ArrayList<>();
        btn_candidatarCand.setEnabled(false);
        btn_cancelarCand.setEnabled(false);
        btn_salvarCand.setVisible(false);
        fau1Cand.setVisible(false);
        turno1Cand.setVisible(false);
        op1Cand.setVisible(false);
        fau2Cand.setVisible(false);
        turno2Cand.setVisible(false);
        op2Cand.setVisible(false);
        
        
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        btn_candidatarCand = new javax.swing.JButton();
        btn_cancelarCand = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        nomeCand = new javax.swing.JTextField();
        idCand = new javax.swing.JTextField();
        dataCand = new javax.swing.JTextField();
        telCand = new javax.swing.JTextField();
        emailCand = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        op2Cand = new javax.swing.JComboBox();
        op1Cand = new javax.swing.JComboBox();
        jLabel3 = new javax.swing.JLabel();
        turno2Cand = new javax.swing.JComboBox();
        jLabel4 = new javax.swing.JLabel();
        turno1Cand = new javax.swing.JComboBox();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        fau2Cand = new javax.swing.JComboBox();
        fau1Cand = new javax.swing.JComboBox();
        generoCand = new javax.swing.JComboBox();
        jCombBox_numOp = new javax.swing.JComboBox();
        btn_editarCand = new javax.swing.JButton();
        btn_novo = new javax.swing.JButton();
        btn_salvarCand = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_cand_listar = new javax.swing.JTable();

        setBackground(new java.awt.Color(153, 153, 255));
        setClosable(true);
        setTitle("Ficha de Candidatura");

        btn_candidatarCand.setBackground(new java.awt.Color(153, 153, 255));
        btn_candidatarCand.setText("Candidatar");
        btn_candidatarCand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_candidatarCandActionPerformed(evt);
            }
        });

        btn_cancelarCand.setBackground(new java.awt.Color(153, 153, 255));
        btn_cancelarCand.setText("Cancelar");
        btn_cancelarCand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cancelarCandActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(153, 153, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0))));

        nomeCand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomeCandActionPerformed(evt);
            }
        });

        telCand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                telCandActionPerformed(evt);
            }
        });

        jLabel1.setText("Nome Completo");

        op2Cand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " " }));

        op1Cand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " " }));
        op1Cand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                op1CandActionPerformed(evt);
            }
        });

        jLabel3.setText("Data Nascimento");

        turno2Cand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "   Turno", "Diurno", "Noturno" }));

        jLabel4.setText("Tel");

        turno1Cand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "   Turno", "Diurno", "Noturno" }));

        jLabel5.setText("Email");

        jLabel6.setText("Identificacão");

        fau2Cand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Faculdade", "Faculdde de Ciencias", "Faculdade de Ciencias Sociais", "Faculdade Engenharia", "Faculdade de Medicina", "Faculdade de Economia", "Faculdade de Letras", "Faculdade de Direito", "ISCISA", "ESHOTUR" }));

        fau1Cand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Faculdades", "Faculdade de Ciencias", "Faculdade de Ciencias Sociais", "Faculdade de Engenharia", "Faculdade de Medicina", "Faculdade de Economia", "Faculdade de Letras", "Faculdade de Direito", "ISCISA", "ESHOTUR" }));
        fau1Cand.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                fau1CandItemStateChanged(evt);
            }
        });
        fau1Cand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fau1CandActionPerformed(evt);
            }
        });

        generoCand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Genero", "M", "F" }));

        jCombBox_numOp.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Nº de Opçoes", "1", "2" }));
        jCombBox_numOp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCombBox_numOpActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(160, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(turno1Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(op1Cand, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(fau1Cand, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 157, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(turno2Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(op2Cand, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(fau2Cand, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(emailCand, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(telCand))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel6)
                            .addGap(18, 18, 18)
                            .addComponent(idCand, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel3)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(dataCand, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(generoCand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(nomeCand, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jCombBox_numOp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(161, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(nomeCand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dataCand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(idCand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(generoCand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(emailCand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(telCand, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jCombBox_numOp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(fau1Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(op1Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(turno1Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(fau2Cand)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(turno2Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(op2Cand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );

        btn_editarCand.setBackground(new java.awt.Color(153, 153, 255));
        btn_editarCand.setText("Editar");
        btn_editarCand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_editarCandActionPerformed(evt);
            }
        });

        btn_novo.setBackground(new java.awt.Color(153, 153, 255));
        btn_novo.setText("Novo");
        btn_novo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_novoActionPerformed(evt);
            }
        });

        btn_salvarCand.setBackground(new java.awt.Color(153, 153, 255));
        btn_salvarCand.setText("Salvar");
        btn_salvarCand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salvarCandActionPerformed(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Cadidatos Registados"));

        tbl_cand_listar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nº Interno", "Nome Completo", "Genero", "Opcao", "D. Nasc", "Telemovel", "Email", "Documento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, true, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tbl_cand_listar);
        if (tbl_cand_listar.getColumnModel().getColumnCount() > 0) {
            tbl_cand_listar.getColumnModel().getColumn(0).setPreferredWidth(10);
            tbl_cand_listar.getColumnModel().getColumn(1).setPreferredWidth(100);
            tbl_cand_listar.getColumnModel().getColumn(2).setPreferredWidth(10);
            tbl_cand_listar.getColumnModel().getColumn(3).setPreferredWidth(5);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 868, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(btn_cancelarCand)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_novo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_candidatarCand))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(btn_editarCand, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_salvarCand)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_candidatarCand)
                        .addComponent(btn_novo))
                    .addComponent(btn_cancelarCand))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_editarCand)
                    .addComponent(btn_salvarCand)))
        );

        jTabbedPane1.addTab("Cadastar", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 8, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nomeCandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomeCandActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomeCandActionPerformed

    private void btn_novoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_novoActionPerformed
        
        nomeCand.setText("");
        idCand.setText("");
        dataCand.setText("");
        emailCand.setText("");
        telCand.setText("");
        
        
        btn_candidatarCand.setEnabled(true);
        btn_cancelarCand.setEnabled(true);
        
    }//GEN-LAST:event_btn_novoActionPerformed

    private void btn_cancelarCandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelarCandActionPerformed
       
        nomeCand.setText("");
        idCand.setText("");
        dataCand.setText("");
        emailCand.setText("");
        telCand.setText("");
        
        
    }//GEN-LAST:event_btn_cancelarCandActionPerformed

    private void telCandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telCandActionPerformed
       
    }//GEN-LAST:event_telCandActionPerformed

    private void btn_candidatarCandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_candidatarCandActionPerformed
      
        if(nomeCand.getText()=="" ||idCand.getText()=="" || dataCand.getText()==""|| emailCand.getText()=="" ||telCand.getText()=="" ||
                jCombBox_numOp.getSelectedItem().toString()=="Nº de Opções" || (jCombBox_numOp.getSelectedItem().toString()=="1") && (fau1Cand.getSelectedItem().toString()=="Faculdades" || turno1Cand.getSelectedItem()=="Turno") || 
                (jCombBox_numOp.getSelectedItem().toString()=="2") && (fau2Cand.getSelectedItem().toString()=="Faculdades" || turno2Cand.getSelectedItem()=="Turno")){
        
                JOptionPane.showMessageDialog(null, "Por favor,priencha todos os Campos...");
            
        }else{
        
        int tel= Integer.parseInt(telCand.getText());
        int numOp=Integer.parseInt(jCombBox_numOp.getSelectedItem().toString());
        Candidato C = new Candidato(acess.getNumeroInterno(),nomeCand.getText(),generoCand.getSelectedItem().toString().charAt(0),numOp,dataCand.getText(),tel,emailCand.getText(),idCand.getText());
        listaCand.add(C);
        carregarTabela();
        nomeCand.setText("");
        idCand.setText("");
        dataCand.setText("");
        emailCand.setText("");
        telCand.setText(""); 
        
            try {
                EscreverFc(C);
            } catch (IOException ex) {
                Logger.getLogger(InsCandidato.class.getName()).log(Level.SEVERE, null, ex);
            }
        
        try {
            lerFc();
        } catch (IOException ex) {
            Logger.getLogger(InsCandidato.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(InsCandidato.class.getName()).log(Level.SEVERE, null, ex);
        }
        
       
        }
    }//GEN-LAST:event_btn_candidatarCandActionPerformed

    private void btn_editarCandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editarCandActionPerformed
        
       
       
    }//GEN-LAST:event_btn_editarCandActionPerformed

    private void btn_salvarCandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_salvarCandActionPerformed
        

    }//GEN-LAST:event_btn_salvarCandActionPerformed

    private void jCombBox_numOpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCombBox_numOpActionPerformed
        int numOp=Integer.parseInt(jCombBox_numOp.getSelectedItem().toString());
        if(numOp==1){
            fau1Cand.setVisible(true);
            turno1Cand.setVisible(true);
            op1Cand.setVisible(true);
            jCombBox_numOp.setVisible(false);
            btn_cancelarCand.setVisible(true);
        }else if(numOp==2){
            fau1Cand.setVisible(true);
            turno1Cand.setVisible(true);
            op1Cand.setVisible(true);
            
            fau2Cand.setVisible(true);
            turno2Cand.setVisible(true);
            op2Cand.setVisible(true);
            
            jCombBox_numOp.setVisible(false);
            btn_cancelarCand.setVisible(true);
        }
          
    }//GEN-LAST:event_jCombBox_numOpActionPerformed

    private void op1CandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_op1CandActionPerformed
       
    }//GEN-LAST:event_op1CandActionPerformed

    private void fau1CandItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_fau1CandItemStateChanged
       if(evt.getStateChange()==ItemEvent.SELECTED){
           if(this.fau1Cand.getSelectedIndex()>0){
               this.op1Cand.setModel(new DefaultComboBoxModel(getCursos(this.fau1Cand.getSelectedItem().toString())));
           }
       }
    }//GEN-LAST:event_fau1CandItemStateChanged

    private void fau1CandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fau1CandActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_fau1CandActionPerformed

    public String[] getCursos(String fau){
        String[] cursos = null;
        if(fau.equals("Faculdade de Ciencias")){
            cursos= new String[9];
            cursos[0]="Ciencia da Computacao";
            cursos[1]="Biologia";
            cursos[2]="Engenharia Geografica";
            cursos[3]="Física";
            cursos[4]="Geofísica";
            cursos[5]="Geologia";
            cursos[6]="Matematica";
            cursos[7]="Meteorologia";
            cursos[8]="Química";   
        }
        if(fau.equals("Faculdade de Ciencias Sociais")){
            cursos= new String[7];
            cursos[0]="Antropologia";
            cursos[1]="Ciencia Politica";
            cursos[2]="Geodemografia";
            cursos[3]="Historia";
            cursos[4]="Psicologia";
            cursos[5]="Sociologia";
            cursos[6]="Gestão e Adm. Publica";
              
        }
         if(fau.equals("Faculdade de Medicina")){
            cursos= new String[1];
            cursos[0]="Medicina";
               
        }
         if(fau.equals("Faculdade de Letras")){
            cursos= new String[6];
            cursos[0]="Filosofia";
            cursos[1]="Linguas e Literaturas Africanas";
            cursos[2]="Linguas e Literaturas em Língua Francesa";
            cursos[3]="Linguas e Literaturas em Língua Inglesa";
            cursos[4]="Linguas e Literaturas em Língua Portuguesa";
            cursos[5]="Secretariado Executivo e C. Empresarial";
               
        }
         if(fau.equals("Faculdade de Engenharia")){
            cursos= new String[8]; 
            cursos[0]="Arquitectura";
            cursos[1]="Egenharia Electroníca e Telecomunicação";
            cursos[2]="Egenharia Electrotecnia";
            cursos[3]="Egenharia Informatica";
            cursos[4]="Egenharia Mecanica";
            cursos[5]="Egenharia de Minas";
            cursos[6]="Egenharia Química";
            cursos[7]="Egenharia de Petroleo";
            cursos[7]="Construção Civil";
            
        }
         
        if(fau.equals("Faculdade de Economia")){
            cursos= new String[5];
            cursos[0]="Contabilidade e Administração";
            cursos[1]="Contabilidade e Auditoria";
            cursos[2]="Economia";
            cursos[3]="Gestão de Empresas";
            cursos[4]="Gestão Financeira";
        } 
        if(fau.equals("Faculdade de Direito")){
            cursos= new String[1];
            cursos[0]="Direito";
              
        }
        if(fau.equals("ISCISA")){
            cursos= new String[5];
            cursos[0]="Ciencia de Enfermagem";
            cursos[1]="Ciencias Farmaceuticas";
            cursos[2]="Analise Clínicas e Saude Publica";
            cursos[3]="Psicologia Clínica";
            cursos[4]="Psicologia Escolar";
              
        } 
        if(fau.equals("ESHOTUR")){
            cursos= new String[1];
            cursos[0]="Gestão de Turiismo";
              
        } 
        return cursos;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancelarCand;
    private javax.swing.JButton btn_candidatarCand;
    private javax.swing.JButton btn_editarCand;
    private javax.swing.JButton btn_novo;
    private javax.swing.JButton btn_salvarCand;
    private javax.swing.JTextField dataCand;
    private javax.swing.JTextField emailCand;
    private javax.swing.JComboBox fau1Cand;
    private javax.swing.JComboBox fau2Cand;
    private javax.swing.JComboBox generoCand;
    private javax.swing.JTextField idCand;
    private javax.swing.JComboBox jCombBox_numOp;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField nomeCand;
    private javax.swing.JComboBox op1Cand;
    private javax.swing.JComboBox op2Cand;
    private javax.swing.JTable tbl_cand_listar;
    private javax.swing.JTextField telCand;
    private javax.swing.JComboBox turno1Cand;
    private javax.swing.JComboBox turno2Cand;
    // End of variables declaration//GEN-END:variables

    
}
