/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package universidade;

/**
 *
 * @author GILBERTO FERREIRA
 */
public class SisAdmin extends javax.swing.JInternalFrame {

    /**
     * Creates new form SisAdmin
     */
    FuncionarioLogin f= new FuncionarioLogin();
    
    public SisAdmin() {
        initComponents();
        FuncionarioLogin acessoF= new FuncionarioLogin();
        painel_Adm.add(acessoF);
        acessoF.setVisible(true);
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painel_Adm = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuAdm = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jListarCursos = new javax.swing.JMenuItem();
        jCadCursos = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        jListarFuncio = new javax.swing.JMenuItem();
        jRegisFuncio = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        jListarCandi = new javax.swing.JMenuItem();
        jCadCandi = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        jFauFC = new javax.swing.JMenuItem();
        jFauCS = new javax.swing.JMenuItem();
        jFauEng = new javax.swing.JMenuItem();
        jFauMedi = new javax.swing.JMenuItem();
        jFauDir = new javax.swing.JMenuItem();
        jFauEco = new javax.swing.JMenuItem();
        jFauIscisa = new javax.swing.JMenuItem();
        jFauEshotur = new javax.swing.JMenuItem();
        jMenu6 = new javax.swing.JMenu();

        setClosable(true);

        painel_Adm.setBackground(new java.awt.Color(153, 153, 255));

        javax.swing.GroupLayout painel_AdmLayout = new javax.swing.GroupLayout(painel_Adm);
        painel_Adm.setLayout(painel_AdmLayout);
        painel_AdmLayout.setHorizontalGroup(
            painel_AdmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1072, Short.MAX_VALUE)
        );
        painel_AdmLayout.setVerticalGroup(
            painel_AdmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 794, Short.MAX_VALUE)
        );

        menuAdm.setText("Menu");

        jMenu2.setText("Cursos");

        jListarCursos.setText("Lista de Cursos");
        jMenu2.add(jListarCursos);

        jCadCursos.setText("Cadastrar Cursos");
        jMenu2.add(jCadCursos);

        menuAdm.add(jMenu2);

        jMenu3.setText("Funcionarios");
        jMenu3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu3ActionPerformed(evt);
            }
        });

        jListarFuncio.setText("Lista de Funcionarios");
        jListarFuncio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jListarFuncioActionPerformed(evt);
            }
        });
        jMenu3.add(jListarFuncio);

        jRegisFuncio.setText("Registar Funcionarios");
        jRegisFuncio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRegisFuncioActionPerformed(evt);
            }
        });
        jMenu3.add(jRegisFuncio);

        menuAdm.add(jMenu3);

        jMenu4.setText("Candidatos");

        jListarCandi.setText("Listas de Candidatos");
        jListarCandi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jListarCandiActionPerformed(evt);
            }
        });
        jMenu4.add(jListarCandi);

        jCadCandi.setText("Cadastrar Candidatos");
        jCadCandi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCadCandiActionPerformed(evt);
            }
        });
        jMenu4.add(jCadCandi);

        menuAdm.add(jMenu4);

        jMenu5.setText("Organismos");

        jFauFC.setText("Faculdade de Ciencias");
        jMenu5.add(jFauFC);

        jFauCS.setText("Faculdade de Ciencias Sociais");
        jMenu5.add(jFauCS);

        jFauEng.setText("Faculdade de Engenharia");
        jMenu5.add(jFauEng);

        jFauMedi.setText("Faculdade de Medicina");
        jFauMedi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jFauMediActionPerformed(evt);
            }
        });
        jMenu5.add(jFauMedi);

        jFauDir.setText("Faculdade de Direito");
        jMenu5.add(jFauDir);

        jFauEco.setText("Faculdade de Economia");
        jMenu5.add(jFauEco);

        jFauIscisa.setText("ISCISA");
        jMenu5.add(jFauIscisa);

        jFauEshotur.setText("ESHOTUR");
        jMenu5.add(jFauEshotur);

        menuAdm.add(jMenu5);

        jMenu6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/information.png"))); // NOI18N
        jMenu6.setText("Sobre");
        menuAdm.add(jMenu6);

        jMenuBar1.add(menuAdm);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painel_Adm)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painel_Adm)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jFauMediActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jFauMediActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jFauMediActionPerformed

    private void jCadCandiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCadCandiActionPerformed
        
        InsCandidato acessoCadCand=new InsCandidato();
        painel_Adm.add(acessoCadCand);
        acessoCadCand.setVisible(true);
    }//GEN-LAST:event_jCadCandiActionPerformed

    private void jRegisFuncioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRegisFuncioActionPerformed
        // TODO add your handling code here:
        CadastrarFuncionario cd= new CadastrarFuncionario();
        painel_Adm.add(cd);
        cd.setVisible(true);
    }//GEN-LAST:event_jRegisFuncioActionPerformed

    private void jListarFuncioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jListarFuncioActionPerformed
        // TODO add your handling code here:
        listarFuncionarios lf = new listarFuncionarios();
        painel_Adm.add(lf);
        lf.setVisible(true);
    }//GEN-LAST:event_jListarFuncioActionPerformed

    private void jListarCandiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jListarCandiActionPerformed
        // TODO add your handling code here:
        listarCandidatos lc= new listarCandidatos();
        painel_Adm.add(lc);
        lc.setVisible(true);
    }//GEN-LAST:event_jListarCandiActionPerformed

    private void jMenu3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenu3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem jCadCandi;
    private javax.swing.JMenuItem jCadCursos;
    private javax.swing.JMenuItem jFauCS;
    private javax.swing.JMenuItem jFauDir;
    private javax.swing.JMenuItem jFauEco;
    private javax.swing.JMenuItem jFauEng;
    private javax.swing.JMenuItem jFauEshotur;
    private javax.swing.JMenuItem jFauFC;
    private javax.swing.JMenuItem jFauIscisa;
    private javax.swing.JMenuItem jFauMedi;
    private javax.swing.JMenuItem jListarCandi;
    private javax.swing.JMenuItem jListarCursos;
    private javax.swing.JMenuItem jListarFuncio;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jRegisFuncio;
    private javax.swing.JMenu menuAdm;
    private javax.swing.JDesktopPane painel_Adm;
    // End of variables declaration//GEN-END:variables
}
