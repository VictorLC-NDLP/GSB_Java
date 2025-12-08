package gsb.vue;

import gsb.modele.Visiteur;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Fiche détaillée d'un visiteur (lecture seule)
 */
public class JIFVisiteurFiche extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLmatricule;
    protected JLabel JLnom;
    protected JLabel JLprenom;
    protected JLabel JLtelephone;
    protected JLabel JLadresse;
    protected JLabel JLdateEntree;
    protected JLabel JLprime;
    protected JLabel JLcodeUnite;
    protected JLabel JLnomUnite;

    protected JTextField JTmatricule;
    protected JTextField JTnom;
    protected JTextField JTprenom;
    protected JTextField JTtelephone;
    protected JTextField JTadresse;
    protected JTextField JTdateEntree;
    protected JTextField JTprime;
    protected JTextField JTcodeUnite;
    protected JTextField JTnomUnite;

    protected JButton JBfermer;

    public JIFVisiteurFiche(Visiteur unVisiteur) {
        p = new JPanel();
        pBoutons = new JPanel();
        pTexte = new JPanel(new GridLayout(9, 2, 5, 5));

        // Création des labels
        JLmatricule = new JLabel("Matricule");
        JLnom = new JLabel("Nom");
        JLprenom = new JLabel("Prénom");
        JLtelephone = new JLabel("Téléphone");
        JLadresse = new JLabel("Adresse");
        JLdateEntree = new JLabel("Date entrée");
        JLprime = new JLabel("Prime");
        JLcodeUnite = new JLabel("Code Unité");
        JLnomUnite = new JLabel("Nom Unité");

        // Création des champs de texte (non éditables)
        JTmatricule = new JTextField(20);
        JTmatricule.setEditable(false);
        JTnom = new JTextField();
        JTnom.setEditable(false);
        JTprenom = new JTextField();
        JTprenom.setEditable(false);
        JTtelephone = new JTextField();
        JTtelephone.setEditable(false);
        JTadresse = new JTextField();
        JTadresse.setEditable(false);
        JTdateEntree = new JTextField();
        JTdateEntree.setEditable(false);
        JTprime = new JTextField();
        JTprime.setEditable(false);
        JTcodeUnite = new JTextField();
        JTcodeUnite.setEditable(false);
        JTnomUnite = new JTextField();
        JTnomUnite.setEditable(false);

        // Ajout des composants
        pTexte.add(JLmatricule);
        pTexte.add(JTmatricule);
        pTexte.add(JLnom);
        pTexte.add(JTnom);
        pTexte.add(JLprenom);
        pTexte.add(JTprenom);
        pTexte.add(JLtelephone);
        pTexte.add(JTtelephone);
        pTexte.add(JLadresse);
        pTexte.add(JTadresse);
        pTexte.add(JLdateEntree);
        pTexte.add(JTdateEntree);
        pTexte.add(JLprime);
        pTexte.add(JTprime);
        pTexte.add(JLcodeUnite);
        pTexte.add(JTcodeUnite);
        pTexte.add(JLnomUnite);
        pTexte.add(JTnomUnite);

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
        remplirText(unVisiteur);

        setTitle("Fiche Visiteur");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    public void remplirText(Visiteur unVisiteur) {
        JTmatricule.setText(unVisiteur.getMatricule());
        JTnom.setText(unVisiteur.getNom());
        JTprenom.setText(unVisiteur.getPrenom());
        JTtelephone.setText(unVisiteur.getTelephone());
        JTadresse.setText(unVisiteur.getAdresse());

        // Format de la date
        if (unVisiteur.getDateEntree() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            JTdateEntree.setText(sdf.format(unVisiteur.getDateEntree()));
        }

        JTprime.setText(String.valueOf(unVisiteur.getPrime()));
        JTcodeUnite.setText(unVisiteur.getCodeUnite());
        JTnomUnite.setText(unVisiteur.getNomUnite());
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource() == JBfermer) {
            this.dispose();
        }
    }
}