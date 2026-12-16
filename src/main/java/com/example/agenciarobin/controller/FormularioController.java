package com.example.agenciarobin.controller;

import com.example.agenciarobin.dao.AyudanteDAO;
import com.example.agenciarobin.dao.HeroeDAO;
import com.example.agenciarobin.model.ArtesMarciales;
import com.example.agenciarobin.model.Ayudante;
import com.example.agenciarobin.model.FuerzaBruta;
import com.example.agenciarobin.model.Heroe;
import com.example.agenciarobin.model.Intelecto;
import com.example.agenciarobin.model.Liderazgo;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;

public class FormularioController {

    private static final String INTELECTO = "Intelecto";
    private static final String FUERZA_BRUTA = "Fuerza Bruta";
    private static final String LIDERAZGO = "Liderazgo";
    private static final String ARTES_MARCIALES = "Artes Marciales";

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtAlias;
    @FXML private TextField txtAnios;
    @FXML private TextField txtCasos;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private ComboBox<String> cmbHeroe;
    @FXML private CheckBox chkHeroeNuevo;
    @FXML private TextField txtHeroeAlias;
    @FXML private TextField txtHeroeCiudad;
    @FXML private TextField txtHeroeAmenaza;

    @FXML private TextField txtEstrategia;
    @FXML private TextField txtDefensa;
    @FXML private TextField txtResistencia;
    @FXML private TextField txtManejoArmas;
    @FXML private TextField txtLiderazgo;
    @FXML private TextField txtAgilidad;
    @FXML private TextField txtCombate;
    @FXML private TextField txtDisciplina;

    @FXML private Label lblError;

    private final AyudanteDAO ayudanteDAO = new AyudanteDAO();
    private final HeroeDAO heroeDAO = new HeroeDAO();

