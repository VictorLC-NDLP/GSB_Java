package gsb.vue;

import gsb.modele.Medicament;

import java.awt.Container;
import java.awt.GridLayout;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

/**
 * Fenêtre interne pour afficher les informations d'un médicament
 */
public class JIFMedicamentCons extends JInternalFrame {
    /**
     * Commentaire pour <code>serialVersionUID</code>
     */
    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLdepotLegal;
    protected JLabel JLnomCommercial;
    protected JLabel JLcomposition;
    protected JLabel JLeffets;
    protected JLabel JLcontreIndications;
    protected JLabel JLprixEchantillon;
    protected JLabel JLcodeFamille;
    protected JLabel JLlibelleFamille;

    protected JTextField JTdepotLegal;
    protected JTextField JTnomCommercial;
    protected JTextArea JTAcomposition;
    protected JScrollPane JSPcomposition;
    protected JTextArea JTAeffets;
    protected JScrollPane JSPeffets;
    protected JTextArea JTAcontreIndications;
    protected JScrollPane JSPcontreIndications;
    protected JTextField JTprixEchantillon;
    protected JTextField JTcodeFamille;
    protected JTextField JTlibelleFamille;

    public void JIFMedicament() {
        p = new JPanel();  // panneau principal de la fenetre
        pBoutons = new JPanel();    // panneau supportant les boutons
        pTexte = new JPanel(new GridLayout(8, 2, 5, 5));

        // Création des labels
        JLdepotLegal = new JLabel("Dépôt légal");
        JLnomCommercial = new JLabel("Nom commercial");
        JLcomposition = new JLabel("Composition");
        JLeffets = new JLabel("Effets");
        JLcontreIndications = new JLabel("Contre indications");
        JLprixEchantillon = new JLabel("Prix échantillon");
        JLcodeFamille = new JLabel("Code Famille");
        JLlibelleFamille = new JLabel("Libellé famille");

        // Création des champs de texte
        JTdepotLegal = new JTextField(20);
        JTdepotLegal.setMaximumSize(JTdepotLegal.getPreferredSize());

        JTnomCommercial = new JTextField();

        // TextArea avec ScrollPane pour composition
        JTAcomposition = new JTextArea(3, 20);
        JTAcomposition.setLineWrap(true);
        JTAcomposition.setWrapStyleWord(true);
        JSPcomposition = new JScrollPane(JTAcomposition);

        // TextArea avec ScrollPane pour effets
        JTAeffets = new JTextArea(3, 20);
        JTAeffets.setLineWrap(true);
        JTAeffets.setWrapStyleWord(true);
        JSPeffets = new JScrollPane(JTAeffets);

        // TextArea avec ScrollPane pour contre-indications
        JTAcontreIndications = new JTextArea(3, 20);
        JTAcontreIndications.setLineWrap(true);
        JTAcontreIndications.setWrapStyleWord(true);
        JSPcontreIndications = new JScrollPane(JTAcontreIndications);

        JTprixEchantillon = new JTextField();
        JTcodeFamille = new JTextField();
        JTlibelleFamille = new JTextField();

        // Ajout des composants au panneau
        pTexte.add(JLdepotLegal);
        pTexte.add(JTdepotLegal);
        pTexte.add(JLnomCommercial);
        pTexte.add(JTnomCommercial);
        pTexte.add(JLcomposition);
        pTexte.add(JSPcomposition);
        pTexte.add(JLeffets);
        pTexte.add(JSPeffets);
        pTexte.add(JLcontreIndications);
        pTexte.add(JSPcontreIndications);
        pTexte.add(JLprixEchantillon);
        pTexte.add(JTprixEchantillon);
        pTexte.add(JLcodeFamille);
        pTexte.add(JTcodeFamille);
        pTexte.add(JLlibelleFamille);
        pTexte.add(JTlibelleFamille);

        // Mise en forme de la fenetre
        p.add(pTexte);
        p.add(pBoutons);
        Container contentPane = getContentPane();
        contentPane.add(p);
    }

    /**
     * Méthode qui permet de remplir les zones de texte à partir d'un objet Medicament
     * @param unMedicament le médicament à afficher
     */
    public void remplirText(Medicament unMedicament) {
        JTdepotLegal.setText(unMedicament.getDepotLegal());
        JTnomCommercial.setText(unMedicament.getNomCommercial());
        JTAcomposition.setText(unMedicament.getComposition());
        JTAeffets.setText(unMedicament.getEffets());
        JTAcontreIndications.setText(unMedicament.getContreIndications());
        JTprixEchantillon.setText(String.valueOf(unMedicament.getPrixEchantillon()));
        JTcodeFamille.setText(unMedicament.getCodeFamille());
        JTlibelleFamille.setText(unMedicament.getLibellfamille());
    }

    /**
     * Méthode qui permet de vider les zones de texte
     */
    public void viderText() {
        JTdepotLegal.setText("");
        JTnomCommercial.setText("");
        JTAcomposition.setText("");
        JTAeffets.setText("");
        JTAcontreIndications.setText("");
        JTprixEchantillon.setText("");
        JTcodeFamille.setText("");
        JTlibelleFamille.setText("");
    }
}
