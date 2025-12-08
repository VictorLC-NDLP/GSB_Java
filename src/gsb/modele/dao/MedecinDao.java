package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Medecin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Classe DAO pour gérer les opérations sur les médecins
 */
public class MedecinDao {

    /**
     * Recherche un médecin par son code
     * @param codeMedecin le code du médecin
     * @return le médecin trouvé ou null
     */
    public static Medecin rechercher(String codeMedecin) {
        Medecin unMedecin = null;
        Localite uneLocalite = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection(
                "select * from MEDECIN where CODEMED ='" + codeMedecin + "'");
        try {
            if (reqSelection.next()) {
                uneLocalite = LocaliteDao.rechercher(reqSelection.getString(5));
                unMedecin = new Medecin(
                        reqSelection.getString(1),
                        reqSelection.getString(2),
                        reqSelection.getString(3),
                        reqSelection.getString(4),
                        uneLocalite,
                        reqSelection.getString(6),
                        reqSelection.getString(7),
                        reqSelection.getString(8)
                );
            }
        } catch(Exception e) {
            System.out.println("erreur reqSelection.next() pour la requete - select * from MEDECIN where CODEMED ='" + codeMedecin + "'");
            e.printStackTrace();
        }
        ConnexionMySql.fermerConnexionBd();
        return unMedecin;
    }

    /**
     * Crée un nouveau médecin dans la base
     * @param unMedecin le médecin à créer
     * @return 1 si réussi, 0 sinon
     */
    public static int creer(Medecin unMedecin) {
        String requete = "INSERT INTO MEDECIN VALUES ('" +
                unMedecin.getCodeMed() + "','" +
                unMedecin.getNom() + "','" +
                unMedecin.getPrenom() + "','" +
                unMedecin.getAdresse() + "','" +
                unMedecin.getLaLocalite().getCodePostal() + "','" +
                unMedecin.getTelephone() + "','" +
                unMedecin.getPotentiel() + "','" +
                unMedecin.getSpecialite() + "')";
        int result = ConnexionMySql.execReqMaj(requete);
        ConnexionMySql.fermerConnexionBd();
        return result;
    }

    /**
     * Retourne tous les médecins
     * @return ArrayList de Medecin
     */
    public static ArrayList<Medecin> retournerLesMedecins() {
        ArrayList<Medecin> lesMedecins = new ArrayList<>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("SELECT CODEMED FROM MEDECIN");

        try {
            while (reqSelection.next()) {
                String codeMed = reqSelection.getString(1);
                lesMedecins.add(rechercher(codeMed));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur retournerLesMedecins()");
        }
        return lesMedecins;
    }

    /**
     * Retourne une collection de médecins (ancien nom de méthode pour compatibilité)
     * @return ArrayList de Medecin
     */
    public static ArrayList<Medecin> retournerCollectionDesMedecins() {
        return retournerLesMedecins();
    }

    /**
     * Retourne un dictionnaire de médecins
     * @return HashMap avec code médecin comme clé
     */
    public static HashMap<String, Medecin> retournerDictionnaireDesMedecins() {
        HashMap<String, Medecin> diccoDesMedecins = new HashMap<>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from MEDECIN");
        try {
            while (reqSelection.next()) {
                String codeMedecin = reqSelection.getString(1);
                diccoDesMedecins.put(codeMedecin, rechercher(codeMedecin));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("erreur retournerDiccoDesMedecins()");
        }
        return diccoDesMedecins;
    }
}