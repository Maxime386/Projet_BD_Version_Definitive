package com.example.repository;

import com.example.model.Gestion_usage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class GestionUsageRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit la table et en fait un objet
    private Gestion_usage link_data(ResultSet rs) throws SQLException {
        Gestion_usage g = new Gestion_usage();
        g.setID_usage(rs.getInt("id_usage"));
        g.setConsomation_moyenne(rs.getDouble("consomation_moyenne"));
        g.setAutonomie(rs.getInt("autonomie"));
        g.setTaxes_annuelles(rs.getDouble("taxes_annuelles"));
        g.setChevaux_fiscaux(rs.getInt("chevaux_fiscaux"));
        g.setID_vehicule(rs.getInt("id_vehicule"));
        return g;
    }

    //findAll
    public List<Gestion_usage> findAll() {
        String sql = "SELECT id_usage, consomation_moyenne, autonomie, taxes_annuelles, "
                   + "       chevaux_fiscaux, id_vehicule FROM gestion_usage";
        List<Gestion_usage> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll gestion_usage", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById
    public Gestion_usage findById(Integer id) {
        String sql = "SELECT id_usage, consomation_moyenne, autonomie, taxes_annuelles, "
                   + "       chevaux_fiscaux, id_vehicule FROM gestion_usage WHERE id_usage = ?";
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
            throw new RuntimeException("Erreur SQL findById gestion_usage id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //findByVehiculeId
    public Gestion_usage findByVehiculeId(Integer idVehicule) {
        String sql = "SELECT id_usage, consomation_moyenne, autonomie, taxes_annuelles, "
                   + "       chevaux_fiscaux, id_vehicule FROM gestion_usage WHERE id_vehicule = ?";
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
            throw new RuntimeException("Erreur SQL findByVehiculeId gestion_usage idVehicule=" + idVehicule, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Gestion_usage save(Gestion_usage g) {
        if (g.getID_usage() == null || g.getID_usage() == 0) {
            String sql = "INSERT INTO gestion_usage "
                       + "(consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) "
                       + "VALUES (?, ?, ?, ?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setDouble(1, g.getConsomation_moyenne());
                    ps.setInt(2, g.getAutonomie());
                    ps.setDouble(3, g.getTaxes_annuelles());
                    ps.setInt(4, g.getChevaux_fiscaux());
                    ps.setInt(5, g.getID_vehicule());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) g.setID_usage(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT gestion_usage", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE gestion_usage "
                       + "SET consomation_moyenne = ?, autonomie = ?, taxes_annuelles = ?, "
                       + "    chevaux_fiscaux = ?, id_vehicule = ? "
                       + "WHERE id_usage = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setDouble(1, g.getConsomation_moyenne());
                    ps.setInt(2, g.getAutonomie());
                    ps.setDouble(3, g.getTaxes_annuelles());
                    ps.setInt(4, g.getChevaux_fiscaux());
                    ps.setInt(5, g.getID_vehicule());
                    ps.setInt(6, g.getID_usage());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE gestion_usage id=" + g.getID_usage(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return g;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM gestion_usage WHERE id_usage = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE gestion_usage id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
