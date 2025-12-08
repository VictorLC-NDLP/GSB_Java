package gsb.test.unit;

import gsb.modele.Visiteur;
import gsb.modele.Localite;
import gsb.modele.dao.VisiteurDao;
import gsb.modele.dao.LocaliteDao;
import java.util.ArrayList;
import java.util.Date;

/**
 * Tests unitaires pour VisiteurDao
 */
public class VisiteurDaoTest {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   TESTS VISITEUR DAO");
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
        System.out.println("Test 1 : rechercher() - visiteur existant");
        System.out.println("---------------------------------------------");

        Visiteur v = VisiteurDao.rechercher("a131");

        if (v != null) {
            System.out.println("✓ SUCCÈS - Visiteur trouvé:");
            System.out.println("  - Matricule: " + v.getMatricule());
            System.out.println("  - Nom: " + v.getNom());
            System.out.println("  - Prénom: " + v.getPrenom());
            System.out.println("  - Ville: " + v.getUneLocalite().getVille());
            System.out.println("  - Téléphone: " + v.getTelephone());
            System.out.println("  - Prime: " + v.getPrime());
            System.out.println("  - Unité: " + v.getNomUnite());
        } else {
            System.out.println("✗ ÉCHEC - Visiteur non trouvé");
        }
        System.out.println();
    }

    private static void testRechercherInexistant() {
        System.out.println("Test 2 : rechercher() - visiteur inexistant");
        System.out.println("---------------------------------------------");

        Visiteur inexistant = VisiteurDao.rechercher("XXXX");

        if (inexistant == null) {
            System.out.println("✓ SUCCÈS - Retourne null comme attendu");
        } else {
            System.out.println("✗ ÉCHEC - Devrait retourner null");
        }
        System.out.println();
    }

    private static void testCreer() {
        System.out.println("Test 3 : creer() - nouveau visiteur");
        System.out.println("---------------------------------------------");

        Localite loc = LocaliteDao.rechercher("46000");

        if (loc != null) {
            Visiteur nouveau = new Visiteur(
                    "z999",
                    "NomTest",
                    "PrenomTest",
                    "test@gsb.fr",
                    "pass1234",
                    "123 rue Test",
                    loc,
                    "0612345678",
                    new Date(),
                    600,
                    "SW",
                    "SWISS"
            );

            int result = VisiteurDao.creer(nouveau);

            if (result == 1) {
                System.out.println("✓ SUCCÈS - Visiteur créé");

                // Vérification
                Visiteur verif = VisiteurDao.rechercher("z999");
                if (verif != null) {
                    System.out.println("✓ Vérification OK: " + verif.getNom() + " " + verif.getPrenom());
                } else {
                    System.out.println("✗ Erreur: visiteur non trouvé après création");
                }
            } else {
                System.out.println("✗ ÉCHEC - Création échouée (peut-être déjà existant)");
            }
        } else {
            System.out.println("✗ ÉCHEC - Localité 46000 non trouvée");
        }
        System.out.println();
    }

    private static void testRetournerTous() {
        System.out.println("Test 4 : retournerLesVisiteurs()");
        System.out.println("---------------------------------------------");

        ArrayList<Visiteur> lesVisiteurs = VisiteurDao.retournerLesVisiteurs();

        System.out.println("✓ Nombre de visiteurs: " + lesVisiteurs.size());
        System.out.println("\nAffichage des 5 premiers:");

        for (int i = 0; i < Math.min(5, lesVisiteurs.size()); i++) {
            Visiteur v = lesVisiteurs.get(i);
            System.out.println("  " + (i+1) + ". " + v.getMatricule() + " - " +
                    v.getNom() + " " + v.getPrenom() +
                    " (" + v.getNomUnite() + ")");
        }
        System.out.println();
    }
}