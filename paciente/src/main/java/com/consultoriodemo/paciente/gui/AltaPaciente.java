
package com.consultoriodemo.paciente.gui;

import com.consultoriodemo.paciente.logica.Controladora;
import javax.swing.JDialog;
import javax.swing.JOptionPane;

/**
 *
 * @author dolor
 */
public class AltaPaciente extends javax.swing.JFrame {
 
    Controladora control = new Controladora();
    
    public AltaPaciente() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtName.setToolTipText("Campo para ingresar el nombre del paciente (2-50 caracteres, solo letras y espacios)");
        txtName.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                if (getLength() + str.length() <= 50 && str.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]*")) {
                    super.insertString(offs, str, a);
                }
            }
        });
        jLabel4 = new javax.swing.JLabel();
        txtLastName = new javax.swing.JTextField();
        txtLastName.setToolTipText("Campo para ingresar el apellido del paciente (2-50 caracteres, solo letras y espacios)");
        txtLastName.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                if (getLength() + str.length() <= 50 && str.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]*")) {
                    super.insertString(offs, str, a);
                }
            }
        });
        jLabel5 = new javax.swing.JLabel();
        txtDiagnosis = new javax.swing.JTextField();
        txtDiagnosis.setToolTipText("Campo para ingresar el diagnóstico médico (5-200 caracteres)");
        txtDiagnosis.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                if (getLength() + str.length() <= 200) {
                    super.insertString(offs, str, a);
                }
            }
        });
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtCud = new javax.swing.JTextField();
        txtCud.setToolTipText("Campo para ingresar el número CUD (11 dígitos exactos)");
        txtCud.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                if (getLength() + str.length() <= 11 && str.matches("[0-9]*")) {
                    super.insertString(offs, str, a);
                }
            }
        });
        txtDocument = new javax.swing.JTextField();
        txtDocument.setText("DNI");
        txtDocument.setEditable(false);
        txtDocument.setToolTipText("Tipo de documento fijo: DNI");
        txtDocumentNumber = new javax.swing.JTextField();
        txtDocumentNumber.setToolTipText("Campo para ingresar el número de documento (DNI: 7-8 dígitos, CUIT/CUIL: 10-11 dígitos, solo números)");
        txtDocumentNumber.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                if (getLength() + str.length() <= 15 && str.matches("[0-9]*")) {
                    super.insertString(offs, str, a);
                }
            }
        });
        btnLimpiar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("ALTA DE PACIENTES");

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\dolor\\Downloads\\pexels-anna-nekrashevich-6203794 (1).jpg")); // NOI18N
        jLabel2.setText("jLabel2");

        jLabel3.setText("Nombre");
        jLabel3.setToolTipText("Ingrese el nombre del paciente");

        jLabel4.setText("Apellido");
        jLabel4.setToolTipText("Ingrese el apellido del paciente");

        jLabel5.setText("Diagnóstico");
        jLabel5.setToolTipText("Ingrese el diagnóstico médico del paciente");

        jLabel6.setText("C.U.D");
        jLabel6.setToolTipText("Ingrese el número del Certificado Único de Discapacidad");

        jLabel7.setText("Tipo de Documento");
        jLabel7.setToolTipText("Seleccione el tipo de documento (DNI, Pasaporte, etc.)");

        jLabel8.setText("Número de Documento");
        jLabel8.setToolTipText("Ingrese el número del documento de identidad");

        btnLimpiar.setText("🧹 Limpiar");
        btnLimpiar.setToolTipText("Limpiar todos los campos del formulario");
        btnLimpiar.setMnemonic('L'); // Alt+L para limpiar
        btnLimpiar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnGuardar.setText("💾 Guardar");
        btnGuardar.setToolTipText("Guardar el nuevo paciente en el sistema");
        btnGuardar.setMnemonic('G'); // Alt+G para guardar
        btnGuardar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 68, Short.MAX_VALUE))
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnLimpiar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGuardar))
                    .addComponent(txtLastName, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDiagnosis, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDocumentNumber, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCud, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtName, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDocument))
                .addGap(31, 31, 31)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(148, 148, 148)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtDiagnosis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtCud, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtDocument, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(txtDocumentNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnGuardar)
                    .addComponent(btnLimpiar))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            // Validar que todos los campos estén completos
            if (txtName.getText().trim().isEmpty() || txtLastName.getText().trim().isEmpty() || 
                txtDiagnosis.getText().trim().isEmpty() || txtCud.getText().trim().isEmpty() || 
                txtDocument.getText().trim().isEmpty() || txtDocumentNumber.getText().trim().isEmpty()) {
                mostrarMensaje("Por favor complete todos los campos", "Error", "Error de validación");
                return;
            }
            
            //me traje los campos de mi clase logica para las vars que contendran los valores del form
            String nombre = txtName.getText().trim(); 
            String apellido = txtLastName.getText().trim();  
            String diagnostico = txtDiagnosis.getText().trim(); 
            String numCud = txtCud.getText().trim(); 
            String tipoIdentificacion = txtDocument.getText().trim().toUpperCase(); 
            long numeroIdentificacion = Long.parseLong(txtDocumentNumber.getText().trim()); 
            
            control.agregarPaciente(nombre, apellido, diagnostico, numCud, tipoIdentificacion, numeroIdentificacion);
            
            // Mostrar mensaje de éxito
            mostrarMensaje("Paciente agregado correctamente", "Info", "Alta Exitosa");
            
            // Cerrar la ventana de alta
            this.dispose();
            
            // Abrir la ventana de consulta actualizada
            ConsultaPaciente consulta = new ConsultaPaciente();
            consulta.setVisible(true);
            consulta.setLocationRelativeTo(null);
        } catch (NumberFormatException e) {
            mostrarMensaje("El número de documento debe ser un valor numérico válido", "Error", "Error de formato");
        } catch (Exception e) {
            mostrarMensaje(e.getMessage(), "Error", "Error al guardar");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtName.setText(""); // Nombre ficticio
        txtLastName.setText("");  // Apellido ficticio
        txtDiagnosis.setText(""); // Extraidos del DSM
        txtCud.setText(""); //  Code Identificstorio en el Certificado Único de Discapacidad (CUD)
        txtDocument.setText(""); // Ej: "DNI", "Pasaporte", "CUIL"
        txtDocumentNumber.setText(""); // Ej: "45789123"
    }//GEN-LAST:event_btnLimpiarActionPerformed

    public void mostrarMensaje(String mensaje, String tipo, String titulo) {
        JOptionPane optionPane = new JOptionPane(mensaje);
        if (tipo.equals("Info")) {
            optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        } 
        else if (tipo.equals("Error")) {
            optionPane.setMessageType(JOptionPane.ERROR_MESSAGE);
        }
        JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }

 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtCud;
    private javax.swing.JTextField txtDiagnosis;
    private javax.swing.JTextField txtDocument;
    private javax.swing.JTextField txtDocumentNumber;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JTextField txtName;
    // End of variables declaration//GEN-END:variables
}
