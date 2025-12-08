package gsb.modele.dao;

import gsb.modele.Visite;
import gsb.modele.Visiteur;
import gsb.modele.Medecin;
import gsb.modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Classe DAO pour gérer les opérations sur les visites
 */
public class VisiteDao {

    /**
     * Recherche une visite par sa référence
     * @param reference la référence de la visite
     * @return la visite trouvée ou null
     */
    public static Visite rechercher(String reference) {
        Visite uneVisite = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection(
                "SELECT * FROM VISITE WHERE REFERENCE ='" + reference + "'");

        try {
            if (reqSelection.next()) {
                // Récupérer les objets liés
                Visiteur unVisiteur = VisiteurDao.rechercher(reqSelection.getString("MATRICULE"));
                Medecin unMedecin = MedecinDao.rechercher(reqSelection.getString("CODEMED"));

                // Médicaments peuvent être null
                Medicament medOffert1 = null;
                String depotLegal1 = reqSelection.getString("MED_OFFERT_1");
                if (depotLegal1 != null && !depotLegal1.isEmpty()) {
                    medOffert1 = MedicamentDao.rechercher(depotLegal1);
                }

                Medicament medOffert2 = null;
                String depotLegal2 = reqSelection.getString("MED_OFFERT_2");
                if (depotLegal2 != null && !depotLegal2.isEmpty()) {
                    medOffert2 = MedicamentDao.rechercher(depotLegal2);
                }

                // Créer la visite
                uneVisite = new Visite(
                        reqSelection.getString("REFERENCE"),
                        reqSelection.getString("DATEVISITE"),
                        reqSelection.getString("COMMENTAIRE"),
                        unVisiteur,
                        unMedecin,
                        medOffert1,
                        reqSelection.getInt("QUANTITE_MED_1"),
                        medOffert2,
                        reqSelection.getInt("QUANTITE_MED_2")
                );
            }
        } catch (Exception e) {
            System.out.println("Erreur reqSelection.next() pour la requete - select * from VISITE where REFERENCE ='" + reference + "'");
            e.printStackTrace();
        }
        ConnexionMySql.fermerConnexionBd();
        return uneVisite;
    }

    /**
     * Crée une nouvelle visite dans la base
     * @param uneVisite la visite à créer
     * @return 1 si réussi, 0 sinon
     */
    public static int creer(Visite uneVisite) {
        String medOffert1 = (uneVisite.getMedOffert1() != null)
                ? uneVisite.getMedOffert1().getDepotLegal() : null;
        String medOffert2 = (uneVisite.getMedOffert2() != null)
                ? uneVisite.getMedOffert2().getDepotLegal() : null;

        String requete = "INSERT INTO VISITE VALUES ('" +
                uneVisite.getReference() + "','" +
                uneVisite.getDateVisite() + "','" +
                uneVisite.getCommentaire() + "','" +
                uneVisite.getUnVisiteur().getMatricule() + "','" +
                uneVisite.getUnMedecin().getCodeMed() + "',";

        if (medOffert1 != null) {
            requete += "'" + medOffert1 + "'," + uneVisite.getQuantiteMed1() + ",";
        } else {
            requete += "NULL,NULL,";
        }

        if (medOffert2 != null) {
            requete += "'" + medOffert2 + "'," + uneVisite.getQuantiteMed2() + ")";
        } else {
            requete += "NULL,NULL)";
        }

        int result = ConnexionMySql.execReqMaj(requete);
        ConnexionMySql.fermerConnexionBd();
        return result;
    }

    /**
     * Retourne toutes les visites
     * @return ArrayList de Visite
     */
    public static ArrayList<Visite> retournerLesVisites() {
        ArrayList<Visite> lesVisites = new ArrayList<>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("SELECT REFERENCE FROM VISITE");

        try {
            while (reqSelection.next()) {
                String reference = reqSelection.getString(1);
                lesVisites.add(rechercher(reference));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur retournerLesVisites()");
        }
        return lesVisites;
    }
}