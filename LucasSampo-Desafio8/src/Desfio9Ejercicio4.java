/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Desfio9Ejercicio4 extends javax.swing.JFrame {
    
    public Desfio9Ejercicio4() {
        initComponents();
        setTitle("Ejercicio 4 - Validación de Edad");
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtEdad = new javax.swing.JTextField();
        btnComprobar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txtEdad.setText("Edad");
        txtEdad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEdadActionPerformed(evt);
            }
        });

        btnComprobar.setText("Comprobar");
        btnComprobar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComprobarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(btnComprobar)))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnComprobar)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnComprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprobarActionPerformed
        validarEdad();
    }//GEN-LAST:event_btnComprobarActionPerformed

    private void txtEdadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEdadActionPerformed
        validarEdad();
    }//GEN-LAST:event_txtEdadActionPerformed

    private void validarEdad() {
    String input = txtEdad.getText().trim();

    // Si dejaste "Edad" como texto inicial, tratá eso como vacío
    if (input.isEmpty() || input.equalsIgnoreCase("Edad")) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Por favor, ingresá tu edad.",
            "Campo vacío",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
        txtEdad.requestFocus();
        return;
    }

    try {
        int edad = Integer.parseInt(input);

        if (edad < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "La edad no puede ser negativa.",
                "Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            txtEdad.requestFocus();
            return;
        }

        if (edad < 18) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Debés ser mayor de 18.",
                "Acceso denegado",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        } else {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "¡Bienvenido/a!",
                "Acceso permitido",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
            );
        }
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Ingresá un número válido para la edad.",
            "Error de formato",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
        txtEdad.requestFocus();
    }
}

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Desfio9Ejercicio4().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnComprobar;
    private javax.swing.JTextField txtEdad;
    // End of variables declaration//GEN-END:variables
}
