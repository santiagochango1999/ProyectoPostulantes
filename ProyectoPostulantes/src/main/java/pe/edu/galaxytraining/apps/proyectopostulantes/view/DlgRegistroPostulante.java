/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package pe.edu.galaxytraining.apps.proyectopostulantes.view;

import java.time.LocalDate;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import pe.edu.galaxytraining.apps.proyectopostulantes.dao.PostulanteDAO;
import pe.edu.galaxytraining.apps.proyectopostulantes.model.Postulante;
import pe.edu.galaxytraining.apps.proyectopostulantes.model.Ubigeo;
import pe.edu.galaxytraining.apps.proyectopostulantes.dao.UbigeoDAO;
import pe.edu.galaxytraining.apps.proyectopostulantes.util.Validador;

/**
 *
 * @author Det-Pc
 */
public class DlgRegistroPostulante extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DlgRegistroPostulante.class.getName());
    
    PostulanteDAO postulanteDAO = new PostulanteDAO();
    UbigeoDAO ubigeoDAO = new UbigeoDAO();
    Boolean guardado = false;
    Postulante postulante;

    /**
     * Creates new form DlgRegistroPostulante
     */
    public DlgRegistroPostulante(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        initComponents();
        cargarSexo();
        cargarDepartamentos();
        this.btnGuardar.setText("Guardar");
        
    }
    
    public DlgRegistroPostulante(java.awt.Frame parent, boolean modal, Postulante p) {
        super(parent, modal);

        initComponents();
        cargarSexo();
        cargarDepartamentos();
        this.postulante = p;
        btnGuardar.setText("Actualizar");
        cargarFormulario();
    }
    
    private void cargarSexo() {

        cboSexo.removeAllItems();
        cboSexo.addItem("F");
        cboSexo.addItem("M");
    }
    
    private void cargarDepartamentos() {

        cboDepartamento.removeAllItems();
        cboDepartamento.addItem("- SELECCIONAR -");
        ubigeoDAO.listarDepartamentos()
                .forEach(cboDepartamento::addItem);
    }
    
    private void cargarProvincias() {

        String departamento =(String) cboDepartamento.getSelectedItem();
        if (departamento == null) {
            return;
        }
        cboProvincia.removeAllItems();
        cboProvincia.addItem("- SELECCIONAR -");
        ubigeoDAO.listarProvincias(departamento).forEach(cboProvincia::addItem);
    }
    
    private void cargarDistritos() {

        String departamento =(String) cboDepartamento.getSelectedItem();
        String provincia =(String) cboProvincia.getSelectedItem();
        if (departamento == null || provincia == null) {
            return;
        }
        DefaultComboBoxModel<Ubigeo> modelo = new DefaultComboBoxModel<>();
        Ubigeo opcion = new Ubigeo();
        opcion.setDistrito("- SELECCIONAR -");
        modelo.addElement(opcion);
        ubigeoDAO.listarDistritos(departamento, provincia).forEach(modelo::addElement);
        cboDistrito.setModel(modelo);
    }
    
    private void cargarFormulario() {
        txtNombres.setText(this.postulante.getNombres());
        txtApellidoPaterno.setText(this.postulante.getApellidoPaterno());
        txtApellidoMaterno.setText(this.postulante.getApellidoMaterno());
        txtDni.setText(this.postulante.getDni());
        if (postulante.getFechaNacimiento() != null) {
                txtFechaNacimiento.setText(
                postulante.getFechaNacimiento().toString());
        }
        txtTelefono.setText(this.postulante.getTelefonoFijo());
        txtCelular.setText(this.postulante.getCelular());
        txtCorreo.setText(this.postulante.getCorreo());
        cboSexo.setSelectedItem(this.postulante.getSexo());
        txtDirrecion.setText(this.postulante.getDireccion());
        seleccionarDepartamento(this.postulante.getUbigeo().getDepartamento());
        seleccionarProvincia(this.postulante.getUbigeo().getProvincia());
        seleccionarDistrito(this.postulante.getUbigeo().getCodigoUbigeo());
    }

    private void seleccionarDepartamento(String departamento) {
        for (int i = 0; i < cboDepartamento.getItemCount(); i++) {
            if (cboDepartamento.getItemAt(i).equals(departamento)) {
                cboDepartamento.setSelectedIndex(i);
                break;
            }
        }
    }
    
    private void seleccionarProvincia(String provincia) {
        for (int i = 0; i < cboProvincia.getItemCount(); i++) {
            if (cboProvincia.getItemAt(i).equals(provincia)) {
                cboProvincia.setSelectedIndex(i);
                break;
            }
        }
    }
    
    private void seleccionarDistrito(String codigoUbigeo) {
        for (int i = 0; i < cboDistrito.getItemCount(); i++) {
            Ubigeo u = cboDistrito.getItemAt(i);
            if (u.getCodigoUbigeo() != null && u.getCodigoUbigeo().equals(codigoUbigeo)) {
                cboDistrito.setSelectedIndex(i);
                break;
            }
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        txtApellidoPaterno = new javax.swing.JTextField();
        txtApellidoMaterno = new javax.swing.JTextField();
        txtDni = new javax.swing.JTextField();
        txtFechaNacimiento = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtCelular = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        cboSexo = new javax.swing.JComboBox<>();
        cboDepartamento = new javax.swing.JComboBox<>();
        cboProvincia = new javax.swing.JComboBox<>();
        cboDistrito = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        btbnCancelar = new javax.swing.JButton();
        txtDirrecion = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        txtBuscarUbigeo = new javax.swing.JTextField();
        btncodigo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "DATOS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(0, 0, 0))); // NOI18N

        jLabel1.setText("NOMBRES :");

        jLabel2.setText("APELLIDO PATERNO :");

        jLabel3.setText("APELLIDO MATERNO :");

        jLabel4.setText("DNI :");

        jLabel5.setText("FECHA NACIMIENTO :");

        jLabel6.setText("TELEFONO FIJO :");

        jLabel7.setText("CELULAR :");

        jLabel8.setText("CORREO :");

        jLabel9.setText("SEXO :");

        jLabel10.setText("DIRECCION :");

        jLabel11.setText("DEPARTAMENTO :");

        jLabel12.setText("PROVINCIA :");

        jLabel13.setText("DISTRITO :");

        cboSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- SELECIONAR -" }));

        cboDepartamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- SELECIONAR -" }));
        cboDepartamento.addActionListener(this::cboDepartamentoActionPerformed);

        cboProvincia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- SELECIONAR -" }));
        cboProvincia.addActionListener(this::cboProvinciaActionPerformed);

        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btbnCancelar.setText("CANCELAR");
        btbnCancelar.addActionListener(this::btbnCancelarActionPerformed);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("BUSCAR UBIGEO"));

        jLabel14.setText("CODIGO O DISTRITO :");

        btncodigo.setText("BUSCAR");
        btncodigo.addActionListener(this::btncodigoActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14)
                .addGap(18, 18, 18)
                .addComponent(txtBuscarUbigeo)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(120, 120, 120)
                .addComponent(btncodigo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtBuscarUbigeo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(btncodigo)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(74, 74, 74)
                        .addComponent(btbnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel10))
                                .addGap(35, 35, 35)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNombres)
                                    .addComponent(txtApellidoPaterno)
                                    .addComponent(txtApellidoMaterno)
                                    .addComponent(txtDni)
                                    .addComponent(txtFechaNacimiento)
                                    .addComponent(txtTelefono)
                                    .addComponent(txtCelular)
                                    .addComponent(txtCorreo)
                                    .addComponent(cboSexo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtDirrecion)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel13))
                                .addGap(35, 35, 35)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cboDepartamento, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cboProvincia, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cboDistrito, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                                                    .addComponent(jLabel1)
                                                                                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                .addGap(18, 18, 18)
                                                                                .addComponent(jLabel2))
                                                                            .addComponent(txtApellidoPaterno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addGap(18, 18, 18)
                                                                        .addComponent(jLabel3))
                                                                    .addComponent(txtApellidoMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(18, 18, 18)
                                                                .addComponent(jLabel4))
                                                            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGap(18, 18, 18)
                                                        .addComponent(jLabel5))
                                                    .addComponent(txtFechaNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel6))
                                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel7))
                                    .addComponent(txtCelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jLabel8))
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel9))
                    .addComponent(cboSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtDirrecion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel11)
                            .addComponent(cboDepartamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel12))
                    .addComponent(cboProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel13)
                    .addComponent(cboDistrito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btbnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(77, 77, 77))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String nombres = txtNombres.getText().trim();
        String apellidoPaterno = txtApellidoPaterno.getText().trim();
        String apellidoMaterno = txtApellidoMaterno.getText().trim();
        String dni = txtDni.getText().trim();
        String fechaNacimiento = txtFechaNacimiento.getText().trim();
        String telefonoFijo = txtTelefono.getText().trim();
        String celular = txtCelular.getText().trim();
        String correo = txtCorreo.getText().trim();
        String sexo = cboSexo.getSelectedItem().toString();
        String direccion = txtDirrecion.getText().trim();
        Ubigeo ubigeo = (Ubigeo) cboDistrito.getSelectedItem();
        
        //VALIDACIONES 
        if (!Validador.validarNombre(nombres)) {
            JOptionPane.showMessageDialog(this,"El nombre debe tener entre 3 y 60 caracteres");
            return;
        }

        if (!Validador.validarNombre(apellidoPaterno)) {
            JOptionPane.showMessageDialog(this,"El apellido paterno debe tener entre 3 y 60 caracteres");
            return;
        }

        if (!apellidoMaterno.isEmpty()&& !Validador.validarNombre(apellidoMaterno)) {
            JOptionPane.showMessageDialog(this,"El apellido materno debe tener entre 3 y 60 caracteres");
            return;
        }

        if (!Validador.validarDni(dni)) {
            JOptionPane.showMessageDialog(this,"El DNI debe tener exactamente 8 dígitos");
            return;
        }

        if (!Validador.validarCorreo(correo)) {
            JOptionPane.showMessageDialog(this,"Correo electrónico inválido");
            return;
        }

        if (telefonoFijo.trim().isEmpty() && celular.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Debe registrar teléfono fijo o celular");
            return;
        }

        if (!telefonoFijo.isEmpty() && !Validador.validarTelefono(telefonoFijo)) {
            JOptionPane.showMessageDialog(this,"Formato de teléfono fijo inválido");
            return;
        }

        if (!celular.isEmpty() && !Validador.validarTelefono(celular)) {
            JOptionPane.showMessageDialog(this,"Formato de celular inválido");
            return;
        }

        if (!Validador.validarSexo(sexo)) {
            JOptionPane.showMessageDialog(this,"Seleccione un sexo válido");
            return;
        }

        if (ubigeo == null|| "- SELECCIONAR -".equals(ubigeo.getDistrito())) {
            JOptionPane.showMessageDialog(this,"Seleccione un distrito");
            return;
        }
        
        Postulante postulanteDni =postulanteDAO.buscarPorDni(dni);

        if (postulanteDni != null && (this.postulante == null|| !postulanteDni.getIdPostulante().equals(this.postulante.getIdPostulante()))) {
            JOptionPane.showMessageDialog(this,"El DNI ya pertenece a: "
                    + postulanteDni.getNombres()
                    + " "
                    + postulanteDni.getApellidoPaterno());
            return;
        }
        
        Postulante postulanteCorreo =postulanteDAO.buscarPorCorreo(correo);

        if (postulanteCorreo != null && (this.postulante == null || !postulanteCorreo.getIdPostulante().equals(this.postulante.getIdPostulante()))) {
            JOptionPane.showMessageDialog(this,"El correo ya pertenece a: "
                    + postulanteCorreo.getNombres()
                    + " "
                    + postulanteCorreo.getApellidoPaterno());
            return;
        }
        
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(fechaNacimiento);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,"La fecha debe tener formato yyyy-MM-dd");
            return;
        }
        
        // =====================
        // GUARDAR o ACTUALIZAR
        // =====================

        if (this.postulante == null) {

            this.postulante = new Postulante();

            this.postulante.setNombres(nombres);
            this.postulante.setApellidoPaterno(apellidoPaterno);
            this.postulante.setApellidoMaterno(apellidoMaterno);
            this.postulante.setDni(dni);
            this.postulante.setFechaNacimiento(fecha);
            this.postulante.setTelefonoFijo(telefonoFijo);
            this.postulante.setCelular(celular);
            this.postulante.setCorreo(correo);
            this.postulante.setSexo(sexo);
            this.postulante.setDireccion(direccion);
            this.postulante.setUbigeo(ubigeo);

            postulanteDAO.insertar(this.postulante);

            JOptionPane.showMessageDialog(this,"Postulante registrado correctamente");

        } else {

            this.postulante.setNombres(nombres);
            this.postulante.setApellidoPaterno(apellidoPaterno);
            this.postulante.setApellidoMaterno(apellidoMaterno);
            this.postulante.setDni(dni);
            this.postulante.setFechaNacimiento(fecha);
            this.postulante.setTelefonoFijo(telefonoFijo);
            this.postulante.setCelular(celular);
            this.postulante.setCorreo(correo);
            this.postulante.setSexo(sexo);
            this.postulante.setDireccion(direccion);
            this.postulante.setUbigeo(ubigeo);

            postulanteDAO.actualizar(this.postulante);

            JOptionPane.showMessageDialog(this,"Postulante actualizado correctamente");
        }
        guardado = true;
        dispose();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btbnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btbnCancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btbnCancelarActionPerformed

    private void cboDepartamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboDepartamentoActionPerformed
        cargarProvincias();
    }//GEN-LAST:event_cboDepartamentoActionPerformed

    private void cboProvinciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProvinciaActionPerformed
        cargarDistritos();
    }//GEN-LAST:event_cboProvinciaActionPerformed

    private void btncodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncodigoActionPerformed
        String texto =txtBuscarUbigeo.getText().trim();
        List<Ubigeo> lista =ubigeoDAO.buscarUbigeo(texto);
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this,"No se encontraron resultados");
            return;
        }
        Ubigeo u = lista.get(0);

        seleccionarDepartamento(u.getDepartamento());
        seleccionarProvincia(u.getProvincia());
        cargarDistritos();
        seleccionarDistrito(u.getCodigoUbigeo());
    }//GEN-LAST:event_btncodigoActionPerformed

    public Boolean isguardado() {
        return guardado;
    }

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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DlgRegistroPostulante dialog = new DlgRegistroPostulante(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btbnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btncodigo;
    private javax.swing.JComboBox<String> cboDepartamento;
    private javax.swing.JComboBox<Ubigeo> cboDistrito;
    private javax.swing.JComboBox<String> cboProvincia;
    private javax.swing.JComboBox<String> cboSexo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtApellidoMaterno;
    private javax.swing.JTextField txtApellidoPaterno;
    private javax.swing.JTextField txtBuscarUbigeo;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDirrecion;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtFechaNacimiento;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
