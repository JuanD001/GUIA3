package guia3;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.Queue;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;


class Documento {
    String nombre;
    int totalPaginas;
    
    public Documento(String nombre, int totalPaginas) {
        this.nombre = nombre;
        this.totalPaginas = totalPaginas;
    }
    
    @Override
    public String toString() {
        return nombre + " (" + totalPaginas + " pág.)";
    }
}

public class IMPRESORA extends javax.swing.JFrame {
DefaultTableModel modelo = new DefaultTableModel();
Queue<Documento> cola = new LinkedList<>();
    
int paginaActual = 0;
int totalPaginas = 0;
    
Timer timer = new Timer(1000, new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        metodo();
    }
});

public void metodo(){
    paginaActual++;
        
        if (paginaActual < totalPaginas) {
            // Continuar imprimiendo páginas
            progressBar.setValue(paginaActual);
            progressBar.setString("Página " + paginaActual + " de " + totalPaginas);
            
        } else if (paginaActual == totalPaginas) {
            // Documento completado
            if (modelo.getRowCount() > 0) {
                modelo.removeRow(0); // Remover primer documento (FIFO)
                cola.poll();
            }
            progressBar.setValue(totalPaginas);
            progressBar.setString("✅ Documento completado");
            
            // Preparar siguiente documento
            if (!cola.isEmpty()) {
                paginaActual = 0;
                totalPaginas = cola.peek().totalPaginas;
                progressBar.setMaximum(totalPaginas);
                progressBar.setValue(0);
            } else {
                timer.stop();
                progressBar.setValue(0);
                progressBar.setString("Sin documentos");
            }
        }
}


    public IMPRESORA() {
        initComponents();
        modelo.setColumnCount(1);
        modelo.setColumnIdentifiers(new String[]{"COLA DE IMPRESIÓN"});
        progressBar.setStringPainted(true);
        progressBar.setString("Impresora lista");
        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnIniciar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        progressBar = new javax.swing.JProgressBar();
        btnLimpiar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnIniciar.setText("INICIAR");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });

        tabla.setModel(modelo);
        jScrollPane1.setViewportView(tabla);

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(progressBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(btnIniciar)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)
                        .addGap(18, 18, 18)
                        .addComponent(btnAgregar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE))
                .addContainerGap(126, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIniciar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnAgregar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(progressBar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(108, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        if (!cola.isEmpty()) {
            if (!timer.isRunning()) {
                // Iniciar
                paginaActual = 0;
                totalPaginas = cola.peek().totalPaginas;
                progressBar.setMaximum(totalPaginas);
                progressBar.setValue(0);
                timer.start();
                btnIniciar.setText("PAUSAR");
                btnIniciar.setBackground(new java.awt.Color(255, 140, 0));
            } else {
                // Pausar
                timer.stop();
                btnIniciar.setText("INICIAR");
                btnIniciar.setBackground(new java.awt.Color(40, 167, 69));
            }
        } else {
            JOptionPane.showMessageDialog(this, "No hay documentos en la cola");
        }
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Limpiar toda la cola?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            timer.stop();
            cola.clear();
            modelo.setRowCount(0);
            paginaActual = 0;
            totalPaginas = 0;
            
            btnIniciar.setText("INICIAR");
            btnIniciar.setBackground(new java.awt.Color(40, 167, 69));
            progressBar.setValue(0);
            progressBar.setString("Cola limpiada");
        }
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        String nombre = JOptionPane.showInputDialog(this, "Nombre del documento:", "Documento" + (modelo.getRowCount() + 1));
        if (nombre == null || nombre.trim().isEmpty()) return;
        
        String paginasStr = JOptionPane.showInputDialog(this, "Número de páginas:", "5");
        if (paginasStr == null) return;
        
        try {
            int paginas = Integer.parseInt(paginasStr.trim());
            if (paginas <= 0) {
                JOptionPane.showMessageDialog(this, "Número de páginas debe ser mayor a 0");
                return;
            }
            
            // Crear y agregar documento
            Documento doc = new Documento(nombre.trim(), paginas);
            cola.offer(doc);
            modelo.addRow(new Object[]{doc.toString()});
            
            progressBar.setString("Documentos en cola: " + cola.size());
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido");
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(IMPRESORA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(IMPRESORA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(IMPRESORA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(IMPRESORA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IMPRESORA().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JProgressBar progressBar;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
