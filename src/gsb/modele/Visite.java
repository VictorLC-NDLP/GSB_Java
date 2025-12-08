package gsb.modele;

/**
 * Classe représentant une visite médicale
 */
public class Visite {
    protected String reference;
    protected String dateVisite;
    protected String commentaire;
    protected Visiteur unVisiteur;
    protected Medecin unMedecin;
    protected Medicament medOffert1;
    protected int quantiteMed1;
    protected Medicament medOffert2;
    protected int quantiteMed2;

    /**
     * Constructeur complet
     * @param reference
     * @param dateVisite
     * @param commentaire
     * @param unVisiteur
     * @param unMedecin
     * @param medOffert1
     * @param quantiteMed1
     * @param medOffert2
     * @param quantiteMed2
     */
    public Visite(String reference, String dateVisite, String commentaire,
                  Visiteur unVisiteur, Medecin unMedecin,
                  Medicament medOffert1, int quantiteMed1,
                  Medicament medOffert2, int quantiteMed2) {
        this.reference = reference;
        this.dateVisite = dateVisite;
        this.commentaire = commentaire;
        this.unVisiteur = unVisiteur;
        this.unMedecin = unMedecin;
        this.medOffert1 = medOffert1;
        this.quantiteMed1 = quantiteMed1;
        this.medOffert2 = medOffert2;
        this.quantiteMed2 = quantiteMed2;
    }

    // Getters
    public String getReference() {
        return reference;
    }

    public String getDateVisite() {
        return dateVisite;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public Visiteur getUnVisiteur() {
        return unVisiteur;
    }

    public Medecin getUnMedecin() {
        return unMedecin;
    }

    public Medicament getMedOffert1() {
        return medOffert1;
    }

    public int getQuantiteMed1() {
        return quantiteMed1;
    }

    public Medicament getMedOffert2() {
        return medOffert2;
    }

    public int getQuantiteMed2() {
        return quantiteMed2;
    }

    // Setters
    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setDateVisite(String dateVisite) {
        this.dateVisite = dateVisite;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public void setUnVisiteur(Visiteur unVisiteur) {
        this.unVisiteur = unVisiteur;
    }

    public void setUnMedecin(Medecin unMedecin) {
        this.unMedecin = unMedecin;
    }

    public void setMedOffert1(Medicament medOffert1) {
        this.medOffert1 = medOffert1;
    }

    public void setQuantiteMed1(int quantiteMed1) {
        this.quantiteMed1 = quantiteMed1;
    }

    public void setMedOffert2(Medicament medOffert2) {
        this.medOffert2 = medOffert2;
    }

    public void setQuantiteMed2(int quantiteMed2) {
        this.quantiteMed2 = quantiteMed2;
    }
}