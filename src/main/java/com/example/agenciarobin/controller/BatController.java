package com.example.agenciarobin.controller;

import com.example.agenciarobin.dao.AyudanteDAO;
import com.example.agenciarobin.model.Ayudante;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;

public class BatController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Ayudante> tablaAyudantes;
    @FXML private TableColumn<Ayudante, String> colCodigo;
    @FXML private TableColumn<Ayudante, String> colAlias;
    @FXML private TableColumn<Ayudante, String> colTipo;
    @FXML private TableColumn<Ayudante, String> colHeroe;
    @FXML private TableColumn<Ayudante, String> colEstado;
    @FXML private TableColumn<Ayudante, Number> colPago;
    @FXML private Label lblMensaje;

    private final ObservableList<Ayudante> ayudantes = FXCollections.observableArrayList();
    private FilteredList<Ayudante> filtrados;
    private final AyudanteDAO dao = new AyudanteDAO();

    @FXML
    private void initialize() {
        configurarTabla();
        configurarBusqueda();
        recargarTabla();
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colAlias.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAlias()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipo()));
        colHeroe.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getHeroe().getAlias()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colPago.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().calcularPago()));

        NumberFormat formatoPesos = NumberFormat.getIntegerInstance(Locale.forLanguageTag("es-CL"));
        colPago.setCellFactory(columna -> new TableCell<>() {
            @Override
            protected void updateItem(Number valor, boolean vacia) {
                super.updateItem(valor, vacia);
                setText(vacia || valor == null ? null : "$" + formatoPesos.format(valor.intValue()));
            }
        });

        filtrados = new FilteredList<>(ayudantes, a -> true);
        tablaAyudantes.setItems(filtrados);
    }

    private void configurarBusqueda() {
        txtBuscar.textProperty().addListener((obs, anterior, actual) -> {
            String texto = actual.trim().toLowerCase();
            filtrados.setPredicate(a -> texto.isEmpty()
                    || a.getCodigo().toLowerCase().contains(texto)
                    || a.getHeroe().getAlias().toLowerCase().contains(texto));
        });
    }

    @FXML
    private void abrirNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void abrirEditar() {
        Ayudante seleccionado = tablaAyudantes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("TIENES QUE SELECCION MINIMO UN AYUDANTE!!!!");
            return;
        }
        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(Ayudante ayudante) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    BatController.class.getResource("/com/example/agenciarobin/formulario-view.fxml"));
            Parent root = loader.load();

            FormularioController formulario = loader.getController();
            formulario.setAyudante(ayudante);

            Scene scene = new Scene(root);
            scene.getStylesheets().add(
                    BatController.class.getResource("/com/example/agenciarobin/styles.css").toExternalForm());

            Stage ventana = new Stage();
            ventana.setTitle(ayudante == null ? "Nuevo ayudante" : "Editar ayudante");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.setScene(scene);
            ventana.showAndWait();

            if (formulario.isGuardado()) {
                recargarTabla();
                mostrarMensaje(ayudante == null ? "Ayudante registrado" : "Ayudante actualizado");
            }
        } catch (IOException e) {
            mostrarMensaje("no se pudo abrir el formularo: " + e.getMessage());
        }
    }

    @FXML
    private void eliminar() {
        Ayudante seleccionado = tablaAyudantes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("elige un ayudante para eliminar");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar eliminacion");
        alerta.setHeaderText(null);
        alerta.setContentText("¿desea eliminar a " + seleccionado.getAlias()
                + " (" + seleccionado.getCodigo() + ")?");
        Optional<ButtonType> respuesta = alerta.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                dao.eliminar(seleccionado.getCodigo());
            } catch (SQLException e) {
                mostrarMensaje("error al eliminar la informacion: " + e.getMessage());
                return;
            }
            recargarTabla();
            mostrarMensaje(seleccionado.getCodigo() + " eliminado");
        }
    }

    private void recargarTabla() {
        try {
            ayudantes.setAll(dao.obtenerTodos());
            mostrarMensaje(ayudantes.size() + " ayudante registrado");
        } catch (SQLException e) {
            ayudantes.clear();
            mostrarMensaje("error al leer la informacion: " + e.getMessage());
        }
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}
