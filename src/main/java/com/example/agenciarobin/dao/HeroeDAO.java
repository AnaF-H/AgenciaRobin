package com.example.agenciarobin.dao;

import com.example.agenciarobin.model.Heroe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HeroeDAO {

    public List<Heroe> obtenerTodos() throws SQLException {
        List<Heroe> lista = new ArrayList<>();
        String sql = "SELECT * FROM heroe";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Heroe heroe = new Heroe(rs.getString("alias"),
                        rs.getString("ciudad"),
                        rs.getInt("nivel_amenaza"));
                lista.add(heroe);
            }
        }
        return lista;
    }

    public void insertar(Heroe heroe) throws SQLException {
        String sql = "INSERT INTO heroe (alias, ciudad, nivel_amenaza) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, heroe.getAlias());
            stmt.setString(2, heroe.getCiudad());
            stmt.setInt(3, heroe.getNivelAmenaza());
            stmt.executeUpdate();
        }
    }

    public Heroe buscarPorAlias(String alias) throws SQLException {
        String sql = "SELECT * FROM heroe WHERE alias = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, alias);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Heroe(rs.getString("alias"),
                            rs.getString("ciudad"),
                            rs.getInt("nivel_amenaza"));
                }
            }
        }
        return null;
    }
}
