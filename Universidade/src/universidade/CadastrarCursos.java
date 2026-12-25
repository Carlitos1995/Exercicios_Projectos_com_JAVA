
package universidade;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;


public class CadastrarCursos extends javax.swing.JInternalFrame {

      Curso acess=new Curso();
      ArrayList <Curso> ListaCurso;
    /**
     * Creates new form CadastrarCursos
     */
    public void carregarTabelaCurso(){
        DefaultTableModel modelo= new DefaultTableModel(new Object[]{"\"codInterno","nome","sigla","turno"},0);
        
          for(int i=0;i<ListaCurso.size();i++){
            modelo.addRow(new Object[]{ListaCurso.get(i).getCodInterno(),ListaCurso.get(i).getNome(),ListaCurso.get(i).getSigla(),ListaCurso.get(i).getTurno()});
        } 
        tabelaCurso.setModel(modelo);
    
    }
    
    
    public CadastrarCursos() {
        initComponents();
        ListaCurso=new ArrayList<>();
        
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaCurso = new javax.swing.JTable();
        btn_Cadastrar = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setBackground(new java.awt.Color(153, 153, 255));
        setClosable(true);

        tabelaCurso.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "Ciencia da Computação", "CC", "", "Faculdade de Ciencias", null, null},
                {null, "Engenharia Geografica", "EG", null, "Faculdade de Ciencias", null, null},
                {null, "Fisíca", "Fis", null, "Faculdade de Ciencias", null, null},
                {null, "Geofisica", "Geo", null, "Faculdade de Ciencias", null, null},
                {null, "Geologia", null, null, "Faculdade de Ciencias", null, null},
                {null, "Matematica", "Mat", null, "Faculdade de Ciencias", null, null},
                {null, "Meteorologia", "Met", null, "Faculdade de Ciencias", null, null},
                {null, "Química", "Qui", null, "Faculdade de Ciencias", null, null},
                {null, "Biologia", "Bio", null, "Faculdade de Ciencias", null, null},
                {null, "Antropologia", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Ciencia Politica", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Comunicação Social", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Geodemografia", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Historia", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Psicologia", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Sociologia", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Gestão A. Publica", null, null, "Faculdade de Ciencias Socias", null, null},
                {null, "Direito", "Dir", null, "Faculdade de Direito", null, null},
                {null, "Contablidade e Administração", null, null, "Faculdade de Economia", null, null},
                {null, "Contablidade e Auditoria", null, null, "Faculdade de Economia", null, null},
                {null, "Economia", null, null, "Faculdade de Economia", null, null},
                {null, "Gestão de Empresas", null, null, "Faculdade de Economia", null, null},
                {null, "Gestão Financeira", null, null, "Faculdade de Economia", null, null},
                {null, "Arquitetura", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia Civil", null, null, "Faculdade de Engenharia", null, null},
                {null, "Eng. Electronica e Telecomunicacao", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia Electrotecnia", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia Informatica", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia Mecanica", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia de Minas", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia Química", null, null, "Faculdade de Engenharia", null, null},
                {null, "Engenharia de Petroleo", null, null, "Faculdade de Engenharia", null, null},
                {null, "Filosofia", null, null, "Faculdade de Letras", null, null},
                {null, "Linguas e L. Africanas", null, null, "Faculdade de Letras", null, null},
                {null, "Língua e L. em Língua Francesa", null, null, "Faculdade de Letras", null, null},
                {null, "Língua e L. em Língua Inglesa", null, null, "Faculdade de Letras", null, null},
                {null, "Língua e L. em Língua Portuguesa", null, null, "Faculdade de Letras", null, null},
                {null, "Secretariado Executivo e Comunicacao Empresarial", null, null, "Faculdade de Letras", null, null},
                {null, "Medicina", null, null, "Faculdade de Medicina", null, null},
                {null, "Ciencias de Enfermagem", null, null, "ISCISA", null, null},
                {null, "Ciencias Farmaceuticas", null, null, "ISCISA", null, null},
                {null, "Analises Clínicas e Saude Publica", null, null, "ISCISA", null, null},
                {null, "Psicologia Clínica", null, null, "ISCISA", null, null},
                {null, "Psicologia Escolar", null, null, "ISCISA", null, null},
                {null, "Gestão de Turismo", null, null, "ESHOTUR", null, null}
            },
            new String [] {
                "Cod.Interno", "Curso", "Sigla", "Area Formação", "Organismo", "Data ", "Escolha"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabelaCurso);
        if (tabelaCurso.getColumnModel().getColumnCount() > 0) {
            tabelaCurso.getColumnModel().getColumn(0).setPreferredWidth(20);
            tabelaCurso.getColumnModel().getColumn(1).setPreferredWidth(50);
            tabelaCurso.getColumnModel().getColumn(2).setPreferredWidth(5);
            tabelaCurso.getColumnModel().getColumn(3).setPreferredWidth(30);
            tabelaCurso.getColumnModel().getColumn(4).setPreferredWidth(40);
            tabelaCurso.getColumnModel().getColumn(5).setPreferredWidth(10);
        }

        btn_Cadastrar.setBackground(new java.awt.Color(153, 153, 255));
        btn_Cadastrar.setText("Cadastrar");
        btn_Cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CadastrarActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(153, 153, 255));
        jButton2.setText("Cancelar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(153, 153, 255));
        jButton4.setText("Marca Tudo");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 653, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_Cadastrar)
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addComponent(jButton4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Cadastrar)
                    .addComponent(jButton2)
                    .addComponent(jButton4)))
        );

        jTabbedPane1.addTab("Lista de Cursos", jPanel1);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Cursos Cadastrados"));

        jTable3.setBackground(new java.awt.Color(153, 153, 255));
        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod. Interno", "Curso", "Sigla", "Area de Formação", "Organismo", "Data"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(jTable3);
        if (jTable3.getColumnModel().getColumnCount() > 0) {
            jTable3.getColumnModel().getColumn(0).setPreferredWidth(20);
            jTable3.getColumnModel().getColumn(1).setPreferredWidth(50);
            jTable3.getColumnModel().getColumn(2).setPreferredWidth(5);
            jTable3.getColumnModel().getColumn(3).setPreferredWidth(40);
            jTable3.getColumnModel().getColumn(4).setPreferredWidth(30);
            jTable3.getColumnModel().getColumn(5).setPreferredWidth(10);
        }

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
        );

        jButton3.setBackground(new java.awt.Color(153, 153, 255));
        jButton3.setText("Eliminar");

        jButton5.setBackground(new java.awt.Color(153, 153, 255));
        jButton5.setText("Eliminar Tudo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jButton3)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTabbedPane1))
                        .addContainerGap(15, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTabbedPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(jButton5))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void btn_CadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CadastrarActionPerformed
        // TODO add your handling code here:
        
        
    }//GEN-LAST:event_btn_CadastrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Cadastrar;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable tabelaCurso;
    // End of variables declaration//GEN-END:variables
}
