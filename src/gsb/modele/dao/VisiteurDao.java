package gsb.modele.dao;

import gsb.modele.Visiteur;
import gsb.modele.Localite;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Classe DAO pour gérer les opérations sur les visiteurs
 */
public class VisiteurDao {

    /**
     * Recherche un visiteur par son matricule
     * @param matricule le matricule du visiteur
     * @return le visiteur trouvé ou null
     */
    public static Visiteur rechercher(String matricule) {
        Visiteur unVisiteur = null;
        Localite uneLocalite = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection(
                "SELECT * FROM VISITEUR WHERE MATRICULE ='" + matricule + "'");

        try {
            if (reqSelection.next()) {
                // Récupérer d'abord la localité
                uneLocalite = LocaliteDao.rechercher(reqSelection.getString("CODEPOSTAL"));

                // Créer le visiteur avec l'ordre correct des paramètres
                unVisiteur = new Visiteur(
                        reqSelection.getString("MATRICULE"),
                        reqSelection.getString("NOM"),
                        reqSelection.getString("PRENOM"),
                        reqSelection.getString("LOGIN"),
                        reqSelection.getString("MDP"),
                        reqSelection.getString("ADRESSE"),
                        uneLocalite,
                        reqSelection.getString("TELEPHONE"),
                        reqSelection.getDate("DATEENTREE"),
                        reqSelection.getInt("PRIME"),
                        reqSelection.getString("CODEUNIT"),
                        reqSelection.getString("NOMUNIT")
                );
            }
        } catch (Exception e) {
            System.out.println("Erreur reqSelection.next() pour la requete - select * from VISITEUR where MATRICULE ='" + matricule + "'");
            e.printStackTrace();
        }
        ConnexionMySql.fermerConnexionBd();
        return unVisiteur;
    }

    /**
     * Crée un nouveau visiteur dans la base
     * @param unVisiteur le visiteur à créer
     * @return 1 si réussi, 0 sinon
     */
    public static int creer(Visiteur unVisiteur) {
        String requete = "INSERT INTO VISITEUR VALUES ('" +
                unVisiteur.getMatricule() + "','" +
                unVisiteur.getNom() + "','" +
                unVisiteur.getPrenom() + "','" +
                unVisiteur.getLogin() + "','" +
                unVisiteur.getMdp() + "','" +
                unVisiteur.getAdresse() + "','" +
                unVisiteur.getUneLocalite().getCodePostal() + "','" +
                unVisiteur.getTelephone() + "','" +
                new java.sql.Date(unVisiteur.getDateEntree().getTime()) + "'," +
                unVisiteur.getPrime() + ",'" +
                unVisiteur.getCodeUnite() + "','" +
                unVisiteur.getNomUnite() + "')";

        int result = ConnexionMySql.execReqMaj(requete);
        ConnexionMySql.fermerConnexionBd();
        return result;
    }

    /**
     * Retourne tous les visiteurs
     * @return ArrayList de Visiteur
     */
    public static ArrayList<Visiteur> retournerLesVisiteurs() {
        ArrayList<Visiteur> lesVisiteurs = new ArrayList<>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("SELECT MATRICULE FROM VISITEUR");

        try {
            while (reqSelection.next()) {
                String matricule = reqSelection.getString(1);
                lesVisiteurs.add(rechercher(matricule));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur retournerLesVisiteurs()");
        }
        return lesVisiteurs;
    }
}