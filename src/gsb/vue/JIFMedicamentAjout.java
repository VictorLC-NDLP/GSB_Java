package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Formulaire d'ajout d'un nouveau médicament
 */
public class JIFMedicamentAjout extends JInternalFrame implements ActionListener {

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

    protected JButton JBajouter;
    protected JButton JBannuler;

    public JIFMedicamentAjout() {
        p = new JPanel();
        pBoutons = new JPanel();
        pTexte = new JPanel(new GridLayout(7, 2, 5, 5));

        // Création des labels
        JLdepotLegal = new JLabel("Dépôt légal *");
        JLnomCommercial = new JLabel("Nom commercial *");
        JLcomposition = new JLabel("Composition");
        JLeffets = new JLabel("Effets");
        JLcontreIndications = new JLabel("Contre indications");
        JLcodeFamille = new JLabel("Code Famille");
        JLlibelleFamille = new JLabel("Libellé famille");

        // Création des champs de texte (éditables)
        JTdepotLegal = new JTextField(20);
        JTnomCommercial = new JTextField();

        JTAcomposition = new JTextArea(3, 20);
        JTAcomposition.setLineWrap(true);
        JTAcomposition.setWrapStyleWord(true);
        JSPcomposition = new JScrollPane(JTAcomposition);

        JTAeffets = new JTextArea(3, 20);
        JTAeffets.setLineWrap(true);
        JTAeffets.setWrapStyleWord(true);
        JSPeffets = new JScrollPane(JTAeffets);

        JTAcontreIndications = new JTextArea(3, 20);
        JTAcontreIndications.setLineWrap(true);
        JTAcontreIndications.setWrapStyleWord(true);
        JSPcontreIndications = new JScrollPane(JTAcontreIndications);

        JTcodeFamille = new JTextField();
        JTlibelleFamille = new JTextField();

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

        // Boutons
        JBajouter = new JButton("AJOUTER");
        JBajouter.addActionListener(this);
        JBannuler = new JButton("ANNULER");
        JBannuler.addActionListener(this);
        pBoutons.add(JBajouter);
        pBoutons.add(JBannuler);

        // Mise en forme
        p.add(pTexte);
        p.add(pBoutons);
        Container contentPane = getContentPane();
        contentPane.add(p);

        setTitle("Ajout d'un médicament");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void viderChamps() {
        JTdepotLegal.setText("");
        JTnomCommercial.setText("");
        JTAcomposition.setText("");
        JTAeffets.setText("");
        JTAcontreIndications.setText("");
        JTcodeFamille.setText("");
        JTlibelleFamille.setText("");
    }

    private boolean validerChamps() {
        // Vérifier le dépôt légal
        if (JTdepotLegal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Le dépôt légal est obligatoire !",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            JTdepotLegal.requestFocus();
            return false;
        }

        // Vérifier le nom commercial
        if (JTnomCommercial.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Le nom commercial est obligatoire !",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            JTnomCommercial.requestFocus();
            return false;
        }

        // Vérifier si le médicament existe déjà
        String depotLegal = JTdepotLegal.getText().trim().toUpperCase();
        Medicament existe = MedicamentDao.rechercher(depotLegal);
        if (existe != null) {
            JOptionPane.showMessageDialog(this,
                    "Ce médicament existe déjà avec le code : " + depotLegal,
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        if (source == JBajouter) {
            System.out.println("Bouton AJOUTER cliqué");

            if (validerChamps()) {
                try {
                    // Récupérer les valeurs
                    String depotLegal = JTdepotLegal.getText().trim().toUpperCase();
                    String nomCommercial = JTnomCommercial.getText().trim();
                    String composition = JTAcomposition.getText().trim();
                    String effets = JTAeffets.getText().trim();
                    String contreIndic = JTAcontreIndications.getText().trim();
                    String codeFamille = JTcodeFamille.getText().trim().toUpperCase();
                    String libelleFamille = JTlibelleFamille.getText().trim();

                    // Si vides, mettre des valeurs par défaut
                    if (composition.isEmpty()) composition = "-";
                    if (effets.isEmpty()) effets = "-";
                    if (contreIndic.isEmpty()) contreIndic = "-";
                    if (codeFamille.isEmpty()) codeFamille = "XXX";
                    if (libelleFamille.isEmpty()) libelleFamille = "Non spécifiée";

                    // Créer l'objet Medicament
                    Medicament nouveau = new Medicament(
                            depotLegal,
                            nomCommercial,
                            composition,
                            effets,
                            contreIndic,
                            0.0f, // Prix échantillon par défaut
                            codeFamille,
                            libelleFamille
                    );

                    System.out.println("Création du médicament: " + depotLegal);

                    // Tenter l'insertion
                    int result = MedicamentDao.creer(nouveau);

                    System.out.println("Résultat insertion: " + result);

                    if (result == 1) {
                        JOptionPane.showMessageDialog(this,
                                "Médicament ajouté avec succès !\n\nCode: " + depotLegal,
                                "Succès",
                                JOptionPane.INFORMATION_MESSAGE);
                        viderChamps();
                        JTdepotLegal.requestFocus();
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Erreur lors de l'ajout en base de données.\n" +
                                        "Vérifiez la console pour plus de détails.",
                                "Erreur",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception e) {
                    System.err.println("Exception lors de l'ajout:");
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this,
                            "Erreur technique:\n" + e.getMessage(),
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (source == JBannuler) {
            int reponse = JOptionPane.showConfirmDialog(this,
                    "Voulez-vous vraiment annuler ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION);

            if (reponse == JOptionPane.YES_OPTION) {
                viderChamps();
            }
        }
    }
}