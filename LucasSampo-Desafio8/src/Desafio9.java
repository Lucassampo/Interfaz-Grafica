/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class Desafio9 extends javax.swing.JPanel {
    
    private Double acumulado = null;
    private String operadorPendiente = null;
    private boolean limpiarAlEscribir = false;
    
    public Desafio9() {
        initComponents();
        txtResultado.setText("0");
    }
    
    private void escribirNumero(int n) {
        String actual = txtResultado.getText().trim();
        if (limpiarAlEscribir || actual.equals("0") || actual.equalsIgnoreCase("Resultado")) {
            txtResultado.setText(String.valueOf(n));
            limpiarAlEscribir = false;
        } else {
            txtResultado.setText(actual + n);
        }
    }
    
    private void aplicarOperacion(String operador) {
        try {
            double valorActual = Double.parseDouble(txtResultado.getText().trim());
            if (acumulado == null) {
                acumulado = valorActual;
            } else if (operadorPendiente != null) {
                switch (operadorPendiente) {
                    case "+": acumulado += valorActual; break;
                    case "-": acumulado -= valorActual; break;
                    case "*": acumulado *= valorActual; break;
                    case "/":
                        if (valorActual == 0) {
                            javax.swing.JOptionPane.showMessageDialog(
                                this, "No se puede dividir por cero.",
                                "Error", javax.swing.JOptionPane.ERROR_MESSAGE
                            );
                            limpiarDisplay();
                            return;
                        }
                        acumulado /= valorActual;
                        break;
                }
            }
            txtResultado.setText(quitarCeros(acumulado));
            operadorPendiente = operador;
            limpiarAlEscribir = true; // el próximo dígito reemplaza el display
        } catch (NumberFormatException ex) {
            limpiarDisplay();
        }
    }
    
     private String quitarCeros(double v) {
        String s = String.valueOf(v);
        if (s.endsWith(".0")) s = s.substring(0, s.length() - 2);
        return s;
    }
    
    private void limpiarDisplay() {
        txtResultado.setText("0");
        acumulado = null;
        operadorPendiente = null;
        limpiarAlEscribir = false;
    }

    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtResultado = new java.awt.TextField();
        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();
        btn3 = new javax.swing.JButton();
        btn4 = new javax.swing.JButton();
        btn5 = new javax.swing.JButton();
        btn6 = new javax.swing.JButton();
        btn7 = new javax.swing.JButton();
        btn8 = new javax.swing.JButton();
        btn9 = new javax.swing.JButton();
        btnSuma = new java.awt.Button();
        btnResta = new java.awt.Button();
        btnMultiplicacion = new java.awt.Button();
        btnDivision = new java.awt.Button();
        btn0 = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtResultado.setText("Resultado");
        add(txtResultado, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 50, 80, 30));

        btn1.setText("1");
        btn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1ActionPerformed(evt);
            }
        });
        add(btn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 80, 40));

        btn2.setText("2");
        btn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2ActionPerformed(evt);
            }
        });
        add(btn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, 80, 40));

        btn3.setText("3");
        btn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3ActionPerformed(evt);
            }
        });
        add(btn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 110, 80, 40));

        btn4.setText("4");
        btn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4ActionPerformed(evt);
            }
        });
        add(btn4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 80, 40));

        btn5.setText("5");
        btn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn5ActionPerformed(evt);
            }
        });
        add(btn5, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 160, 80, 40));

        btn6.setText("6");
        btn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn6ActionPerformed(evt);
            }
        });
        add(btn6, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 160, 80, 40));

        btn7.setText("7");
        btn7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn7ActionPerformed(evt);
            }
        });
        add(btn7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 80, 40));

        btn8.setText("8");
        btn8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn8ActionPerformed(evt);
            }
        });
        add(btn8, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 80, 40));

        btn9.setText("9");
        btn9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn9ActionPerformed(evt);
            }
        });
        add(btn9, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 210, 80, 40));

        btnSuma.setLabel("+");
        btnSuma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSumaActionPerformed(evt);
            }
        });
        add(btnSuma, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 320, 40, -1));

        btnResta.setLabel("-");
        btnResta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestaActionPerformed(evt);
            }
        });
        add(btnResta, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 320, 40, -1));

        btnMultiplicacion.setLabel("*");
        btnMultiplicacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultiplicacionActionPerformed(evt);
            }
        });
        add(btnMultiplicacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 320, 40, -1));

        btnDivision.setLabel("/");
        btnDivision.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDivisionActionPerformed(evt);
            }
        });
        add(btnDivision, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 320, 40, -1));

        btn0.setText("0");
        btn0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn0ActionPerformed(evt);
            }
        });
        add(btn0, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 260, 80, 40));
    }// </editor-fold>//GEN-END:initComponents

    private void btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1ActionPerformed
        escribirNumero(1);
    }//GEN-LAST:event_btn1ActionPerformed

    private void btn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn6ActionPerformed
        escribirNumero(6);
    }//GEN-LAST:event_btn6ActionPerformed

    private void btn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2ActionPerformed
        escribirNumero(2);
    }//GEN-LAST:event_btn2ActionPerformed

    private void btn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3ActionPerformed
        escribirNumero(3);
    }//GEN-LAST:event_btn3ActionPerformed

    private void btn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn4ActionPerformed
        escribirNumero(4);
    }//GEN-LAST:event_btn4ActionPerformed

    private void btn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn5ActionPerformed
        escribirNumero(5);
    }//GEN-LAST:event_btn5ActionPerformed

    private void btn7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn7ActionPerformed
        escribirNumero(7);
    }//GEN-LAST:event_btn7ActionPerformed

    private void btn8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn8ActionPerformed
        escribirNumero(8);
    }//GEN-LAST:event_btn8ActionPerformed

    private void btn9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn9ActionPerformed
        escribirNumero(9);
    }//GEN-LAST:event_btn9ActionPerformed

    private void btn0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn0ActionPerformed
       escribirNumero(0);
    }//GEN-LAST:event_btn0ActionPerformed

    private void btnSumaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSumaActionPerformed
        aplicarOperacion("+");
    }//GEN-LAST:event_btnSumaActionPerformed

    private void btnRestaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestaActionPerformed
        aplicarOperacion("-");
    }//GEN-LAST:event_btnRestaActionPerformed

    private void btnMultiplicacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMultiplicacionActionPerformed
        aplicarOperacion("*");
    }//GEN-LAST:event_btnMultiplicacionActionPerformed

    private void btnDivisionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDivisionActionPerformed
        aplicarOperacion("/");
    }//GEN-LAST:event_btnDivisionActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn0;
    private javax.swing.JButton btn1;
    private javax.swing.JButton btn2;
    private javax.swing.JButton btn3;
    private javax.swing.JButton btn4;
    private javax.swing.JButton btn5;
    private javax.swing.JButton btn6;
    private javax.swing.JButton btn7;
    private javax.swing.JButton btn8;
    private javax.swing.JButton btn9;
    private java.awt.Button btnDivision;
    private java.awt.Button btnMultiplicacion;
    private java.awt.Button btnResta;
    private java.awt.Button btnSuma;
    private java.awt.TextField txtResultado;
    // End of variables declaration//GEN-END:variables
}
