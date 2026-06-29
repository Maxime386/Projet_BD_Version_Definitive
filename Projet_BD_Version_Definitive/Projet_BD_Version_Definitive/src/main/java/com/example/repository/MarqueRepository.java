package com.example.repository;

import com.example.model.Marque;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class MarqueRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit la table et renvoie l'objet
    public static Marque link_data(ResultSet rs) throws SQLException {
        Marque m = new Marque();
        m.setID_marque(rs.getInt("id_marque"));
        m.setNom_marque(rs.getString("nom_marque"));
        return m;
    }

    public static Marque mapRowWithAlias(ResultSet rs, String aliasIdMarque) throws SQLException {
        Marque m = new Marque();
        m.setID_marque(rs.getInt(aliasIdMarque));
        m.setNom_marque(rs.getString("nom_marque"));
        return m;
    }

    //findAll
    public List<Marque> findAll() {
        String sql = "SELECT id_marque, nom_marque FROM marque";
        List<Marque> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll marque", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById
    public Marque findById(Integer id) {
        String sql = "SELECT id_marque, nom_marque FROM marque WHERE id_marque = ?";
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
            throw new RuntimeException("Erreur SQL findById marque id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Marque save(Marque m) {
        if (m.getID_marque() == null || m.getID_marque() == 0) {
            String sql = "INSERT INTO marque (nom_marque) VALUES (?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, m.getNom_marque());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) m.setID_marque(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT marque", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE marque SET nom_marque = ? WHERE id_marque = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, m.getNom_marque());
                    ps.setInt(2, m.getID_marque());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE marque id=" + m.getID_marque(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return m;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM marque WHERE id_marque = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE marque id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
