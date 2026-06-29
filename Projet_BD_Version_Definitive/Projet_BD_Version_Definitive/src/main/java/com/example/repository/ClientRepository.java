package com.example.repository;

import com.example.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.*;


@Repository
public class ClientRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit la table avec la requête et crée les objets
    private Client link_data(ResultSet rs) throws SQLException {
        Client c = new Client();
        c.setIdUser(rs.getInt("id_user"));
        c.setSoldeVirtuel(rs.getDouble("solde_virtuel"));
        return c;
    }

    //findById
    public Client findById(Integer id) {
        String sql = "SELECT id_user, solde_virtuel FROM client WHERE id_user = ?";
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
            throw new RuntimeException("Erreur SQL findById client id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //existsById
    public boolean existsById(Integer id) {
        String sql = "SELECT COUNT(*) FROM client WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0; //vérifie qu'il y a bien un avec cette id
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL existsById client id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Client save(Client client) {
        if (!existsById(client.getIdUser())) {
            String sql = "INSERT INTO client (id_user, solde_virtuel) VALUES (?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, client.getIdUser());
                    ps.setDouble(2, client.getSoldeVirtuel());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT client id_user=" + client.getIdUser(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE client SET solde_virtuel = ? WHERE id_user = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setDouble(1, client.getSoldeVirtuel());
                    ps.setInt(2, client.getIdUser());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE client id_user=" + client.getIdUser(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return client;
    }

    //crediterSolde
    @Transactional
    public void crediterSolde(Integer id, int montant) {
        String sql = "UPDATE client SET solde_virtuel = solde_virtuel + ? WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, montant);
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL crediterSolde client id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
