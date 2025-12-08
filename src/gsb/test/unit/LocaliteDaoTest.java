package gsb.test.unit;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;
import java.util.ArrayList;

/**
 * Tests unitaires pour LocaliteDao
 */
public class LocaliteDaoTest {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   TESTS LOCALITE DAO");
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
        System.out.println("Test 1 : rechercher() - localité existante");
        System.out.println("---------------------------------------------");

        Localite loc = LocaliteDao.rechercher("46000");

        if (loc != null) {
            System.out.println("✓ SUCCÈS - Localité trouvée:");
            System.out.println("  - Code postal: " + loc.getCodePostal());
            System.out.println("  - Ville: " + loc.getVille());
        } else {
            System.out.println("✗ ÉCHEC - Localité non trouvée");
        }
        System.out.println();
    }

    private static void testRechercherInexistant() {
        System.out.println("Test 2 : rechercher() - localité inexistante");
        System.out.println("---------------------------------------------");

        Localite inexistant = LocaliteDao.rechercher("00000");

        if (inexistant == null) {
            System.out.println("✓ SUCCÈS - Retourne null comme attendu");
        } else {
            System.out.println("✗ ÉCHEC - Devrait retourner null");
        }
        System.out.println();
    }

    private static void testCreer() {
        System.out.println("Test 3 : creer() - nouvelle localité");
        System.out.println("---------------------------------------------");

        Localite nouvelle = new Localite("99999", "Ville Test");

        int result = LocaliteDao.creer(nouvelle);

        if (result == 1) {
            System.out.println("✓ SUCCÈS - Localité créée");

            // Vérification
            Localite verif = LocaliteDao.rechercher("99999");
            if (verif != null) {
                System.out.println("✓ Vérification OK: " + verif.getVille());
            } else {
                System.out.println("✗ Erreur: localité non trouvée après création");
            }
        } else {
            System.out.println("✗ ÉCHEC - Création échouée (peut-être déjà existante)");
        }
        System.out.println();
    }

    private static void testRetournerTous() {
        System.out.println("Test 4 : retournerLesLocalites()");
        System.out.println("---------------------------------------------");

        ArrayList<Localite> lesLocalites = LocaliteDao.retournerLesLocalites();

        System.out.println("✓ Nombre de localités: " + lesLocalites.size());
        System.out.println("\nAffichage des 10 premières:");

        for (int i = 0; i < Math.min(10, lesLocalites.size()); i++) {
            Localite l = lesLocalites.get(i);
            System.out.println("  " + (i+1) + ". " + l.getCodePostal() + " - " + l.getVille());
        }
        System.out.println();
    }
}