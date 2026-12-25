
package universidade;


public class Principal extends javax.swing.JFrame {


    public Principal() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painel_Principal = new javax.swing.JDesktopPane();
        btn_Reitoria_p = new javax.swing.JButton();
        btn_SubTec_p = new javax.swing.JButton();
        btn_Funcio_p = new javax.swing.JButton();
        btn_cadidato_p = new javax.swing.JButton();
        btn_sair_p = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        painel_Principal.setBackground(new java.awt.Color(153, 153, 255));

        btn_Reitoria_p.setBackground(new java.awt.Color(153, 153, 255));
        btn_Reitoria_p.setText("REITORIA");
        btn_Reitoria_p.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Reitoria_pActionPerformed(evt);
            }
        });

        btn_SubTec_p.setBackground(new java.awt.Color(153, 153, 255));
        btn_SubTec_p.setText("SUB. TECNOLOGICA");
        btn_SubTec_p.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SubTec_pActionPerformed(evt);
            }
        });

        btn_Funcio_p.setBackground(new java.awt.Color(153, 153, 255));
        btn_Funcio_p.setText("FUNCIONARIO");
        btn_Funcio_p.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Funcio_pActionPerformed(evt);
            }
        });

        btn_cadidato_p.setBackground(new java.awt.Color(153, 153, 255));
        btn_cadidato_p.setText("CANDIDATO");
        btn_cadidato_p.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cadidato_pActionPerformed(evt);
            }
        });

        btn_sair_p.setBackground(new java.awt.Color(153, 153, 255));
        btn_sair_p.setText("SAIR");
        btn_sair_p.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_sair_pActionPerformed(evt);
            }
        });

        painel_Principal.setLayer(btn_Reitoria_p, javax.swing.JLayeredPane.DEFAULT_LAYER);
        painel_Principal.setLayer(btn_SubTec_p, javax.swing.JLayeredPane.DEFAULT_LAYER);
        painel_Principal.setLayer(btn_Funcio_p, javax.swing.JLayeredPane.DEFAULT_LAYER);
        painel_Principal.setLayer(btn_cadidato_p, javax.swing.JLayeredPane.DEFAULT_LAYER);
        painel_Principal.setLayer(btn_sair_p, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout painel_PrincipalLayout = new javax.swing.GroupLayout(painel_Principal);
        painel_Principal.setLayout(painel_PrincipalLayout);
        painel_PrincipalLayout.setHorizontalGroup(
            painel_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painel_PrincipalLayout.createSequentialGroup()
                .addContainerGap(253, Short.MAX_VALUE)
                .addGroup(painel_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_SubTec_p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_sair_p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_cadidato_p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_Funcio_p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_Reitoria_p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(207, Short.MAX_VALUE))
        );
        painel_PrincipalLayout.setVerticalGroup(
            painel_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painel_PrincipalLayout.createSequentialGroup()
                .addContainerGap(126, Short.MAX_VALUE)
                .addComponent(btn_Reitoria_p)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_SubTec_p)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Funcio_p)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_cadidato_p)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_sair_p)
                .addContainerGap(161, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painel_Principal)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painel_Principal, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_Funcio_pActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Funcio_pActionPerformed
        
        SisAdmin acesso=new SisAdmin();
        painel_Principal.add(acesso);
        acesso.setVisible(true);
    }//GEN-LAST:event_btn_Funcio_pActionPerformed

    private void btn_cadidato_pActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cadidato_pActionPerformed
        SisAluno acessoAluno=new SisAluno();
        painel_Principal.add(acessoAluno);
        acessoAluno.setVisible(true);
    }//GEN-LAST:event_btn_cadidato_pActionPerformed

    private void btn_sair_pActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sair_pActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btn_sair_pActionPerformed

    private void btn_Reitoria_pActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Reitoria_pActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_btn_Reitoria_pActionPerformed

    private void btn_SubTec_pActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SubTec_pActionPerformed
        // TODO add your handling code here:
       
    }//GEN-LAST:event_btn_SubTec_pActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Funcio_p;
    private javax.swing.JButton btn_Reitoria_p;
    private javax.swing.JButton btn_SubTec_p;
    private javax.swing.JButton btn_cadidato_p;
    private javax.swing.JButton btn_sair_p;
    private javax.swing.JDesktopPane painel_Principal;
    // End of variables declaration//GEN-END:variables
}
