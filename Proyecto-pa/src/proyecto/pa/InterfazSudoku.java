/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package proyecto.pa;

/**
 *
 * @author Ricardo
 */
public class InterfazSudoku extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InterfazSudoku.class.getName());
    private final javax.swing.JTextField[][] celdas = new javax.swing.JTextField[9][9];
    private final LogicaSudoku sudoku = new LogicaSudoku();
    /**
     * Creates new form InterfazSudoku
     */
    public InterfazSudoku() {
        initComponents();
        inicializarCeldasVisuales();
        setResizable(false);
        setSize(420, 500);
        refrescarVista();
    }
    
    private void inicializarCeldasVisuales() {
        java.awt.Font fuente = new java.awt.Font("SansSerif", java.awt.Font.BOLD, 20);
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                javax.swing.JTextField celda = new javax.swing.JTextField();
                celda.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                celda.setFont(fuente);
                celda.setOpaque(true);
                final int fila = i;
                final int col = j;
                
                celda.addFocusListener(new java.awt.event.FocusAdapter() {
                    @Override
                    public void focusLost(java.awt.event.FocusEvent e) {
                        String txt = celda.getText().trim();
                        int val;
                        if(txt.isEmpty()) {
                            val = 0;
                        }
                        else {
                            val = Integer.parseInt(txt);
                        }
                        sudoku.cambiarValor(fila, col, val);
                        refrescarVista();
                    }
                });
                
                celda.setBorder(crearBordeCelda(i, j));
                
                celdas[i][j] = celda;
                panelTablero.add(celda);
            }
        }
        panelTablero.revalidate();
        panelTablero.repaint();
    }
    
    private void refrescarVista() {
        int[][] actual = sudoku.getMatriz();
        
        jLabel1.setText("Numero de comprobaciones: " + sudoku.contadorComprobaciones);
        
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int val = actual[i][j];
                celdas[i][j].setText(val == 0 ? "" : String.valueOf(val));
                if (sudoku.esCeldaFija(i, j)) {
                    celdas[i][j].setBackground(new java.awt.Color(230, 233, 240));
                    celdas[i][j].setForeground(java.awt.Color.BLACK);
                } else {
                    celdas[i][j].setBackground(java.awt.Color.WHITE);
                    celdas[i][j].setForeground(new java.awt.Color(180, 25, 40));
                }
            }
        }
    }
    
   private javax.swing.border.Border crearBordeCelda(int fila, int col) {
    int top = (fila % 3 == 0) ? 2 : 1;
    int left = (col % 3 == 0) ? 2 : 1;
    int bottom = (fila == 8) ? 2 : 0;
    int right = (col == 8) ? 2 : 0;

    java.awt.Color cTop = (top == 2) ? java.awt.Color.DARK_GRAY : java.awt.Color.LIGHT_GRAY;
    java.awt.Color cLeft = (left == 2) ? java.awt.Color.DARK_GRAY : java.awt.Color.LIGHT_GRAY;

    return new javax.swing.border.Border() {
        @Override
        public void paintBorder(java.awt.Component c, java.awt.Graphics g, int x, int y, int width, int height) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

            // 1. Líneas finas (empiezan después de la esquina para no pisar bordes gruesos)
            if (top == 1) {
                g2.setColor(cTop);
                g2.fillRect(x + left, y, Math.max(0, width - left - right), top);
            }
            if (left == 1) {
                g2.setColor(cLeft);
                g2.fillRect(x, y + top, left, Math.max(0, height - top - bottom));
            }

            // 2. Líneas gruesas de bloques 3x3
            if (top == 2) {
                g2.setColor(cTop);
                g2.fillRect(x, y, width, top);
            }
            if (left == 2) {
                g2.setColor(cLeft);
                g2.fillRect(x, y, left, height);
            }

            // 3. Bordes exteriores inferior y derecho
            if (bottom > 0) {
                g2.setColor(java.awt.Color.DARK_GRAY);
                g2.fillRect(x, y + height - bottom, width, bottom);
            }
            if (right > 0) {
                g2.setColor(java.awt.Color.DARK_GRAY);
                g2.fillRect(x + width - right, y, right, height);
            }

            g2.dispose();
        }

        @Override
        public java.awt.Insets getBorderInsets(java.awt.Component c) {
            return new java.awt.Insets(top + 4, left + 4, bottom + 4, right + 4);
        }

        @Override
        public boolean isBorderOpaque() {
            return true;
        }
    };
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelTablero = new javax.swing.JPanel();
        botonResolver = new javax.swing.JButton();
        botonAvanzar = new javax.swing.JButton();
        botonBacktracking = new javax.swing.JButton();
        botonHeuristica = new javax.swing.JButton();
        botonReiniciar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelTablero.setLayout(new java.awt.GridLayout(9, 9));

        botonResolver.setLabel("Resolver");
        botonResolver.addActionListener(this::botonResolverActionPerformed);

        botonAvanzar.setText("Avanzar");
        botonAvanzar.addActionListener(this::botonAvanzarActionPerformed);

        botonBacktracking.setText("Resolver con backtracking");
        botonBacktracking.addActionListener(this::botonBacktrackingActionPerformed);

        botonHeuristica.setText("Resolver con heurística");
        botonHeuristica.addActionListener(this::botonHeuristicaActionPerformed);

        botonReiniciar.setText("Reiniciar");
        botonReiniciar.addActionListener(this::botonReiniciarActionPerformed);

        jLabel1.setText("Numero de comprobaciones: ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botonBacktracking)
                        .addGap(18, 18, 18)
                        .addComponent(botonHeuristica))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botonResolver)
                        .addGap(59, 59, 59)
                        .addComponent(botonAvanzar)
                        .addGap(51, 51, 51)
                        .addComponent(botonReiniciar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panelTablero, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel1)))))
                .addGap(0, 35, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonBacktracking)
                    .addComponent(botonHeuristica))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelTablero, javax.swing.GroupLayout.DEFAULT_SIZE, 254, Short.MAX_VALUE)
                .addGap(11, 11, 11)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonAvanzar)
                    .addComponent(botonResolver)
                    .addComponent(botonReiniciar)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonResolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonResolverActionPerformed
        // TODO add your handling code here:
        if(sudoku.resolver()) {
            refrescarVista();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "El sudoku no tiene solucion");
        }
    }//GEN-LAST:event_botonResolverActionPerformed

    private void botonAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAvanzarActionPerformed
        // TODO add your handling code here:
        sudoku.darUnPaso();
        refrescarVista();
    }//GEN-LAST:event_botonAvanzarActionPerformed

    private void botonReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonReiniciarActionPerformed
        // TODO add your handling code here:
        sudoku.reiniciar();
        refrescarVista();
    }//GEN-LAST:event_botonReiniciarActionPerformed

    private void botonBacktrackingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBacktrackingActionPerformed
        // TODO add your handling code here:
        sudoku.backtracking = true;
    }//GEN-LAST:event_botonBacktrackingActionPerformed

    private void botonHeuristicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonHeuristicaActionPerformed
        // TODO add your handling code here:
        sudoku.backtracking = false;
    }//GEN-LAST:event_botonHeuristicaActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new InterfazSudoku().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAvanzar;
    private javax.swing.JButton botonBacktracking;
    private javax.swing.JButton botonHeuristica;
    private javax.swing.JButton botonReiniciar;
    private javax.swing.JButton botonResolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel panelTablero;
    // End of variables declaration//GEN-END:variables
}
