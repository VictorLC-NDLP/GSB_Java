package gsb.tests;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Test de débogage pour les médicaments
 */
public class TestMedicamentDebug {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   TEST MEDICAMENT DEBUG");
        System.out.println("========================================\n");

        // Test 1: Recherche d'un médicament existant
        System.out.println("Test 1: Recherche AMOX45");
        System.out.println("----------------------------");
        Medicament m1 = MedicamentDao.rechercher("AMOX45");
        if (m1 != null) {
            System.out.println("✓ Trouvé: " + m1.getNomCommercial());
            System.out.println("  Dépôt: " + m1.getDepotLegal());
            System.out.println("  Famille: " + m1.getLibellfamille());
        } else {
            System.out.println("✗ Non trouvé");
        }
        System.out.println();

        // Test 2: Création d'un nouveau médicament
        System.out.println("Test 2: Création TEST999");
        System.out.println("----------------------------");

        // Vérifier s'il existe déjà
        Medicament existe = MedicamentDao.rechercher("TEST999");
        if (existe != null) {
            System.out.println("! Médicament TEST999 existe déjà, suppression recommandée");
        }

        Medicament nouveau = new Medicament(
                "TEST999",
                "Medicament Test Debug",
                "Composition de test",
                "Effets de test",
                "Contre-indications de test",
                10.5f,
                "TST",
                "Famille Test"
        );

        System.out.println("Tentative d'insertion...");
        int result = MedicamentDao.creer(nouveau);

        if (result == 1) {
            System.out.println("✓ Insertion réussie");

            // Vérifier qu'il est bien en base
            Medicament verif = MedicamentDao.rechercher("TEST999");
            if (verif != null) {
                System.out.println("✓ Vérification: " + verif.getNomCommercial());
            } else {
                System.out.println("✗ Erreur: non trouvé après insertion");
            }
        } else {
            System.out.println("✗ Échec insertion (code retour: " + result + ")");
        }
        System.out.println();

        // Test 3: Liste complète
        System.out.println("Test 3: Liste complète");
        System.out.println("----------------------------");
        var liste = MedicamentDao.retournerLesMedicaments();
        System.out.println("Nombre total: " + liste.size());

        System.out.println("\n========================================");
        System.out.println("   FIN DES TESTS");
        System.out.println("========================================");

        System.out.println("\nRECOMMANDATION:");
        System.out.println("Si l'insertion échoue, exécutez cette commande SQL:");
        System.out.println("DELETE FROM MEDICAMENT WHERE MED_DEPOTLEGAL='TEST999';");
    }
}