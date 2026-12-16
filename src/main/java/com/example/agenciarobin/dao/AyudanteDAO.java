package com.example.agenciarobin.dao;

import com.example.agenciarobin.model.ArtesMarciales;
import com.example.agenciarobin.model.Ayudante;
import com.example.agenciarobin.model.FuerzaBruta;
import com.example.agenciarobin.model.Heroe;
import com.example.agenciarobin.model.Intelecto;
import com.example.agenciarobin.model.Liderazgo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AyudanteDAO {

    private final HeroeDAO heroeDAO = new HeroeDAO();

    // ---------- LEER ----------

    public List<Ayudante> obtenerTodos() throws SQLException {
        List<Ayudante> lista = new ArrayList<>();
        String sql = "SELECT * FROM ayudante";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String alias = rs.getString("alias");
                int anios = rs.getInt("anios_experiencia");
                int casos = rs.getInt("casos_resueltos");
                Heroe heroe = heroeDAO.buscarPorAlias(rs.getString("heroe_alias"));
                int tipoId = rs.getInt("tipo_id");

                Ayudante ayudante;
                if (tipoId == 1) {
                    ayudante = leerIntelecto(conn, codigo, alias, anios, casos, heroe);
                } else if (tipoId == 2) {
                    ayudante = leerFuerzaBruta(conn, codigo, alias, anios, casos, heroe);
                } else if (tipoId == 3) {
                    ayudante = leerLiderazgo(conn, codigo, alias, anios, casos, heroe);
                } else {
                    ayudante = leerArtesMarciales(conn, codigo, alias, anios, casos, heroe);
                }
                ayudante.setEstado(rs.getString("estado"));
                lista.add(ayudante);
            }
        }
        return lista;
    }

    private Ayudante leerIntelecto(Connection conn, String codigo, String alias,
                                   int anios, int casos, Heroe heroe) throws SQLException {
        String sql = "SELECT * FROM intelecto WHERE ayudante_codigo = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return new Intelecto(codigo, alias, anios, casos, heroe,
                        rs.getInt("nivel_estrategia"), rs.getInt("defensa"));
            }
        }
    }

    private Ayudante leerFuerzaBruta(Connection conn, String codigo, String alias,
                                     int anios, int casos, Heroe heroe) throws SQLException {
        String sql = "SELECT * FROM fuerza_bruta WHERE ayudante_codigo = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return new FuerzaBruta(codigo, alias, anios, casos, heroe,
                        rs.getInt("resistencia"), rs.getInt("manejo_armas"));
            }
        }
    }

    private Ayudante leerLiderazgo(Connection conn, String codigo, String alias,
                                   int anios, int casos, Heroe heroe) throws SQLException {
        String sql = "SELECT * FROM liderazgo WHERE ayudante_codigo = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return new Liderazgo(codigo, alias, anios, casos, heroe,
                        rs.getInt("nivel_liderazgo"), rs.getInt("agilidad"));
            }
        }
    }

    private Ayudante leerArtesMarciales(Connection conn, String codigo, String alias,
                                        int anios, int casos, Heroe heroe) throws SQLException {
        String sql = "SELECT * FROM artes_marciales WHERE ayudante_codigo = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return new ArtesMarciales(codigo, alias, anios, casos, heroe,
                        rs.getInt("nivel_combate"), rs.getInt("disciplina"));
            }
        }
    }

    // ---------- INSERTAR ----------

    public void insertar(Ayudante ayudante) throws SQLException {
        String sql = "INSERT INTO ayudante (codigo, alias, anios_experiencia, casos_resueltos, "
                + "estado, heroe_alias, tipo_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ayudante.getCodigo());
            stmt.setString(2, ayudante.getAlias());
            stmt.setInt(3, ayudante.getAniosExperiencia());
            stmt.setInt(4, ayudante.getCasosResueltos());
            stmt.setString(5, ayudante.getEstado());
            stmt.setString(6, ayudante.getHeroe().getAlias());
            stmt.setInt(7, obtenerTipoId(ayudante));
            stmt.executeUpdate();

            insertarDatosPropios(conn, ayudante);
        }
    }

    private int obtenerTipoId(Ayudante ayudante) {
        if (ayudante instanceof Intelecto) {
            return 1;
        } else if (ayudante instanceof FuerzaBruta) {
            return 2;
        } else if (ayudante instanceof Liderazgo) {
            return 3;
        }
        return 4;
    }

    private void insertarDatosPropios(Connection conn, Ayudante ayudante) throws SQLException {
        if (ayudante instanceof Intelecto) {
            Intelecto i = (Intelecto) ayudante;
            String sql = "INSERT INTO intelecto (ayudante_codigo, nivel_estrategia, defensa) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, i.getCodigo());
                stmt.setInt(2, i.getNivelEstrategia());
                stmt.setInt(3, i.getDefensa());
                stmt.executeUpdate();
            }
        } else if (ayudante instanceof FuerzaBruta) {
            FuerzaBruta f = (FuerzaBruta) ayudante;
            String sql = "INSERT INTO fuerza_bruta (ayudante_codigo, resistencia, manejo_armas) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, f.getCodigo());
                stmt.setInt(2, f.getResistencia());
                stmt.setInt(3, f.getManejoArmas());
                stmt.executeUpdate();
            }
        } else if (ayudante instanceof Liderazgo) {
            Liderazgo l = (Liderazgo) ayudante;
            String sql = "INSERT INTO liderazgo (ayudante_codigo, nivel_liderazgo, agilidad) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, l.getCodigo());
                stmt.setInt(2, l.getNivelLiderazgo());
                stmt.setInt(3, l.getAgilidad());
                stmt.executeUpdate();
            }
        } else {
            ArtesMarciales a = (ArtesMarciales) ayudante;
            String sql = "INSERT INTO artes_marciales (ayudante_codigo, nivel_combate, disciplina) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, a.getCodigo());
                stmt.setInt(2, a.getNivelCombate());
                stmt.setInt(3, a.getDisciplina());
                stmt.executeUpdate();
            }
        }
    }
    // ---------- ELIMINAR ----------

    public void eliminar(String codigo) throws SQLException {
        try (Connection conn = ConexionBD.conectar()) {
            borrar(conn, "DELETE FROM intelecto WHERE ayudante_codigo = ?", codigo);
            borrar(conn, "DELETE FROM fuerza_bruta WHERE ayudante_codigo = ?", codigo);
            borrar(conn, "DELETE FROM liderazgo WHERE ayudante_codigo = ?", codigo);
            borrar(conn, "DELETE FROM artes_marciales WHERE ayudante_codigo = ?", codigo);
            borrar(conn, "DELETE FROM ayudante WHERE codigo = ?", codigo);
        }
    }

    private void borrar(Connection conn, String sql, String codigo) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            stmt.executeUpdate();
        }
    }

    // ---------- ACTUALIZAR ----------

    public void actualizar(Ayudante ayudante) throws SQLException {
        String sql = "UPDATE ayudante SET alias = ?, anios_experiencia = ?, casos_resueltos = ?, "
                + "estado = ?, heroe_alias = ? WHERE codigo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ayudante.getAlias());
            stmt.setInt(2, ayudante.getAniosExperiencia());
            stmt.setInt(3, ayudante.getCasosResueltos());
            stmt.setString(4, ayudante.getEstado());
            stmt.setString(5, ayudante.getHeroe().getAlias());
            stmt.setString(6, ayudante.getCodigo());
            stmt.executeUpdate();

            actualizarDatosPropios(conn, ayudante);
        }
    }

    private void actualizarDatosPropios(Connection conn, Ayudante ayudante) throws SQLException {
        if (ayudante instanceof Intelecto) {
            Intelecto i = (Intelecto) ayudante;
            String sql = "UPDATE intelecto SET nivel_estrategia = ?, defensa = ? WHERE ayudante_codigo = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, i.getNivelEstrategia());
                stmt.setInt(2, i.getDefensa());
                stmt.setString(3, i.getCodigo());
                stmt.executeUpdate();
            }
        } else if (ayudante instanceof FuerzaBruta) {
            FuerzaBruta f = (FuerzaBruta) ayudante;
            String sql = "UPDATE fuerza_bruta SET resistencia = ?, manejo_armas = ? WHERE ayudante_codigo = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, f.getResistencia());
                stmt.setInt(2, f.getManejoArmas());
                stmt.setString(3, f.getCodigo());
                stmt.executeUpdate();
            }
        } else if (ayudante instanceof Liderazgo) {
            Liderazgo l = (Liderazgo) ayudante;
            String sql = "UPDATE liderazgo SET nivel_liderazgo = ?, agilidad = ? WHERE ayudante_codigo = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, l.getNivelLiderazgo());
                stmt.setInt(2, l.getAgilidad());
                stmt.setString(3, l.getCodigo());
                stmt.executeUpdate();
            }
        } else {
            ArtesMarciales a = (ArtesMarciales) ayudante;
            String sql = "UPDATE artes_marciales SET nivel_combate = ?, disciplina = ? WHERE ayudante_codigo = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, a.getNivelCombate());
                stmt.setInt(2, a.getDisciplina());
                stmt.setString(3, a.getCodigo());
                stmt.executeUpdate();
            }
        }
    }
}
