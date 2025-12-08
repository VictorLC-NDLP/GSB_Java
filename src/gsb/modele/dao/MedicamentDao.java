package gsb.modele.dao;

import gsb.modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Classe DAO pour gérer les opérations sur les médicaments
 */
public class MedicamentDao {

    /**
     * Recherche un médicament par son dépôt légal
     *
     * @param depotLegal le dépôt légal du médicament
     * @return le médicament trouvé ou null
     */
    public static Medicament rechercher(String depotLegal) {
        Medicament unMedicament = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL ='" + depotLegal + "'");
        try {
            if (reqSelection.next()) {
                unMedicament = new Medicament(
                        reqSelection.getString("MED_DEPOTLEGAL"),
                        reqSelection.getString("MED_NOMCOMMERCIAL"),
                        reqSelection.getString("MED_COMPOSITION"),
                        reqSelection.getString("MED_EFFETS"),
                        reqSelection.getString("MED_CONTREINDIC"),
                        reqSelection.getFloat("MED_PRIXECHANTILLON"),
                        reqSelection.getString("FAM_CODE"),
                        reqSelection.getString("MED_LIBELLEFAMILLE")
                );
            }
        } catch (Exception e) {
            System.out.println("erreur reqSelection.next() pour la requete - select * from MEDICAMENT where MED_DEPOTLEGAL ='" + depotLegal + "'");
            e.printStackTrace();
        }
        ConnexionMySql.fermerConnexionBd();
        return unMedicament;
    }

}