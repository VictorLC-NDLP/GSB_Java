package gsb.vue;

import gsb.modele.dao.ConnexionMySql;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Ajout d'échantillons pour un visiteur
 * La quantité est ajoutée au stock existant ou crée un nouvel enregistrement
 */
public class JIFVisiteurAjoutStock extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLcodeVisiteur;
    protected JLabel JLdepotLegal;
    protected JLabel JLquantite;

    protected JComboBox<String> JCBvisiteur;
    protected JComboBox<String> JCBmedicament;
    protected JTextField JTquantite;

    protected JButton JBajouter;
    protected JButton JBannuler;

    public JIFVisiteurAjoutStock() {
        p = new JPanel();
        pBoutons = new JPanel();
        pTexte = new JPanel(new GridLayout(3, 2, 5, 5));

        // Création des labels
        JLcodeVisiteur = new JLabel("Code visiteur *");
        JLdepotLegal = new JLabel("Dépôt légal *");
        JLquantite = new JLabel("Quantité *");

        // Liste déroulante des visiteurs
        JCBvisiteur = new JComboBox<>();
        JCBvisiteur.addItem("-- Sélectionnez --");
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

        // Liste déroulante des médicaments
        JCBmedicament = new JComboBox<>();
        JCBmedicament.addItem("-- Sélectionnez --");
        try {
            ResultSet rs = ConnexionMySql.execReqSelection(
                    "SELECT MED_DEPOTLEGAL, MED_NOMCOMMERCIAL FROM MEDICAMENT ORDER BY MED_NOMCOMMERCIAL");
            while (rs.next()) {
                String item = rs.getString(1) + " - " + rs.getString(2);
                JCBmedicament.addItem(item);
            }
            ConnexionMySql.fermerConnexionBd();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Champ quantité
        JTquantite = new JTextField();

        // Ajout des composants
        pTexte.add(JLcodeVisiteur);
        pTexte.add(JCBvisiteur);
        pTexte.add(JLdepotLegal);
        pTexte.add(JCBmedicament);
        pTexte.add(JLquantite);
        pTexte.add(JTquantite);

        // Boutons
        JBajouter = new JButton("Ajouter quantité");
        JBajouter.addActionListener(this);
        JBannuler = new JButton("Annuler");
        JBannuler.addActionListener(this);
        pBoutons.add(JBajouter);
        pBoutons.add(JBannuler);

        // Mise en forme
        p.add(pTexte);
        p.add(pBoutons);
        Container contentPane = getContentPane();
        contentPane.add(p);

        setTitle("Ajout échantillons pour un visiteur");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void viderChamps() {
        JCBvisiteur.setSelectedIndex(0);
        JCBmedicament.setSelectedIndex(0);
        JTquantite.setText("");
    }

    private boolean validerChamps() {
        // Visiteur sélectionné
        if (JCBvisiteur.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez sélectionner un visiteur !",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Médicament sélectionné
        if (JCBmedicament.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez sélectionner un médicament !",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Quantité valide
        try {
            int qte = Integer.parseInt(JTquantite.getText().trim());
            if (qte <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "La quantité doit être un nombre positif !",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            JTquantite.requestFocus();
            return false;
        }

        return true;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        if (source == JBajouter) {
            if (validerChamps()) {
                try {
                    // Extraire les codes
                    String visiteurSelection = (String) JCBvisiteur.getSelectedItem();
                    String codeVisiteur = visiteurSelection.split(" - ")[0];

                    String medicamentSelection = (String) JCBmedicament.getSelectedItem();
                    String depotLegal = medicamentSelection.split(" - ")[0];

                    int quantite = Integer.parseInt(JTquantite.getText().trim());

                    // Vérifier si l'échantillon existe déjà pour ce visiteur
                    String requeteCheck = "SELECT STOCK FROM STOCK WHERE MATRICULE='" +
                            codeVisiteur + "' AND MED_DEPOTLEGAL='" + depotLegal + "'";
                    ResultSet rs = ConnexionMySql.execReqSelection(requeteCheck);

                    int result;
                    if (rs.next()) {
                        // Stock existe déjà, on ajoute la quantité
                        int stockActuel = rs.getInt(1);
                        ConnexionMySql.fermerConnexionBd();

                        String requeteUpdate = "UPDATE STOCK SET STOCK=" + (stockActuel + quantite) +
                                " WHERE MATRICULE='" + codeVisiteur +
                                "' AND MED_DEPOTLEGAL='" + depotLegal + "'";
                        result = ConnexionMySql.execReqMaj(requeteUpdate);
                        ConnexionMySql.fermerConnexionBd();

                        if (result == 1) {
                            JOptionPane.showMessageDialog(this,
                                    "Stock mis à jour avec succès !\n" +
                                            "Ancien stock: " + stockActuel + "\n" +
                                            "Nouveau stock: " + (stockActuel + quantite),
                                    "Succès",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }
                    } else {
                        // Stock n'existe pas, on crée un nouvel enregistrement
                        ConnexionMySql.fermerConnexionBd();

                        String requeteInsert = "INSERT INTO STOCK (MED_DEPOTLEGAL, MATRICULE, STOCK) VALUES ('" +
                                depotLegal + "','" + codeVisiteur + "'," + quantite + ")";
                        result = ConnexionMySql.execReqMaj(requeteInsert);
                        ConnexionMySql.fermerConnexionBd();

                        if (result == 1) {
                            JOptionPane.showMessageDialog(this,
                                    "Stock créé avec succès !\n" +
                                            "Quantité: " + quantite,
                                    "Succès",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }
                    }

                    if (result == 1) {
                        viderChamps();
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Erreur lors de l'ajout en base de données.",
                                "Erreur",
                                JOptionPane.ERROR_MESSAGE);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this,
                            "Erreur: " + e.getMessage(),
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (source == JBannuler) {
            viderChamps();
        }
    }
}