    private Ayudante ayudanteEnEdicion;
    private boolean guardado;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(
                INTELECTO, FUERZA_BRUTA, LIDERAZGO, ARTES_MARCIALES));
        cmbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        cmbEstado.setItems(FXCollections.observableArrayList(Ayudante.ESTADOS));
        cmbEstado.setValue(Ayudante.ESTADOS[0]);
        cmbEstado.setDisable(true);

        chkHeroeNuevo.selectedProperty().addListener((obs, anterior, actual) -> actualizarCamposHeroe());

        cargarHeroes();
        actualizarCamposPorTipo();
        actualizarCamposHeroe();
    }


    public void setAyudante(Ayudante ayudante) {
        ayudanteEnEdicion = ayudante;
        if (ayudante == null) {
            return;
        }

        cmbTipo.setValue(ayudante.getTipo());
        cmbTipo.setDisable(true);
        txtCodigo.setText(ayudante.getCodigo());
        txtCodigo.setDisable(true);
        txtAlias.setText(ayudante.getAlias());
        txtAnios.setText(String.valueOf(ayudante.getAniosExperiencia()));
        txtCasos.setText(String.valueOf(ayudante.getCasosResueltos()));
        cmbEstado.setValue(ayudante.getEstado());
        cmbEstado.setDisable(false);
        cmbHeroe.setValue(ayudante.getHeroe().getAlias());

        if (ayudante instanceof Intelecto) {
            Intelecto i = (Intelecto) ayudante;
            txtEstrategia.setText(String.valueOf(i.getNivelEstrategia()));
            txtDefensa.setText(String.valueOf(i.getDefensa()));
        } else if (ayudante instanceof FuerzaBruta) {
            FuerzaBruta f = (FuerzaBruta) ayudante;
            txtResistencia.setText(String.valueOf(f.getResistencia()));
            txtManejoArmas.setText(String.valueOf(f.getManejoArmas()));
        } else if (ayudante instanceof Liderazgo) {
            Liderazgo l = (Liderazgo) ayudante;
            txtLiderazgo.setText(String.valueOf(l.getNivelLiderazgo()));
            txtAgilidad.setText(String.valueOf(l.getAgilidad()));
        } else if (ayudante instanceof ArtesMarciales) {
            ArtesMarciales a = (ArtesMarciales) ayudante;
            txtCombate.setText(String.valueOf(a.getNivelCombate()));
            txtDisciplina.setText(String.valueOf(a.getDisciplina()));
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    @FXML
    private void guardar() {
        try {
            Heroe heroe = obtenerHeroe();
            Ayudante ayudante = crearAyudante(heroe);

            if (ayudanteEnEdicion == null) {
                verificarCodigoLibre(ayudante.getCodigo());
            }
            if (chkHeroeNuevo.isSelected()) {
                heroeDAO.insertar(heroe);
            }
            if (ayudanteEnEdicion == null) {
                ayudanteDAO.insertar(ayudante);
            } else {
                ayudanteDAO.actualizar(ayudante);
            }

            guardado = true;
            cerrar();
        } catch (IllegalArgumentException e) {
            lblError.setText(e.getMessage());
        } catch (SQLException e) {
            lblError.setText("error al guardar la informacion: " + e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        Stage ventana = (Stage) lblError.getScene().getWindow();
        ventana.close();
    }

    private Heroe obtenerHeroe() throws SQLException {
        if (chkHeroeNuevo.isSelected()) {
            Heroe nuevo = new Heroe(txtHeroeAlias.getText(), txtHeroeCiudad.getText(),
                    leerEntero(txtHeroeAmenaza, "nivel de amenaza"));
            if (heroeDAO.buscarPorAlias(nuevo.getAlias()) != null) {
                throw new IllegalArgumentException("Ya existe un heroe con este alias" + nuevo.getAlias());
            }
            return nuevo;
        }

        String alias = cmbHeroe.getValue();
        if (alias == null) {
            throw new IllegalArgumentException("Heroe: selecciona uno o registra");
        }
        return heroeDAO.buscarPorAlias(alias);
    }

    private Ayudante crearAyudante(Heroe heroe) {
        String tipo = cmbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo: selecciona un tipo de ayudante");
        }

        String codigo = txtCodigo.getText().trim();
        String alias = txtAlias.getText();
        int anios = leerEntero(txtAnios, "Años de experiencia");
        int casos = leerEntero(txtCasos, "Casos resueltos");

        Ayudante ayudante;
        if (INTELECTO.equals(tipo)) {
            ayudante = new Intelecto(codigo, alias, anios, casos, heroe,
                    leerEntero(txtEstrategia, "Nivel de estrategia"),
                    leerEntero(txtDefensa, "Defensa"));
        } else if (FUERZA_BRUTA.equals(tipo)) {
            ayudante = new FuerzaBruta(codigo, alias, anios, casos, heroe,
                    leerEntero(txtResistencia, "Resistencia"),
                    leerEntero(txtManejoArmas, "Manejo de armas"));
        } else if (LIDERAZGO.equals(tipo)) {
            ayudante = new Liderazgo(codigo, alias, anios, casos, heroe,
                    leerEntero(txtLiderazgo, "Nivel de liderazgo"),
                    leerEntero(txtAgilidad, "Agilidad"));
        } else {
            ayudante = new ArtesMarciales(codigo, alias, anios, casos, heroe,
                    leerEntero(txtCombate, "Nivel de combate"),
                    leerEntero(txtDisciplina, "Disciplina"));
        }
        ayudante.setEstado(cmbEstado.getValue());
        return ayudante;
    }

    private int leerEntero(TextField campo, String nombre) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nombre + ": debe ser un numero entero");
        }
    }

    private void verificarCodigoLibre(String codigo) throws SQLException {
        for (Ayudante a : ayudanteDAO.obtenerTodos()) {
            if (a.getCodigo().equals(codigo)) {
                throw new IllegalArgumentException("ya existe un ayudante con ese codigo " + codigo);
            }
        }
    }

    private void cargarHeroes() {
        try {
            for (Heroe h : heroeDAO.obtenerTodos()) {
                cmbHeroe.getItems().add(h.getAlias());
            }
        } catch (SQLException e) {
            lblError.setText("error al leer los heroes: " + e.getMessage());
        }
    }

    private void actualizarCamposPorTipo() {
        String tipo = cmbTipo.getValue();
        txtEstrategia.setDisable(!INTELECTO.equals(tipo));
        txtDefensa.setDisable(!INTELECTO.equals(tipo));
        txtResistencia.setDisable(!FUERZA_BRUTA.equals(tipo));
        txtManejoArmas.setDisable(!FUERZA_BRUTA.equals(tipo));
        txtLiderazgo.setDisable(!LIDERAZGO.equals(tipo));
        txtAgilidad.setDisable(!LIDERAZGO.equals(tipo));
        txtCombate.setDisable(!ARTES_MARCIALES.equals(tipo));
        txtDisciplina.setDisable(!ARTES_MARCIALES.equals(tipo));
    }

    private void actualizarCamposHeroe() {
        boolean nuevo = chkHeroeNuevo.isSelected();
        cmbHeroe.setDisable(nuevo);
        txtHeroeAlias.setDisable(!nuevo);
        txtHeroeCiudad.setDisable(!nuevo);
        txtHeroeAmenaza.setDisable(!nuevo);
    }
}
