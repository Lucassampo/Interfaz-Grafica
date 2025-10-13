/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Usuario
 */

import javax.swing.JOptionPane;
public class Desafio9Ejercicio3 extends javax.swing.JFrame {

    public Desafio9Ejercicio3() {
        initComponents();
        setTitle("Ejercicio 3 - Selector de Lenguajes");
        setLocationRelativeTo(null);
        
        jLenguaje.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        
        jLenguaje.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) { // doble clic
                    int index = jLenguaje.locationToIndex(evt.getPoint());
                    if (index >= 0) {
                        String lenguaje = jLenguaje.getModel().getElementAt(index);
                        mostrarInfoLenguaje(lenguaje);
                    }
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jLenguaje = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLenguaje.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "C#", "JavaScript", "Python", "Java" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jLenguaje);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(81, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void mostrarInfoLenguaje(String lenguaje) {
    if (lenguaje == null) return;

    String info;
    switch (lenguaje) {
        case "Java":
            info = "Java es un lenguaje orientado a objetos y multiplataforma.";
            break;
        case "Python":
            info = "Python es fácil de aprender y usado en IA, ciencia de datos y web.";
            break;
        case "C#":
            info = "C# se usa para videojuegos, sistemas y aplicaciones de alto rendimiento.";
            break;
        case "JavaScript":
            info = "JavaScript se usa en páginas web y también en servidores con Node.js.";
            break;
        default:
            info = "Lenguaje no reconocido.";
    }

    // ✅ Usa JOptionPane, no jLenguaje
    JOptionPane.showMessageDialog(this, info, "Información sobre " + lenguaje, JOptionPane.INFORMATION_MESSAGE);
}
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Desafio9Ejercicio3().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JList<String> jLenguaje;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
