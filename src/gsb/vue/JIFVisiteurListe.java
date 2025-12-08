package gsb.vue;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 * Liste des visiteurs avec possibilité d'afficher la fiche détaillée
 */
public class JIFVisiteurListe extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private ArrayList<Visiteur> lesVisiteurs;

    protected JPanel p;
    protected JScrollPane scrollPane;
    protected JPanel pSaisie;
    protected JTable table;
    protected JTextField JTmatricule;
    protected JButton JBafficherFiche;
    protected MenuPrincipal fenetreContainer;

    public JIFVisiteurListe(MenuPrincipal uneFenetreContainer) {

        fenetreContainer = uneFenetreContainer;

        // Récupération des visiteurs
        lesVisiteurs = VisiteurDao.retournerLesVisiteurs();

        int nbLignes = lesVisiteurs.size();

        p = new JPanel();

        // Création du tableau avec les données
        String[][] data = new String[nbLignes][3];
        int i = 0;
        for (Visiteur unVisiteur : lesVisiteurs) {
            data[i][0] = unVisiteur.getMatricule();
            data[i][1] = unVisiteur.getNom();
            data[i][2] = unVisiteur.getPrenom();
            i++;
        }

        String[] columnNames = {"Matricule", "Nom", "Prénom"};
        table = new JTable(data, columnNames);

        // Double-clic pour remplir le champ matricule
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        String matricule = (String) table.getValueAt(row, 0);
                        JTmatricule.setText(matricule);
                        afficherFiche();
                    }
                }
            }
        });

        scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(500, 250));
        p.add(scrollPane);

        // Panneau de saisie
        pSaisie = new JPanel();
        pSaisie.add(new JLabel("Matricule : "));
        JTmatricule = new JTextField(20);
        JTmatricule.setMaximumSize(JTmatricule.getPreferredSize());
        JBafficherFiche = new JButton("Fiche Visiteur détaillée");
        JBafficherFiche.addActionListener(this);
        pSaisie.add(JTmatricule);
        pSaisie.add(JBafficherFiche);
        p.add(pSaisie);

        // Mise en forme de la fenêtre
        Container contentPane = getContentPane();
        contentPane.add(p);

        setTitle("Liste des Visiteurs");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void afficherFiche() {
        String matricule = JTmatricule.getText().trim();

        if (matricule.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez saisir ou sélectionner un matricule !",
                    "Erreur",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Visiteur unVisiteur = VisiteurDao.rechercher(matricule);

        if (unVisiteur != null) {
            fenetreContainer.ouvrirFenetre(new JIFVisiteurFiche(unVisiteur));
        } else {
            JOptionPane.showMessageDialog(this,
                    "Visiteur non trouvé : " + matricule,
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        if (source == JBafficherFiche) {
            afficherFiche();
        }
    }
}