package com.example.repository;

import com.example.model.Performance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class PerformanceRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit la table et crée l'objet
    private Performance link_data(ResultSet rs) throws SQLException {
        Performance p = new Performance();
        p.setID_perf(rs.getInt("id_perf"));
        p.setVitesse_pointe(rs.getInt("vitesse_pointe"));
        p.setRapport_poids_puissance(rs.getDouble("rapport_poids_puissance"));
        p.setId_vehicule(rs.getInt("id_vehicule"));
        return p;
    }

    //findAll
    public List<Performance> findAll() {
        String sql = "SELECT id_perf, vitesse_pointe, rapport_poids_puissance, id_vehicule FROM performance";
        List<Performance> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll performance", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById
    public Performance findById(Integer id) {
        String sql = "SELECT id_perf, vitesse_pointe, rapport_poids_puissance, id_vehicule "
                   + "FROM performance WHERE id_perf = ?";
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
            throw new RuntimeException("Erreur SQL findById performance id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //findByVehiculeId
    public Performance findByVehiculeId(Integer idVehicule) {
        String sql = "SELECT id_perf, vitesse_pointe, rapport_poids_puissance, id_vehicule "
                   + "FROM performance WHERE id_vehicule = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idVehicule);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return link_data(rs);
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findByVehiculeId performance idVehicule=" + idVehicule, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Performance save(Performance p) {
        if (p.getID_perf() == null || p.getID_perf() == 0) {
            String sql = "INSERT INTO performance "
                       + "(vitesse_pointe, rapport_poids_puissance, id_vehicule) "
                       + "VALUES (?, ?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, p.getVitesse_pointe());
                    ps.setDouble(2, p.getRapport_poids_puissance());
                    ps.setInt(3, p.getId_vehicule());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) p.setID_perf(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT performance", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE performance "
                       + "SET vitesse_pointe = ?, rapport_poids_puissance = ?, id_vehicule = ? "
                       + "WHERE id_perf = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, p.getVitesse_pointe());
                    ps.setDouble(2, p.getRapport_poids_puissance());
                    ps.setInt(3, p.getId_vehicule());
                    ps.setInt(4, p.getID_perf());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE performance id=" + p.getID_perf(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return p;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM performance WHERE id_perf = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE performance id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
