package Views;

import Controllers.AvistamientoController;
import Models.Avistamiento;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AvistamientoView extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AvistamientoView.class.getName());
    private final AvistamientoController avistamientoController = new AvistamientoController();
    private Avistamiento avistamientoEditar;
    private Runnable alGuardar;
    
    public AvistamientoView() {
        initComponents();
        cargarTabla();
    }
    
    private void cargarTabla(){
    try{
        DefaultTableModel modelo = (DefaultTableModel) tblAvistamiento.getModel();
        modelo.setRowCount(0);
        modelo.setColumnIdentifiers(new Object[]{
            "ID", "Especie", "Ubicación", "Fecha", "Investigador", "Cant. Aves"
        });
        
        List<Avistamiento> lista = avistamientoController.listar();
        if(lista != null){
            for(Avistamiento av : lista){
                modelo.addRow(new Object[]{
                    av.getIdAvis(),
                    av.getNombreEspecie(),
                    av.getUbicacion(),
                    av.getFecha(),
                    av.getNomInvestigador(),
                    av.getCantAves()
                });
            }
        }
    }catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
    }
    
 }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtUbicacion.setText("");
        txtFecha1.setText("AAAA-MM-DD");
        txtInvestigador.setText("");
        txtCantAves.setText("");
    }
    
    private int idSeleccionado() {
        int fila = tblAvistamiento.getSelectedRow();
        if (fila < 0) {
            return -1;
        }
        int filaModelo = tblAvistamiento.convertRowIndexToModel(fila);
        return Integer.parseInt(tblAvistamiento.getModel().getValueAt(filaModelo, 0).toString());
    }
    
    public AvistamientoView(Avistamiento avistamientoEditar, Runnable alGuardar) {
        this();
        this.avistamientoEditar = avistamientoEditar;
        this.alGuardar = alGuardar;

        if (avistamientoEditar != null) {
            txtNombre.setText(avistamientoEditar.getNombreEspecie());
            txtUbicacion.setText(avistamientoEditar.getUbicacion());
            txtFecha1.setText(avistamientoEditar.getFecha().toString());
            txtInvestigador.setText(avistamientoEditar.getNomInvestigador());
            txtCantAves.setText(String.valueOf(avistamientoEditar.getCantAves()));
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtFecha = new javax.swing.JTextField();
        BtnRegistrar = new javax.swing.JButton();
        BtnEditar = new javax.swing.JButton();
        BtnEliminar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAvistamiento = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtFecha1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtUbicacion = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtInvestigador = new javax.swing.JTextField();
        txtCantAves = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();

        txtFecha.setText("AAAA-MM-DD");
        txtFecha.addActionListener(this::txtFechaActionPerformed);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BtnRegistrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnRegistrar.setText("Registrar");
        BtnRegistrar.addActionListener(this::BtnRegistrarActionPerformed);

        BtnEditar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnEditar.setText("Actualizar");
        BtnEditar.addActionListener(this::BtnEditarActionPerformed);

        BtnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnEliminar.setText("Eliminar");
        BtnEliminar.addActionListener(this::BtnEliminarActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Nombre de la especie");

        tblAvistamiento.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblAvistamiento);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Ubicacion");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Nombre del investigador");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Cantidad de aves");

        txtFecha1.setText("AAAA-MM-DD");
        txtFecha1.addActionListener(this::txtFecha1ActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Fecha");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Buscar por ID");

        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 741, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(txtFecha1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(480, 480, 480))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(BtnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(163, 163, 163)))
                        .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50))
            .addGroup(layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUbicacion, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(215, 215, 215)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(txtInvestigador, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                            .addComponent(txtCantAves, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtInvestigador, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUbicacion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantAves, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtFecha1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBuscar))
                    .addComponent(txtBuscar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaActionPerformed
    }//GEN-LAST:event_txtFechaActionPerformed

    private void txtFecha1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFecha1ActionPerformed
        
    }//GEN-LAST:event_txtFecha1ActionPerformed

    private void BtnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarActionPerformed
        try { 
            String nombreEspecie = txtNombre.getText().trim();
            String ubicacion = txtUbicacion.getText().trim();
            String textoFecha = txtFecha1.getText().trim();
            String nomInvestigador = txtInvestigador.getText().trim();
            String textoCant = txtCantAves.getText().trim();
                
            if (nombreEspecie.isEmpty() || ubicacion.isEmpty() || nomInvestigador.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor completa especie, ubicación y nombre del investigador.",
                "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
            LocalDate fecha = LocalDate.parse(textoFecha);
            int cantAves = Integer.parseInt(textoCant);
        
            boolean ok;
            
            if (avistamientoEditar == null) {
                ok = avistamientoController.Registrar(0, nombreEspecie, ubicacion, fecha, nomInvestigador, cantAves);
            } else {
                Avistamiento editado = new Avistamiento(
                    avistamientoEditar.getIdAvis(),
                    nombreEspecie,
                    ubicacion,
                    fecha,
                    nomInvestigador,
                    cantAves
                );
                ok = avistamientoController.Actualizar(editado);
            }
            if(ok){
                JOptionPane.showMessageDialog(this, "El avistamiento ha sido registrado :)");
                if (alGuardar != null) {
                    alGuardar.run();
                }
                cargarTabla();
                limpiarCampos();
            }else{
                JOptionPane.showMessageDialog(this, "No se pudo guardar por favor revisar los datos", "validar",JOptionPane.WARNING_MESSAGE);
            }
            
        }catch(DateTimeParseException ex){
            JOptionPane.showMessageDialog(this, "La fecha debe ser AAAA-MM-DD", "Fecha invalida", JOptionPane.WARNING_MESSAGE);
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "La cantidad de aves debe registrarse con un numero entero", "Cantidad invalida", JOptionPane.WARNING_MESSAGE);
        }    
    }//GEN-LAST:event_BtnRegistrarActionPerformed

    private void BtnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditarActionPerformed
        int id = idSeleccionado();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Primero selecciona un avistamiento de la tabla.");
            return;
        }
        Avistamiento av = avistamientoController.consultarPorId(id);
        if (av == null) {
            JOptionPane.showMessageDialog(this, "Ese avistamiento ya no existe.");
            cargarTabla();
            return;
        }
        new AvistamientoView(av, this::cargarTabla).setVisible(true);
    }//GEN-LAST:event_BtnEditarActionPerformed

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
        int id = idSeleccionado();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un avistamiento de la tabla");
            return;
        }
        if (avistamientoController.Eliminar(id)) {
            JOptionPane.showMessageDialog(this, "Eliminado :)");
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar");
        }
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            cargarTabla();
            return;
        }
        try{
            Avistamiento av = avistamientoController.consultarPorId(Integer.parseInt(texto));
            DefaultTableModel modelo = (DefaultTableModel) tblAvistamiento.getModel();
            modelo.setRowCount(0);
            
            if(av != null){
                    modelo.addRow(new Object[]{
                    av.getIdAvis(), av.getNombreEspecie(), av.getUbicacion(),
                    av.getFecha(), av.getNomInvestigador(), av.getCantAves()
                });
            }else{
                JOptionPane.showMessageDialog(this, "no existe ese ID");
            }
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Por favor ingrese un ID");
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    
    public static void main(String args[]) {
        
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

        java.awt.EventQueue.invokeLater(() -> new AvistamientoView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnEditar;
    private javax.swing.JButton BtnEliminar;
    private javax.swing.JButton BtnRegistrar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblAvistamiento;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCantAves;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtFecha1;
    private javax.swing.JTextField txtInvestigador;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtUbicacion;
    // End of variables declaration//GEN-END:variables
}
