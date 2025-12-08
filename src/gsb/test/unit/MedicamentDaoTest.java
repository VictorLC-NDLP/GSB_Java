package gsb.test.unit;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;
import java.util.ArrayList;

/**
 * Tests unitaires pour MedicamentDao
 */
public class MedicamentDaoTest {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   TESTS MEDICAMENT DAO");
        System.out.println("========================================\n");

        testRechercher();
        testRechercherInexistant();
        testCreer();
        testRetournerTous();

        System.out.println("\n========================================");
        System.out.println("   FIN DES TESTS");
        System.out.println("========================================");
    }

    private static void testRechercher() {
        System.out.println("Test 1 : rechercher() - médicament existant");
        System.out.println("---------------------------------------------");

        Medicament med = MedicamentDao.rechercher("AMOX45");

        if (med != null) {
            System.out.println("✓ SUCCÈS - Médicament trouvé:");
            System.out.println("  - Dépôt légal: " + med.getDepotLegal());
            System.out.println("  - Nom commercial: " + med.getNomCommercial());
            System.out.println("  - Composition: " + med.getComposition());
            System.out.println("  - Famille: " + med.getLibellfamille());
            System.out.println("  - Prix: " + med.getPrixEchantillon());
        } else {
            System.out.println("✗ ÉCHEC - Médicament non trouvé");
        }
        System.out.println();
    }

    private static void testRechercherInexistant() {
        System.out.println("Test 2 : rechercher() - médicament inexistant");
        System.out.println("---------------------------------------------");

        Medicament inexistant = MedicamentDao.rechercher("XXXXX");

        if (inexistant == null) {
            System.out.println("✓ SUCCÈS - Retourne null comme attendu");
        } else {
            System.out.println("✗ ÉCHEC - Devrait retourner null");
        }
        System.out.println();
    }

    private static void testCreer() {
        System.out.println("Test 3 : creer() - nouveau médicament");
        System.out.println("---------------------------------------------");

        Medicament nouveau = new Medicament(
                "TEST001",
                "Medicament Test",
                "Composition de test pour validation",
                "Effets du médicament test",
                "Contre-indications du test",
                15.50f,
                "TST",
                "Famille Test"
        );

        int result = MedicamentDao.creer(nouveau);

        if (result == 1) {
            System.out.println("✓ SUCCÈS - Médicament créé");

            // Vérification
            Medicament verif = MedicamentDao.rechercher("TEST001");
            if (verif != null) {
                System.out.println("✓ Vérification OK: " + verif.getNomCommercial());
            } else {
                System.out.println("✗ Erreur: médicament non trouvé après création");
            }
        } else {
            System.out.println("✗ ÉCHEC - Création échouée (peut-être déjà existant)");
        }
        System.out.println();
    }

    private static void testRetournerTous() {
        System.out.println("Test 4 : retournerLesMedicaments()");
        System.out.println("---------------------------------------------");

        ArrayList<Medicament> lesMedicaments = MedicamentDao.retournerLesMedicaments();

        System.out.println("✓ Nombre de médicaments: " + lesMedicaments.size());
        System.out.println("\nAffichage des 5 premiers:");

        for (int i = 0; i < Math.min(5, lesMedicaments.size()); i++) {
            Medicament m = lesMedicaments.get(i);
            System.out.println("  " + (i+1) + ". " + m.getDepotLegal() + " - " +
                    m.getNomCommercial() + " (" + m.getCodeFamille() + ")");
        }
        System.out.println();
    }
}