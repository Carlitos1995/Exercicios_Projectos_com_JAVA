
package universidade;

import javax.swing.JOptionPane;


public class FuncionarioLogin extends javax.swing.JInternalFrame {

    
    public String login;
    public String senha;
    public FuncionarioLogin() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PainelLoginFunci = new javax.swing.JDesktopPane();
        txtsenha = new javax.swing.JPasswordField();
        btn_Funcio_Login = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtlogin = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setClosable(true);
        setTitle("loginFuncionario");

        PainelLoginFunci.setBackground(new java.awt.Color(153, 153, 255));

        btn_Funcio_Login.setText("Entrar");
        btn_Funcio_Login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Funcio_LoginActionPerformed(evt);
            }
        });

        jLabel1.setText("Nome");

        jLabel2.setText("Senha");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/user.png"))); // NOI18N

        PainelLoginFunci.setLayer(txtsenha, javax.swing.JLayeredPane.DEFAULT_LAYER);
        PainelLoginFunci.setLayer(btn_Funcio_Login, javax.swing.JLayeredPane.DEFAULT_LAYER);
        PainelLoginFunci.setLayer(jLabel1, javax.swing.JLayeredPane.DEFAULT_LAYER);
        PainelLoginFunci.setLayer(txtlogin, javax.swing.JLayeredPane.DEFAULT_LAYER);
        PainelLoginFunci.setLayer(jLabel2, javax.swing.JLayeredPane.DEFAULT_LAYER);
        PainelLoginFunci.setLayer(jLabel3, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout PainelLoginFunciLayout = new javax.swing.GroupLayout(PainelLoginFunci);
        PainelLoginFunci.setLayout(PainelLoginFunciLayout);
        PainelLoginFunciLayout.setHorizontalGroup(
            PainelLoginFunciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelLoginFunciLayout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addGroup(PainelLoginFunciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_Funcio_Login)
                    .addGroup(PainelLoginFunciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(PainelLoginFunciLayout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtlogin, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(PainelLoginFunciLayout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtsenha))))
                .addContainerGap(97, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PainelLoginFunciLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(139, 139, 139))
        );
        PainelLoginFunciLayout.setVerticalGroup(
            PainelLoginFunciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelLoginFunciLayout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PainelLoginFunciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtlogin, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(PainelLoginFunciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtsenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_Funcio_Login)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PainelLoginFunci, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PainelLoginFunci, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_Funcio_LoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Funcio_LoginActionPerformed
        
        if(txtlogin.getText().equals("funcio") && txtsenha.getText().equals("123")){
            login=txtlogin.getText();
            senha=txtsenha.getText();
            this.dispose();
        }else{
            JOptionPane.showMessageDialog(null,"Dados Informados Incorreto,Volte a tentar...");
        }
    }//GEN-LAST:event_btn_Funcio_LoginActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane PainelLoginFunci;
    private javax.swing.JButton btn_Funcio_Login;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txtlogin;
    private javax.swing.JPasswordField txtsenha;
    // End of variables declaration//GEN-END:variables
}
