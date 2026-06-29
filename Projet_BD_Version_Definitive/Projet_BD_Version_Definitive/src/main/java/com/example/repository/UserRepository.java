package com.example.repository;

import com.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class UserRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit la table et crée l'objet
    private User link_data(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id_user"));
        u.setNom(rs.getString("nom"));
        u.setPrenom(rs.getString("prenom"));
        u.setEmail(rs.getString("email"));
        u.setPassword(rs.getString("mot_de_passe"));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
            u.setDateCreation(ts.toLocalDateTime());
        }
        return u;
    }

    //findAll
    public List<User> findAll() {
        String sql = "SELECT id_user, nom, prenom, email, mot_de_passe, created_at "
                   + "FROM utilisateur";
        List<User> users = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    users.add(link_data(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll utilisateur", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return users;
    }

    //findById
    // Retourne null si absent
    public User findById(Integer id) {
        String sql = "SELECT id_user, nom, prenom, email, mot_de_passe, created_at "
                   + "FROM utilisateur WHERE id_user = ?";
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
            throw new RuntimeException("Erreur SQL findById utilisateur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //findByEmail
    public User findByEmail(String email) {
        String sql = "SELECT id_user, nom, prenom, email, mot_de_passe, created_at "
                   + "FROM utilisateur WHERE email = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return link_data(rs);
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findByEmail utilisateur email=" + email, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //existsById
    public boolean existsById(Integer id) {
        String sql = "SELECT COUNT(*) FROM utilisateur WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL existsById utilisateur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save 
    // INSERT si user.getId() == null, UPDATE sinon
    public User save(User user) {
        if (user.getId() == null) {
            String sql = "INSERT INTO utilisateur (nom, prenom, email, mot_de_passe, created_at) "
                       + "VALUES (?, ?, ?, ?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, user.getNom());
                    ps.setString(2, user.getPrenom());
                    ps.setString(3, user.getEmail());
                    ps.setString(4, user.getPassword());
                    if (user.getDateCreationRaw() != null) {
                        ps.setTimestamp(5, Timestamp.valueOf(user.getDateCreationRaw()));
                    } else {
                        ps.setNull(5, Types.TIMESTAMP);
                    }
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) user.setId(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT utilisateur", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE utilisateur "
                       + "SET nom = ?, prenom = ?, email = ?, mot_de_passe = ? "
                       + "WHERE id_user = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, user.getNom());
                    ps.setString(2, user.getPrenom());
                    ps.setString(3, user.getEmail());
                    ps.setString(4, user.getPassword());
                    ps.setInt(5, user.getId());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE utilisateur id=" + user.getId(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return user;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM utilisateur WHERE id_user = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE utilisateur id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
