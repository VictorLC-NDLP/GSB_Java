package gsb.modele.dao;

import gsb.modele.Localite;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Classe DAO pour gérer les opérations sur les localités
 */
public class LocaliteDao {

    /**
     * Recherche une localité par son code postal
     * @param codeLocalite le code postal
     * @return la localité trouvée ou null
     */
    public static Localite rechercher(String codeLocalite) {
        Localite uneLocalite = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection(
                "select * from LOCALITE where CODEPOSTAL='" + codeLocalite + "'");
        try {
            if (reqSelection.next()) {
                uneLocalite = new Localite(
                        reqSelection.getString(1),
                        reqSelection.getString(2)
                );
            }
        } catch(Exception e) {
            System.out.println("erreur reqSelection.next() pour la requete - select * from LOCALITE where CODEPOSTAL='" + codeLocalite + "'");
            e.printStackTrace();
        }
        ConnexionMySql.fermerConnexionBd();
        return uneLocalite;
    }

    /**
     * Crée une nouvelle localité dans la base
     * @param uneLocalite la localité à créer
     * @return 1 si réussi, 0 sinon
     */
    public static int creer(Localite uneLocalite) {
        String requete = "INSERT INTO LOCALITE VALUES ('" +
                uneLocalite.getCodePostal() + "','" +
                uneLocalite.getVille() + "')";
        int result = ConnexionMySql.execReqMaj(requete);
        ConnexionMySql.fermerConnexionBd();
        return result;
    }

    /**
     * Retourne toutes les localités
     * @return ArrayList de Localite
     */
    public static ArrayList<Localite> retournerLesLocalites() {
        ArrayList<Localite> lesLocalites = new ArrayList<>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("SELECT CODEPOSTAL FROM LOCALITE");

        try {
            while (reqSelection.next()) {
                String codePostal = reqSelection.getString(1);
                lesLocalites.add(rechercher(codePostal));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur retournerLesLocalites()");
        }
        return lesLocalites;
    }
}