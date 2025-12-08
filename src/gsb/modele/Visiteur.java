package gsb.modele;

import java.util.Date;

/**
 * Classe représentant un visiteur médical
 */
public class Visiteur {
    protected String matricule;
    protected String nom;
    protected String prenom;
    protected String login;
    protected String mdp;
    protected String adresse;
    protected Localite uneLocalite;
    protected String telephone;
    protected Date dateEntree;
    protected int prime;
    protected String codeUnite;
    protected String nomUnite;

    /**
     * Constructeur complet
     * @param matricule
     * @param nom
     * @param prenom
     * @param login
     * @param mdp
     * @param adresse
     * @param uneLocalite
     * @param telephone
     * @param dateEntree
     * @param prime
     * @param codeUnite
     * @param nomUnite
     */
    public Visiteur(String matricule, String nom, String prenom, String login,
                    String mdp, String adresse, Localite uneLocalite,
                    String telephone, Date dateEntree, int prime,
                    String codeUnite, String nomUnite) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.mdp = mdp;
        this.adresse = adresse;
        this.uneLocalite = uneLocalite;
        this.telephone = telephone;
        this.dateEntree = dateEntree;
        this.prime = prime;
        this.codeUnite = codeUnite;
        this.nomUnite = nomUnite;
    }

    // Getters
    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getLogin() {
        return login;
    }

    public String getMdp() {
        return mdp;
    }

    public String getAdresse() {
        return adresse;
    }

    public Localite getUneLocalite() {
        return uneLocalite;
    }

    public String getTelephone() {
        return telephone;
    }

    public Date getDateEntree() {
        return dateEntree;
    }

    public int getPrime() {
        return prime;
    }

    public String getCodeUnite() {
        return codeUnite;
    }

    public String getNomUnite() {
        return nomUnite;
    }

    // Setters
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setUneLocalite(Localite uneLocalite) {
        this.uneLocalite = uneLocalite;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setDateEntree(Date dateEntree) {
        this.dateEntree = dateEntree;
    }

    public void setPrime(int prime) {
        this.prime = prime;
    }

    public void setCodeUnite(String codeUnite) {
        this.codeUnite = codeUnite;
    }

    public void setNomUnite(String nomUnite) {
        this.nomUnite = nomUnite;
    }
}