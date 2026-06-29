package com.example.repository;

import com.example.model.Marque;
import com.example.model.Moteur;
import com.example.model.Vehicule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class VehiculeRepository {

    @Autowired
    private DataSource dataSource;

    private static String SELECT_AVEC_JOIN =
        "SELECT v.id_vehicule, v.modele, v.annee, v.kilometrage, "
      + "       v.id_marque AS v_id_marque, v.id_moteur AS v_id_moteur, "
      + "       m.id_marque AS m_id_marque, m.nom_marque, "
      + "       mo.id_moteur AS mo_id_moteur, mo.type_motorisation, mo.architecture "
      + "FROM vehicule v "
      + "INNER JOIN marque m  ON m.id_marque = v.id_marque "
      + "INNER JOIN moteur mo ON mo.id_moteur = v.id_moteur";

    //reçoit la table et crée l'objet
    private static Vehicule link_data(ResultSet rs) throws SQLException {
        Vehicule v = new Vehicule();
        v.setID_vehicule(rs.getInt("id_vehicule"));
        v.setModele(rs.getString("modele"));
        v.setAnnee(rs.getInt("annee"));
        v.setKilometrage(rs.getInt("kilometrage"));
        v.setId_marque(rs.getInt("v_id_marque"));
        v.setID_moteur(rs.getInt("v_id_moteur"));

        Marque marque = new Marque();
        marque.setID_marque(rs.getInt("m_id_marque"));
        marque.setNom_marque(rs.getString("nom_marque"));
        v.setMarque(marque);

        Moteur moteur = new Moteur();
        moteur.setID_moteur(rs.getInt("mo_id_moteur"));
        moteur.setType_motorisation(rs.getString("type_motorisation"));
        moteur.setArchitecture(rs.getString("architecture"));
        v.setMoteur(moteur);

        return v;
    }

    //findAll
    public List<Vehicule> findAll() {
        List<Vehicule> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(SELECT_AVEC_JOIN);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll vehicule", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById
    public Vehicule findById(Integer id) {
        String sql = SELECT_AVEC_JOIN + " WHERE v.id_vehicule = ?";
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
            throw new RuntimeException("Erreur SQL findById vehicule id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save (fait office de insert et update)
    public Vehicule save(Vehicule v) {
        if (v.getID_vehicule() == null || v.getID_vehicule() == 0) {
            String sql = "INSERT INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) "
                       + "VALUES (?, ?, ?, ?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, v.getModele());
                    ps.setInt(2, v.getAnnee());
                    ps.setInt(3, v.getKilometrage());
                    ps.setInt(4, v.getId_marque());
                    ps.setInt(5, v.getId_moteur());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) v.setID_vehicule(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT vehicule", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE vehicule "
                       + "SET modele = ?, annee = ?, kilometrage = ?, id_marque = ?, id_moteur = ? "
                       + "WHERE id_vehicule = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, v.getModele());
                    ps.setInt(2, v.getAnnee());
                    ps.setInt(3, v.getKilometrage());
                    ps.setInt(4, v.getId_marque());
                    ps.setInt(5, v.getId_moteur());
                    ps.setInt(6, v.getID_vehicule());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE vehicule id=" + v.getID_vehicule(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return v;
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM vehicule WHERE id_vehicule = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE vehicule id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
