package com.example.repository;

import com.example.model.Moteur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class MoteurRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit la table et renvoie l'objet
    public static Moteur link_data(ResultSet rs) throws SQLException {
        Moteur m = new Moteur();
        m.setID_moteur(rs.getInt("id_moteur"));
        m.setType_motorisation(rs.getString("type_motorisation"));
        m.setArchitecture(rs.getString("architecture"));
        return m;
    }

    public static Moteur mapRowWithAlias(ResultSet rs, String aliasIdMoteur) throws SQLException {
        Moteur m = new Moteur();
        m.setID_moteur(rs.getInt(aliasIdMoteur));
        m.setType_motorisation(rs.getString("type_motorisation"));
        m.setArchitecture(rs.getString("architecture"));
        return m;
    }

    //findAll
    public List<Moteur> findAll() {
        String sql = "SELECT id_moteur, type_motorisation, architecture FROM moteur";
        List<Moteur> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll moteur", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById
    public Moteur findById(Integer id) {
        String sql = "SELECT id_moteur, type_motorisation, architecture FROM moteur WHERE id_moteur = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return link_data(rs);
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findById moteur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Moteur save(Moteur m) {
        if (m.getID_moteur() == null || m.getID_moteur() == 0) {
            String sql = "INSERT INTO moteur (type_motorisation, architecture) VALUES (?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, m.getType_motorisation());
                    ps.setString(2, m.getArchitecture());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) m.setID_moteur(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT moteur", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE moteur SET type_motorisation = ?, architecture = ? WHERE id_moteur = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, m.getType_motorisation());
                    ps.setString(2, m.getArchitecture());
                    ps.setInt(3, m.getID_moteur());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE moteur id=" + m.getID_moteur(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return m;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM moteur WHERE id_moteur = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE moteur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
