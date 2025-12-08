package gsb.vue;

import gsb.modele.Medicament;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Fiche détaillée d'un médicament (lecture seule)
 */
public class JIFMedicamentFiche extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLdepotLegal;
    protected JLabel JLnomCommercial;
    protected JLabel JLcomposition;
    protected JLabel JLeffets;
    protected JLabel JLcontreIndications;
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
    protected JTextField JTcodeFamille;
    protected JTextField JTlibelleFamille;

    protected JButton JBfermer;

    public JIFMedicamentFiche(Medicament unMedicament) {
        p = new JPanel();
        pBoutons = new JPanel();
        pTexte = new JPanel(new GridLayout(7, 2, 5, 5));

        // Création des labels
        JLdepotLegal = new JLabel("Dépôt légal");
        JLnomCommercial = new JLabel("Nom commercial");
        JLcomposition = new JLabel("Composition");
        JLeffets = new JLabel("Effets");
        JLcontreIndications = new JLabel("Contre indications");
        JLcodeFamille = new JLabel("Code Famille");
        JLlibelleFamille = new JLabel("Libellé famille");

        // Création des champs de texte (non éditables)
        JTdepotLegal = new JTextField(20);
        JTdepotLegal.setEditable(false);

        JTnomCommercial = new JTextField();
        JTnomCommercial.setEditable(false);

        JTAcomposition = new JTextArea(3, 20);
        JTAcomposition.setLineWrap(true);
        JTAcomposition.setWrapStyleWord(true);
        JTAcomposition.setEditable(false);
        JSPcomposition = new JScrollPane(JTAcomposition);

        JTAeffets = new JTextArea(3, 20);
        JTAeffets.setLineWrap(true);
        JTAeffets.setWrapStyleWord(true);
        JTAeffets.setEditable(false);
        JSPeffets = new JScrollPane(JTAeffets);

        JTAcontreIndications = new JTextArea(3, 20);
        JTAcontreIndications.setLineWrap(true);
        JTAcontreIndications.setWrapStyleWord(true);
        JTAcontreIndications.setEditable(false);
        JSPcontreIndications = new JScrollPane(JTAcontreIndications);

        JTcodeFamille = new JTextField();
        JTcodeFamille.setEditable(false);

        JTlibelleFamille = new JTextField();
        JTlibelleFamille.setEditable(false);

        // Ajout des composants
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
        pTexte.add(JLcodeFamille);
        pTexte.add(JTcodeFamille);
        pTexte.add(JLlibelleFamille);
        pTexte.add(JTlibelleFamille);

        // Bouton Fermer
        JBfermer = new JButton("FERMER");
        JBfermer.addActionListener(this);
        pBoutons.add(JBfermer);

        // Mise en forme
        p.add(pTexte);
        p.add(pBoutons);
        Container contentPane = getContentPane();
        contentPane.add(p);

        // Remplir avec les données
        remplirText(unMedicament);

        setTitle("Fiche médicament");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    public void remplirText(Medicament unMedicament) {
        JTdepotLegal.setText(unMedicament.getDepotLegal());
        JTnomCommercial.setText(unMedicament.getNomCommercial());
        JTAcomposition.setText(unMedicament.getComposition());
        JTAeffets.setText(unMedicament.getEffets());
        JTAcontreIndications.setText(unMedicament.getContreIndications());
        JTcodeFamille.setText(unMedicament.getCodeFamille());
        JTlibelleFamille.setText(unMedicament.getLibellfamille());
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource() == JBfermer) {
            this.dispose();
        }
    }
}