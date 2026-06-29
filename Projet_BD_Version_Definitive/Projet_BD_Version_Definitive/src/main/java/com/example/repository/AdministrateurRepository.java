package com.example.repository;

import com.example.model.Administrateur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class AdministrateurRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit les données de mysql et crée l'objet 
    private Administrateur link_data(ResultSet rs) throws SQLException {
        Administrateur a = new Administrateur();
        a.setId_user(rs.getInt("id_user"));
        a.setNiveau_acces(rs.getString("niveau_acces"));
        return a;
    }

    //retourne une list des annonces
    public List<Administrateur> findAll() {
        String sql = "SELECT id_user, niveau_acces FROM administrateur";
        List<Administrateur> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll administrateur", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById
    public Administrateur findById(Integer id) {
        String sql = "SELECT id_user, niveau_acces FROM administrateur WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource); //ouvre la connexion
            try (PreparedStatement ps = conn.prepareStatement(sql)) { //envoie de la requête
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) { //résultat de la requête (résultat issu direct de la table)
                    if (rs.next()) return link_data(rs);
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findById administrateur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource); //terminer la discussion avec la bd
        }
    }

    //existsById
    public boolean existsById(Integer id) {
        String sql = "SELECT COUNT(*) FROM administrateur WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0; //qu'il y a bien un admin avec cette id dans la bd
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL existsById administrateur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Administrateur save(Administrateur admin) {
        if (admin.getId_user() == null && admin.getUser() != null) {
            admin.setId_user(admin.getUser().getId());
        }
        if (admin.getId_user() == null) {
            throw new IllegalStateException(
                "Administrateur.id_user doit être renseigné avant save().");
        }

        if (!existsById(admin.getId_user())) {
            String sql = "INSERT INTO administrateur (id_user, niveau_acces) VALUES (?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, admin.getId_user());
                    ps.setString(2, admin.getNiveau_acces());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT administrateur id=" + admin.getId_user(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE administrateur SET niveau_acces = ? WHERE id_user = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, admin.getNiveau_acces());
                    ps.setInt(2, admin.getId_user());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE administrateur id=" + admin.getId_user(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return admin;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM administrateur WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE administrateur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
