package com.example.repository;

import com.example.model.Annonce;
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
public class AnnonceRepository {

    @Autowired
    private DataSource dataSource;

    //récuperer les véhicules avec le bon moteur marque prix etc
    private static String SELECT_AVEC_JOIN =
        "SELECT a.id_annonce, a.date_publication, a.prix_actuel, a.statut, "
      + "       a.photo AS a_photo, a.id_admin, a.id_vehicule, "
      + "       v.id_vehicule AS v_id_vehicule, v.modele, v.annee, "
      + "       v.kilometrage, v.id_marque AS v_id_marque, v.id_moteur AS v_id_moteur, "
      + "       m.id_marque AS m_id_marque, m.nom_marque, "
      + "       mo.id_moteur AS mo_id_moteur, mo.type_motorisation, mo.architecture "
      + "FROM annonce a "
      + "INNER JOIN vehicule v ON v.id_vehicule = a.id_vehicule "
      + "INNER JOIN marque   m ON m.id_marque   = v.id_marque "
      + "INNER JOIN moteur  mo ON mo.id_moteur  = v.id_moteur";

    //reçoit les données de la bd et en crée l'objet
    private static Annonce link_data(ResultSet rs) throws SQLException {
        
        Annonce a = new Annonce();
        a.setID_annonce(rs.getInt("id_annonce"));
        a.setDate_publication(rs.getString("date_publication"));
        a.setPrix_actuel(rs.getDouble("prix_actuel"));
        a.setStatut(rs.getString("statut"));
        a.setID_admin(rs.getInt("id_admin"));
        a.setPhoto(rs.getString("a_photo"));
        a.setId_vehicule(rs.getInt("id_vehicule"));

        Vehicule v = new Vehicule();
        v.setID_vehicule(rs.getInt("v_id_vehicule"));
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

        a.setVehicule(v);
        return a;
    }

    //findAll renvoie une list avec les annonces
    public List<Annonce> findAll() {
        List<Annonce> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(SELECT_AVEC_JOIN);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll annonce", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findDisponibles : uniquement les annonces encore en vente (les Vendues ne réapparaissent pas)
    public List<Annonce> findDisponibles() {
        String sql = SELECT_AVEC_JOIN + " WHERE a.statut = 'Disponible'";
        List<Annonce> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(link_data(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findDisponibles annonce", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //findById retrouver une annonce avec son id 
    public Annonce findById(Integer id) {
        String sql = SELECT_AVEC_JOIN + " WHERE a.id_annonce = ?";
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
            throw new RuntimeException("Erreur SQL findById annonce id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //existsById 
    public boolean existsById(Integer id) {
        String sql = "SELECT COUNT(*) FROM annonce WHERE id_annonce = ?";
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
            throw new RuntimeException("Erreur SQL existsById annonce id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //save
    public Annonce save(Annonce a) {
        if (a.getID_annonce() == null || a.getID_annonce() == 0) {
            String sql = "INSERT INTO annonce "
                       + "(date_publication, prix_actuel, statut, photo, id_admin, id_vehicule) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    if (a.getDate_publication() != null) {
                        ps.setDate(1, Date.valueOf(a.getDate_publication()));
                    } else {
                        ps.setNull(1, Types.DATE);
                    }
                    ps.setDouble(2, a.getPrix_actuel());
                    ps.setString(3, a.getStatut());
                    ps.setString(4, a.getPhoto());
                    ps.setInt(5, a.getID_admin());
                    ps.setInt(6, a.getId_vehicule());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) a.setID_annonce(keys.getInt(1));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL INSERT annonce", e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        } else {
            String sql = "UPDATE annonce "
                       + "SET date_publication = ?, prix_actuel = ?, statut = ?, photo = ?, "
                       + "    id_admin = ?, id_vehicule = ? "
                       + "WHERE id_annonce = ?";
            Connection conn = null;
            try {
                conn = DataSourceUtils.getConnection(dataSource);
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    if (a.getDate_publication() != null) {
                        ps.setDate(1, Date.valueOf(a.getDate_publication()));
                    } else {
                        ps.setNull(1, Types.DATE);
                    }
                    ps.setDouble(2, a.getPrix_actuel());
                    ps.setString(3, a.getStatut());
                    ps.setString(4, a.getPhoto());
                    ps.setInt(5, a.getID_admin());
                    ps.setInt(6, a.getId_vehicule());
                    ps.setInt(7, a.getID_annonce());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erreur SQL UPDATE annonce id=" + a.getID_annonce(), e);
            } finally {
                if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
            }
        }
        return a;
    }

    //changerStatut
    public int changerStatut(int idAnnonce, String nouveauStatut) {
        String sql = "UPDATE annonce SET statut = ? WHERE id_annonce = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nouveauStatut);
                ps.setInt(2, idAnnonce);
                return ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL changerStatut annonce id=" + idAnnonce, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //deleteById
    public void deleteById(Integer id) {
        String sql = "DELETE FROM annonce WHERE id_annonce = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE annonce id=" + id, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
