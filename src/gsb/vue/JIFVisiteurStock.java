package gsb.vue;

import gsb.modele.dao.ConnexionMySql;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 * Affichage du stock d'échantillons pour un visiteur
 */
public class JIFVisiteurStock extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pRecherche;
    protected JScrollPane scrollPane;
    protected JTable table;
    protected JComboBox<String> JCBvisiteur;
    protected JTextField JTcodeVisiteur;
    protected JButton JBafficher;
    protected JButton JBfermer;

    public JIFVisiteurStock() {
        p = new JPanel();
        pRecherche = new JPanel();

        // Liste déroulante des visiteurs
        pRecherche.add(new JLabel("Code visiteur : "));
        JCBvisiteur = new JComboBox<>();
        JCBvisiteur.addItem("-- Sélectionnez --");

        // Récupérer tous les matricules
        try {
            ResultSet rs = ConnexionMySql.execReqSelection(
                    "SELECT MATRICULE, NOM, PRENOM FROM VISITEUR ORDER BY MATRICULE");
            while (rs.next()) {
                String item = rs.getString(1) + " - " + rs.getString(2) + " " + rs.getString(3);
                JCBvisiteur.addItem(item);
            }
            ConnexionMySql.fermerConnexionBd();
        } catch (Exception e) {
            e.printStackTrace();
        }

        JCBvisiteur.addActionListener(this);
        pRecherche.add(JCBvisiteur);

        // Ou saisie directe
        pRecherche.add(new JLabel(" ou saisie : "));
        JTcodeVisiteur = new JTextField(10);
        pRecherche.add(JTcodeVisiteur);

        JBafficher = new JButton("Afficher");
        JBafficher.addActionListener(this);
        pRecherche.add(JBafficher);

        JBfermer = new JButton("Fermer");
        JBfermer.addActionListener(this);
        pRecherche.add(JBfermer);

        p.add(pRecherche);

        // Tableau vide au départ
        String[] columnNames = {"Code", "Nom", "Stock"};
        String[][] data = new String[0][3];
        table = new JTable(data, columnNames);

        scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        p.add(scrollPane);

        // Mise en forme
        Container contentPane = getContentPane();
        contentPane.add(p);

        setTitle("Stock échantillon pour un visiteur");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void afficherStock() {
        String codeVisiteur = JTcodeVisiteur.getText().trim();

        // Si la saisie est vide, regarder la combo
        if (codeVisiteur.isEmpty()) {
            String selection = (String) JCBvisiteur.getSelectedItem();
            if (selection != null && !selection.equals("-- Sélectionnez --")) {
                // Extraire le matricule (avant le " - ")
                codeVisiteur = selection.split(" - ")[0];
                JTcodeVisiteur.setText(codeVisiteur);
            }
        }

        if (codeVisiteur.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez sélectionner ou saisir un code visiteur !",
                    "Erreur",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Récupérer le stock du visiteur
            String requete = "SELECT S.MED_DEPOTLEGAL, M.MED_NOMCOMMERCIAL, S.STOCK " +
                    "FROM STOCK S " +
                    "INNER JOIN MEDICAMENT M ON S.MED_DEPOTLEGAL = M.MED_DEPOTLEGAL " +
                    "WHERE S.MATRICULE = '" + codeVisiteur + "' " +
                    "ORDER BY M.MED_NOMCOMMERCIAL";

            ResultSet rs = ConnexionMySql.execReqSelection(requete);

            // Compter les résultats
            ArrayList<String[]> lignes = new ArrayList<>();
            while (rs.next()) {
                String[] ligne = new String[3];
                ligne[0] = rs.getString(1);
                ligne[1] = rs.getString(2);
                ligne[2] = String.valueOf(rs.getInt(3));
                lignes.add(ligne);
            }
            ConnexionMySql.fermerConnexionBd();

            if (lignes.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Aucun stock trouvé pour ce visiteur.",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            // Remplir le tableau
            String[][] data = new String[lignes.size()][3];
            for (int i = 0; i < lignes.size(); i++) {
                data[i] = lignes.get(i);
            }

            String[] columnNames = {"Code", "Nom", "Stock"};
            table = new JTable(data, columnNames);
            scrollPane.setViewportView(table);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Erreur lors de la récupération du stock:\n" + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        if (source == JBafficher || source == JCBvisiteur) {
            afficherStock();
        } else if (source == JBfermer) {
            this.dispose();
        }
    }
}