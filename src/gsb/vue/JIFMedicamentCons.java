package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Fenêtre interne pour consulter les médicaments
 */
public class JIFMedicamentCons extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JButton premier;
    private JButton suivant;
    private JButton precedent;
    private JButton dernier;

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

    private ArrayList<Medicament> lesMedicaments;
    private int indiceEnCours;

    public JIFMedicamentCons() {
        p = new JPanel();
        pBoutons = new JPanel();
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
        JTdepotLegal.setEditable(false);
        JTdepotLegal.setMaximumSize(JTdepotLegal.getPreferredSize());

        JTnomCommercial = new JTextField();
        JTnomCommercial.setEditable(false);

        // TextArea avec ScrollPane pour composition
        JTAcomposition = new JTextArea(3, 20);
        JTAcomposition.setLineWrap(true);
        JTAcomposition.setWrapStyleWord(true);
        JTAcomposition.setEditable(false);
        JSPcomposition = new JScrollPane(JTAcomposition);

        // TextArea avec ScrollPane pour effets
        JTAeffets = new JTextArea(3, 20);
        JTAeffets.setLineWrap(true);
        JTAeffets.setWrapStyleWord(true);
        JTAeffets.setEditable(false);
        JSPeffets = new JScrollPane(JTAeffets);

        // TextArea avec ScrollPane pour contre-indications
        JTAcontreIndications = new JTextArea(3, 20);
        JTAcontreIndications.setLineWrap(true);
        JTAcontreIndications.setWrapStyleWord(true);
        JTAcontreIndications.setEditable(false);
        JSPcontreIndications = new JScrollPane(JTAcontreIndications);

        JTprixEchantillon = new JTextField();
        JTprixEchantillon.setEditable(false);
        JTcodeFamille = new JTextField();
        JTcodeFamille.setEditable(false);
        JTlibelleFamille = new JTextField();
        JTlibelleFamille.setEditable(false);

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

        // Boutons de navigation
        premier = new JButton("Premier");
        pBoutons.add(premier);
        precedent = new JButton("Précédent");
        pBoutons.add(precedent);
        suivant = new JButton("Suivant");
        pBoutons.add(suivant);
        dernier = new JButton("Dernier");
        pBoutons.add(dernier);

        // Ajout des listeners
        premier.addActionListener(this);
        precedent.addActionListener(this);
        suivant.addActionListener(this);
        dernier.addActionListener(this);

        // Mise en forme de la fenetre
        p.add(pTexte);
        p.add(pBoutons);
        Container contentPane = getContentPane();
        contentPane.add(p);

        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Consultation Médicaments");

        // Récupération des médicaments
        lesMedicaments = MedicamentDao.retournerLesMedicaments();
        indiceEnCours = 0;

        if (lesMedicaments.size() != 0) {
            Medicament leMedicament = lesMedicaments.get(0);
            remplirText(leMedicament);
        }
    }

    /**
     * Remplit les champs avec les données d'un médicament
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
     * Vide tous les champs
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

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        if (source == premier) {
            indiceEnCours = 0;
            Medicament leMedicament = lesMedicaments.get(indiceEnCours);
            remplirText(leMedicament);
        } else if (source == dernier) {
            indiceEnCours = lesMedicaments.size() - 1;
            Medicament leMedicament = lesMedicaments.get(indiceEnCours);
            remplirText(leMedicament);
        } else if (source == precedent) {
            if (indiceEnCours > 0) {
                indiceEnCours = indiceEnCours - 1;
            }
            Medicament leMedicament = lesMedicaments.get(indiceEnCours);
            remplirText(leMedicament);
        } else if (source == suivant) {
            if (indiceEnCours < (lesMedicaments.size() - 1)) {
                indiceEnCours = indiceEnCours + 1;
            }
            Medicament leMedicament = lesMedicaments.get(indiceEnCours);
            remplirText(leMedicament);
        }
    }
}