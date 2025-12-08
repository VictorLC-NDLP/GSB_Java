package gsb.modele;

public class Medicament {
    protected String DepotLegal;
    protected String nomCommercial;
    protected String Composition;
    protected String Effets;
    protected String ContreIndications;
    protected float PrixEchantillon;
    protected String codeFamille;
    protected String libellefamille;

    /**
     * @param DepotLegal
     * @param nomCommercial
     * @param Composition
     * @param Effets
     * @param ContreIndications
     * @param PrixEchantillon
     * @param codeFamille
     * @param libellefamille
     */

    public Medicament(String DepotLegal, String nomCommercial, String Composition, String Effets, String ContreIndications, float PrixEchantillon, String codeFamille, String libellefamille) {
        this.DepotLegal = DepotLegal;
        this.nomCommercial = nomCommercial;
        this.Composition = Composition;
        this.Effets = Effets;
        this.ContreIndications = ContreIndications;
        this.PrixEchantillon = PrixEchantillon;
        this.codeFamille = codeFamille;
        this.libellefamille = libellefamille;
    }
    
    public  String getDepotLegal() {
        return DepotLegal;
    }
    
    public  void setDepotLegal(String depotLegal) {
        DepotLegal = depotLegal;
    }
    
    public  String getNomCommercial() {
        return nomCommercial;
    }
    
    public  void setNomCommercial(String nomCommercial) {
        this.nomCommercial = nomCommercial;
    }
    
    public  String getComposition() {
        return Composition;
    }
    
    public  void setComposition(String composition) {
        Composition = composition;
    }
    
    public  String getEffets() {
        return Effets;
    }
    
    public  void setEffets(String effets) {
        Effets = effets;
    }
    
    public  String getContreIndications() {
        return ContreIndications;
    }
    
    public  void setContreIndications(String contreIndications) {
        ContreIndications = contreIndications;
    }
    
    public  float getPrixEchantillon() {
        return PrixEchantillon;
    }
    
    public  void setPrixEchantillon(float prixEchantillon) {
        PrixEchantillon = prixEchantillon;
    }
    
    public  String getCodeFamille() {
        return codeFamille;
    }
    
    public  void setCodeFamille(String codeFamille) {
        this.codeFamille = codeFamille;
    }
    
    public  String getLibellfamille() {
        return libellefamille;
    }
    
    public  void setLibellfamille(String libellfamille) {
        this.libellefamille = libellfamille;
    }


    
    
}
