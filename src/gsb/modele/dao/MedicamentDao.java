package gsb.modele.dao;

import gsb.modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Classe DAO pour gérer les opérations sur les médicaments
 */
public class MedicamentDao {

    /**
     * Recherche un médicament par son dépôt légal
     * @param depotLegal le dépôt légal du médicament
     * @return le médicament trouvé ou null
     */
    public static Medicament rechercher(String depotLegal) {
        Medicament unMedicament = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection(
                "SELECT * FROM MEDICAMENT WHERE MED_DEPOTLEGAL ='" + depotLegal + "'");
        try {
            if (reqSelection.next()) {
                // Gérer les valeurs NULL
                float prix = 0.0f;
                try {
                    prix = reqSelection.getFloat("MED_PRIXECHANTILLON");
                    if (reqSelection.wasNull()) {
                        prix = 0.0f;
                    }
                } catch (Exception e) {
                    prix = 0.0f;
                }

                unMedicament = new Medicament(
                        reqSelection.getString("MED_DEPOTLEGAL"),
                        reqSelection.getString("MED_NOMCOMMERCIAL"),
                        reqSelection.getString("MED_COMPOSITION"),
                        reqSelection.getString("MED_EFFETS"),
                        reqSelection.getString("MED_CONTREINDIC"),
                        prix,
                        reqSelection.getString("FAM_CODE"),
                        reqSelection.getString("FAM_LIBELLE")
                );
            }
        } catch (Exception e) {
            System.out.println("Erreur reqSelection.next() pour la requete - select * from MEDICAMENT where MED_DEPOTLEGAL ='" + depotLegal + "'");
            e.printStackTrace();
        }
        ConnexionMySql.fermerConnexionBd();
        return unMedicament;
    }

    /**
     * Crée un nouveau médicament dans la base
     * @param unMedicament le médicament à créer
     * @return 1 si réussi, 0 sinon
     */
    public static int creer(Medicament unMedicament) {
        // Échapper les apostrophes pour éviter les erreurs SQL
        String composition = unMedicament.getComposition().replace("'", "''");
        String effets = unMedicament.getEffets().replace("'", "''");
        String contreIndic = unMedicament.getContreIndications().replace("'", "''");
        String nomCommercial = unMedicament.getNomCommercial().replace("'", "''");

        String requete = "INSERT INTO MEDICAMENT VALUES ('" +
                unMedicament.getDepotLegal() + "','" +
                nomCommercial + "','" +
                composition + "','" +
                effets + "','" +
                contreIndic + "'," +
                (unMedicament.getPrixEchantillon() == 0 ? "NULL" : unMedicament.getPrixEchantillon()) + ",'" +
                unMedicament.getCodeFamille() + "','" +
                unMedicament.getLibellfamille() + "')";

        System.out.println("Requête SQL: " + requete);

        int result = ConnexionMySql.execReqMaj(requete);
        ConnexionMySql.fermerConnexionBd();
        return result;
    }

    /**
     * Retourne tous les médicaments
     * @return ArrayList de Medicament
     */
    public static ArrayList<Medicament> retournerLesMedicaments() {
        ArrayList<Medicament> lesMedicaments = new ArrayList<>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("SELECT MED_DEPOTLEGAL FROM MEDICAMENT");

        try {
            while (reqSelection.next()) {
                String depotLegal = reqSelection.getString(1);
                Medicament med = rechercher(depotLegal);
                if (med != null) {
                    lesMedicaments.add(med);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur retournerLesMedicaments()");
        }
        return lesMedicaments;
    }
}