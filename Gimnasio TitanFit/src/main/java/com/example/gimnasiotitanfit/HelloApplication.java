package com.example.gimnasiotitanfit;

import com.example.gimnasiotitanfit.controller.DataBaseConnection;
import com.example.gimnasiotitanfit.model.*;
import com.example.gimnasiotitanfit.model.*;
import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Label lblTitulo = new Label("INICIO DE SESIÓN - GIMNASIO TITANFIT");
        Label lblUser = new Label("Usuario:");
        TextField txtUser = new TextField();
        Label lblContrasena = new Label("Contraseña:");
        TextField txtContrasena = new TextField();
        Button btnIngresar = new Button("Ingresar");
        Label lblMensaje = new Label();

        VBox vbIngresar = new VBox();
        vbIngresar.getChildren().addAll(lblTitulo, lblUser, txtUser, lblContrasena, txtContrasena, btnIngresar, lblMensaje);
        vbIngresar.setSpacing(10);
        vbIngresar.setPadding(new Insets(35));


        ObservableList<Membresia> listaMembresias = FXCollections.observableArrayList();

        Label lblBuscar = new Label("Buscar por Código o RUT Socio:");
        TextField txtBuscar = new TextField();
        HBox hbBuscar = new HBox(10, lblBuscar, txtBuscar);


        TableView<Membresia> tabla = new TableView<>();

        TableColumn<Membresia, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCodigo()));

        TableColumn<Membresia, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipo()));

        TableColumn<Membresia, String> colSocio = new TableColumn<>("Socio (RUT)");
        colSocio.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getSocio().getRut()));

        TableColumn<Membresia, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEstado()));

        TableColumn<Membresia, Integer> colValor = new TableColumn<>("Valor Calculado");
        colValor.setCellValueFactory(cellData -> {
            int cantSocio = 0;
            for (Membresia m : listaMembresias) {
                if (m.getSocio().getRut().equals(cellData.getValue().getSocio().getRut())) {
                    cantSocio++;
                }
            }
            return new SimpleObjectProperty<>(cellData.getValue().calcularCostoConDescuento(cantSocio));
        });

        tabla.getColumns().addAll(colCodigo, colTipo, colSocio, colEstado, colValor);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);


        Label lblTotalRegistros = new Label("Total Membresías: 0");
        Label lblSumaValores = new Label("Suma Total Cobros: $0");
        HBox boxIndicadores = new HBox(20, lblTotalRegistros, lblSumaValores);

        Button btnIrFormulario = new Button("Nueva Membresía");
        Button btnEditar = new Button("Editar Seleccionada");
        Button btnEliminar = new Button("Eliminar Seleccionada");
        Label lblAvisoPrincipal = new Label();

        HBox boxBotones = new HBox(10, btnIrFormulario, btnEditar, btnEliminar);
        VBox rootPrincipal = new VBox(10, hbBuscar, tabla, boxIndicadores, boxBotones, lblAvisoPrincipal);
        rootPrincipal.setPadding(new Insets(20));

        Scene scenePrincipal = new Scene(rootPrincipal, 850, 500);

        Label lblCodigo = new Label("Código (Formato MEM-001):");
        TextField txtCodigo = new TextField();

        Label lblTipo = new Label("Tipo (Basica / Premium / Deluxe):");
        TextField txtTipo = new TextField();

        Label lblDuracion = new Label("Duración Meses (1 a 12):");
        TextField txtDuracion = new TextField();

        Label lblEstado = new Label("Estado (Pendiente Pago / Activa / Vencida):");
        TextField txtEstado = new TextField();
        txtEstado.setText("Pendiente Pago");

        Label lblRutSocio = new Label("RUT Socio (ej: 12345678-9):");
        TextField txtRutSocio = new TextField();
        Label lblNombreSocio = new Label("Nombre Completo Socio:");
        TextField txtNombreSocio = new TextField();
        Label lblTelefonoSocio = new Label("Teléfono Socio (9 dígitos):");
        TextField txtTelefonoSocio = new TextField();

        Label lblAccesoMusc = new Label("(Básica) Acceso Musculación (Si/No):");
        TextField txtAccesoMusc = new TextField();
        Label lblHorario = new Label("(Básica) Horario (Mañana/Tarde/Completo):");
        TextField txtHorario = new TextField();

        Label lblClases = new Label("(Premium) Clases Grupales (1-20):");
        TextField txtClases = new TextField();
        Label lblEntrenador = new Label("(Premium) Entrenador Personal (Si/No):");
        TextField txtEntrenador = new TextField();


        Label lblNutricion = new Label("(Deluxe) Sesiones Nutrición (1-4):");
        TextField txtNutricion = new TextField();
        Label lblZona = new Label("(Deluxe) Zona (Spa/Crioterapia/Completo):");
        TextField txtZona = new TextField();

        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Guardar Cambios");
        Button btnVolver = new Button("Volver");
        Label lblAvisoForm = new Label();

        VBox colIzqForm = new VBox(5,
                lblCodigo, txtCodigo,
                lblTipo, txtTipo,
                lblDuracion, txtDuracion,
                lblEstado, txtEstado,
                lblRutSocio, txtRutSocio,
                lblNombreSocio, txtNombreSocio,
                lblTelefonoSocio, txtTelefonoSocio
        );

        VBox colDerForm = new VBox(5,
                lblAccesoMusc, txtAccesoMusc,
                lblHorario, txtHorario,
                lblClases, txtClases,
                lblEntrenador, txtEntrenador,
                lblNutricion, txtNutricion,
                lblZona, txtZona,
                new HBox(10, btnGuardar, btnActualizar, btnVolver),
                lblAvisoForm
        );

        HBox rootFormulario = new HBox(25, colIzqForm, colDerForm);
        rootFormulario.setPadding(new Insets(20));
        Scene sceneFormulario = new Scene(rootFormulario, 850, 560);

        try (Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from membresia inner join socio on membresia.rut_socio = socio.rut";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Socio s = new Socio(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );
                String tipo = rs.getString("tipo");
                if (tipo.equals("Basica")) {
                    listaMembresias.add(new MembresiaBasica(
                            rs.getString("codigo"),
                            rs.getInt("duracion_meses"),
                            rs.getString("estado"),
                            s,
                            rs.getString("acceso_musculacion"),
                            rs.getString("horario_permitido")
                    ));
                } else if (tipo.equals("Premium")) {
                    listaMembresias.add(new MembresiaPremium(
                            rs.getString("codigo"),
                            rs.getInt("duracion_meses"),
                            rs.getString("estado"),
                            s,
                            rs.getInt("clases_grupales"),
                            rs.getString("entrenador_personal")
                    ));
                } else if (tipo.equals("Deluxe")) {
                    listaMembresias.add(new MembresiaDeluxe(
                            rs.getString("codigo"),
                            rs.getInt("duracion_meses"),
                            rs.getString("estado"),
                            s,
                            rs.getInt("sesiones_nutricion"),
                            rs.getString("zona_recuperacion")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error");
        }
        tabla.setItems(listaMembresias);

        int sumaInicial = 0;
        for (Membresia m : listaMembresias) {
            int cantSocio = 0;
            for (Membresia m2 : listaMembresias) {
                if (m2.getSocio().getRut().equals(m.getSocio().getRut())) {
                    cantSocio++;
                }
            }
            sumaInicial = sumaInicial + m.calcularCostoConDescuento(cantSocio);
        }
        lblTotalRegistros.setText("Total Membresías: " + listaMembresias.size());
        lblSumaValores.setText("Suma Total Cobros: $" + sumaInicial);

        btnIngresar.setOnAction(event -> {
            try (Connection con = DataBaseConnection.getConnection()) {
                String sql = "select * from usuario where user = ? and contrasena = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtUser.getText());
                pst.setString(2, txtContrasena.getText());
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    stage.setTitle("Gimnasio TitanFit - Gestión de Membresías");
                    stage.setScene(scenePrincipal);
                } else {
                    lblMensaje.setText("Usuario o contraseña incorrectos");
                }
            } catch (SQLException e) {
            }
        });

        txtTipo.setOnKeyReleased(event -> {
            String t = txtTipo.getText();
            txtAccesoMusc.setDisable(!t.equals("Basica"));
            txtHorario.setDisable(!t.equals("Basica"));

            txtClases.setDisable(!t.equals("Premium"));
            txtEntrenador.setDisable(!t.equals("Premium"));

            txtNutricion.setDisable(!t.equals("Deluxe"));
            txtZona.setDisable(!t.equals("Deluxe"));
        });

        txtBuscar.setOnKeyReleased(event -> {
            String filtro = txtBuscar.getText();
            ObservableList<Membresia> filtrada = FXCollections.observableArrayList();
            for (Membresia m : listaMembresias) {
                if (m.getCodigo().contains(filtro) || m.getSocio().getRut().contains(filtro)) {
                    filtrada.add(m);
                }
            }
            tabla.setItems(filtrada);
        });

        btnIrFormulario.setOnAction(event -> {
            txtCodigo.setDisable(false);
            txtCodigo.setText("");
            txtTipo.setText("");
            txtDuracion.setText("");
            txtEstado.setText("Pago pendiente");
            txtEstado.setDisable(true);
            txtRutSocio.setText("");
            txtNombreSocio.setText("");
            txtTelefonoSocio.setText("");
            txtAccesoMusc.setText("");
            txtHorario.setText("");
            txtClases.setText("");
            txtEntrenador.setText("");
            txtNutricion.setText("");
            txtZona.setText("");
            lblAvisoForm.setText("");

            btnGuardar.setDisable(false);
            btnActualizar.setDisable(true);
            stage.setScene(sceneFormulario);
        });


        btnEditar.setOnAction(event -> {
            Membresia m = tabla.getSelectionModel().getSelectedItem();
            txtCodigo.setText(m.getCodigo());
            txtCodigo.setDisable(true);
            txtTipo.setText(m.getTipo());
            txtDuracion.setText(String.valueOf(m.getDuracionMeses()));
            txtEstado.setText(m.getEstado());
            txtEstado.setDisable(false);
            txtRutSocio.setText(m.getSocio().getRut());
            txtNombreSocio.setText(m.getSocio().getNombreCompleto());
            txtTelefonoSocio.setText(m.getSocio().getTelefono());

            if (m instanceof MembresiaBasica) {
                MembresiaBasica mb = (MembresiaBasica) m;
                txtAccesoMusc.setText(mb.getAccesoMusculacion());
                txtHorario.setText(mb.getHorarioPermitido());
                txtAccesoMusc.setDisable(false);
                txtHorario.setDisable(false);
                txtClases.setDisable(true);
                txtEntrenador.setDisable(true);
                txtNutricion.setDisable(true);
                txtZona.setDisable(true);
            } else if (m instanceof MembresiaPremium) {
                MembresiaPremium mp = (MembresiaPremium) m;
                txtClases.setText(String.valueOf(mp.getClasesGrupales()));
                txtEntrenador.setText(mp.getEntrenadorPersonal());
                txtAccesoMusc.setDisable(true);
                txtHorario.setDisable(true);
                txtClases.setDisable(false);
                txtEntrenador.setDisable(false);
                txtNutricion.setDisable(true);
                txtZona.setDisable(true);
            } else if (m instanceof MembresiaDeluxe) {
                MembresiaDeluxe md = (MembresiaDeluxe) m;
                txtNutricion.setText(String.valueOf(md.getSesionesNutricion()));
                txtZona.setText(md.getZonaRecuperacion());
                txtAccesoMusc.setDisable(true);
                txtHorario.setDisable(true);
                txtClases.setDisable(true);
                txtEntrenador.setDisable(true);
                txtNutricion.setDisable(false);
                txtZona.setDisable(false);
            }

            btnGuardar.setDisable(true);
            btnActualizar.setDisable(false);
            lblAvisoForm.setText("");
            stage.setScene(sceneFormulario);
        });

        btnVolver.setOnAction(event -> {
            stage.setScene(scenePrincipal);
        });

        btnGuardar.setOnAction(event -> {
            try {
                String codigo = txtCodigo.getText();
                if (!codigo.matches("MEM-[0-9]{3}")) {
                    lblAvisoForm.setText("Error: Código debe tener formato MEM-001");
                    return;
                }
                String tipo = txtTipo.getText();
                if (!tipo.equals("Basica") && !tipo.equals("Premium") && !tipo.equals("Deluxe")) {
                    lblAvisoForm.setText("Error: Tipo debe ser Basica, Premium o Deluxe");
                    return;
                }
                int duracion = Integer.parseInt(txtDuracion.getText());
                if (duracion < 1 || duracion > 12) {
                    lblAvisoForm.setText("Error: Duración debe estar entre 1 y 12 meses");
                    return;
                }
                if (txtRutSocio.getText().isEmpty() || txtNombreSocio.getText().isEmpty() || txtTelefonoSocio.getText().length() != 9) {
                    lblAvisoForm.setText("Error: Complete datos del socio (teléfono 9 dígitos)");
                    return;
                }

                try (Connection con = DataBaseConnection.getConnection()) {

                    String sqlCheckSocio = "select * from socio where rut = ?";
                    PreparedStatement pstSocio = con.prepareStatement(sqlCheckSocio);
                    pstSocio.setString(1, txtRutSocio.getText());
                    ResultSet rsSocio = pstSocio.executeQuery();

                    if (!rsSocio.next()) {
                        String sqlInsSocio = "insert into socio(rut, nombre_completo, telefono) values(?,?,?)";
                        PreparedStatement pstInsSocio = con.prepareStatement(sqlInsSocio);
                        pstInsSocio.setString(1, txtRutSocio.getText());
                        pstInsSocio.setString(2, txtNombreSocio.getText());
                        pstInsSocio.setString(3, txtTelefonoSocio.getText());
                        pstInsSocio.executeUpdate();
                    }

                    String sql = "insert into membresia(codigo,tipo,duracion_meses,estado,rut_socio,acceso_musculacion,horario_permitido,clases_grupales,entrenador_personal,sesiones_nutricion,zona_recuperacion) values(?,?,?,?,?,?,?,?,?,?,?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, codigo);
                    pst.setString(2, tipo);
                    pst.setString(3, String.valueOf(duracion));
                    pst.setString(4, "Pago pendiente");
                    pst.setString(5, txtRutSocio.getText());
                    pst.setString(6, tipo.equals("Basica") ? txtAccesoMusc.getText() : "");
                    pst.setString(7, tipo.equals("Basica") ? txtHorario.getText() : "");
                    pst.setString(8, tipo.equals("Premium") ? txtClases.getText() : "0");
                    pst.setString(9, tipo.equals("Premium") ? txtEntrenador.getText() : "");
                    pst.setString(10, tipo.equals("Deluxe") ? txtNutricion.getText() : "0");
                    pst.setString(11, tipo.equals("Deluxe") ? txtZona.getText() : "");
                    pst.executeUpdate();


                    tabla.getItems().clear();
                    sql = "select * from membresia inner join socio on membresia.rut_socio = socio.rut";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        Socio s = new Socio(rs.getString("rut"), rs.getString("nombre_completo"), rs.getString("telefono"));
                        String t = rs.getString("tipo");
                        if (t.equals("Basica")) {
                            listaMembresias.add(new MembresiaBasica(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getString("acceso_musculacion"), rs.getString("horario_permitido")));
                        } else if (t.equals("Premium")) {
                            listaMembresias.add(new MembresiaPremium(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getInt("clases_grupales"), rs.getString("entrenador_personal")));
                        } else if (t.equals("Deluxe")) {
                            listaMembresias.add(new MembresiaDeluxe(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getInt("sesiones_nutricion"), rs.getString("zona_recuperacion")));
                        }
                    }
                    tabla.setItems(listaMembresias);

                    int sumaTotal = 0;
                    for (Membresia m : listaMembresias) {
                        int cantSocio = 0;
                        for (Membresia m2 : listaMembresias) {
                            if (m2.getSocio().getRut().equals(m.getSocio().getRut())) {
                                cantSocio++;
                            }
                        }
                        sumaTotal = sumaTotal + m.calcularCostoConDescuento(cantSocio);
                    }
                    lblTotalRegistros.setText("Total Membresías: " + listaMembresias.size());
                    lblSumaValores.setText("Suma Total Cobros: $" + sumaTotal);

                    stage.setScene(scenePrincipal);
                } catch (SQLException e) {
                    lblAvisoForm.setText("Error SQL: Código repetido o datos inválidos");
                }
            } catch (NumberFormatException e) {
                lblAvisoForm.setText("Error: Los campos numéricos deben contener números válidos");
            }
        });

        btnActualizar.setOnAction(event -> {
            try {
                String tipo = txtTipo.getText();
                int duracion = Integer.parseInt(txtDuracion.getText());
                String estado = txtEstado.getText();
                if (!estado.equals("Pendiente Pago") && !estado.equals("Activa") && !estado.equals("Vencida")) {
                    lblAvisoForm.setText("Error: Estado debe ser Pendiente Pago, Activa o Vencida");
                    return;
                }

                try (Connection con = DataBaseConnection.getConnection()) {
                    String sql = "update membresia set tipo = ?, duracion_meses = ?, estado = ?, acceso_musculacion = ?, horario_permitido = ?, clases_grupales = ?, entrenador_personal = ?, sesiones_nutricion = ?, zona_recuperacion = ? where codigo = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, tipo);
                    pst.setString(2, String.valueOf(duracion));
                    pst.setString(3, estado);
                    pst.setString(4, tipo.equals("Basica") ? txtAccesoMusc.getText() : "");
                    pst.setString(5, tipo.equals("Basica") ? txtHorario.getText() : "");
                    pst.setString(6, tipo.equals("Premium") ? txtClases.getText() : "0");
                    pst.setString(7, tipo.equals("Premium") ? txtEntrenador.getText() : "");
                    pst.setString(8, tipo.equals("Deluxe") ? txtNutricion.getText() : "0");
                    pst.setString(9, tipo.equals("Deluxe") ? txtZona.getText() : "");
                    pst.setString(10, txtCodigo.getText());
                    pst.executeUpdate();

                    tabla.getItems().clear();
                    sql = "select * from membresia inner join socio on membresia.rut_socio = socio.rut";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        Socio s = new Socio(rs.getString("rut"), rs.getString("nombre_completo"), rs.getString("telefono"));
                        String t = rs.getString("tipo");
                        if (t.equals("Basica")) {
                            listaMembresias.add(new MembresiaBasica(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getString("acceso_musculacion"), rs.getString("horario_permitido")));
                        } else if (t.equals("Premium")) {
                            listaMembresias.add(new MembresiaPremium(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getInt("clases_grupales"), rs.getString("entrenador_personal")));
                        } else if (t.equals("Deluxe")) {
                            listaMembresias.add(new MembresiaDeluxe(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getInt("sesiones_nutricion"), rs.getString("zona_recuperacion")));
                        }
                    }
                    tabla.setItems(listaMembresias);

                    int sumaTotal = 0;
                    for (Membresia m : listaMembresias) {
                        int cantSocio = 0;
                        for (Membresia m2 : listaMembresias) {
                            if (m2.getSocio().getRut().equals(m.getSocio().getRut())) {
                                cantSocio++;
                            }
                        }
                        sumaTotal = sumaTotal + m.calcularCostoConDescuento(cantSocio);
                    }
                    lblTotalRegistros.setText("Total Membresías: " + listaMembresias.size());
                    lblSumaValores.setText("Suma Total Cobros: $" + sumaTotal);

                    stage.setScene(scenePrincipal);
                } catch (SQLException e) {
                    lblAvisoForm.setText("Error al actualizar en MySQL");
                }
            } catch (NumberFormatException e) {
                lblAvisoForm.setText("Error: Revise los campos numéricos");
            }
        });

        btnEliminar.setOnAction(event -> {
            Membresia seleccionada = tabla.getSelectionModel().getSelectedItem();
            try (Connection con = DataBaseConnection.getConnection()) {
                String sql = "delete from membresia where codigo = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, seleccionada.getCodigo());
                pst.executeUpdate();

                tabla.getItems().clear();
                sql = "select * from membresia inner join socio on membresia.rut_socio = socio.rut";
                pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    Socio s = new Socio(rs.getString("rut"), rs.getString("nombre_completo"), rs.getString("telefono"));
                    String t = rs.getString("tipo");
                    if (t.equals("Basica")) {
                        listaMembresias.add(new MembresiaBasica(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getString("acceso_musculacion"), rs.getString("horario_permitido")));
                    } else if (t.equals("Premium")) {
                        listaMembresias.add(new MembresiaPremium(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getInt("clases_grupales"), rs.getString("entrenador_personal")));
                    } else if (t.equals("Deluxe")) {
                        listaMembresias.add(new MembresiaDeluxe(rs.getString("codigo"), rs.getInt("duracion_meses"), rs.getString("estado"), s, rs.getInt("sesiones_nutricion"), rs.getString("zona_recuperacion")));
                    }
                }
                tabla.setItems(listaMembresias);

                int sumaTotal = 0;
                for (Membresia m : listaMembresias) {
                    int cantSocio = 0;
                    for (Membresia m2 : listaMembresias) {
                        if (m2.getSocio().getRut().equals(m.getSocio().getRut())) {
                            cantSocio++;
                        }
                    }
                    sumaTotal = sumaTotal + m.calcularCostoConDescuento(cantSocio);
                }
                lblTotalRegistros.setText("Total Membresías: " + listaMembresias.size());
                lblSumaValores.setText("Suma Total Cobros: $" + sumaTotal);
            } catch (SQLException e) {
                System.out.println("Error");
            }
        });

        Scene scene = new Scene(vbIngresar, 350, 300);
        stage.setTitle("Login - Gimnasio TitanFit");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
