package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

/**
 * Recherche de médicaments par famille
 */
public class JIFMedicamentParFamille extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pRecherche;
    protected JScrollPane scrollPane;
    protected JTable table;
    protected JComboBox<String> JCBfamille;
    protected JButton JBrechercher;
    protected JButton JBfermer;

    private ArrayList<Medicament> tousMedicaments;

    public JIFMedicamentParFamille() {
        p = new JPanel();
        pRecherche = new JPanel();

        // Récupérer tous les médicaments
        tousMedicaments = MedicamentDao.retournerLesMedicaments();

        // Extraire les familles uniques
        Set<String> familles = new HashSet<>();
        for (Medicament m : tousMedicaments) {
            if (m.getLibellfamille() != null && !m.getLibellfamille().trim().isEmpty()) {
                familles.add(m.getLibellfamille());
            }
        }

        // Créer la liste déroulante
        pRecherche.add(new JLabel("Famille : "));
        JCBfamille = new JComboBox<>();
        JCBfamille.addItem("-- Sélectionnez --");
        for (String famille : familles) {
            JCBfamille.addItem(famille);
        }
        JCBfamille.addActionListener(this);
        pRecherche.add(JCBfamille);

        JBrechercher = new JButton("Rechercher");
        JBrechercher.addActionListener(this);
        pRecherche.add(JBrechercher);

        JBfermer = new JButton("Fermer");
        JBfermer.addActionListener(this);
        pRecherche.add(JBfermer);

        p.add(pRecherche);

        // Tableau vide au départ
        String[] columnNames = {"Dépôt Légal", "Nom commercial", "Composition", "Effets", "Contre indications"};
        String[][] data = new String[0][5];
        table = new JTable(data, columnNames);

        scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 300));
        p.add(scrollPane);

        // Mise en forme
        Container contentPane = getContentPane();
        contentPane.add(p);

        setTitle("Médicament par famille");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void rechercherParFamille() {
        String familleSelectionnee = (String) JCBfamille.getSelectedItem();

        if (familleSelectionnee == null || familleSelectionnee.equals("-- Sélectionnez --")) {
            return;
        }

        // Filtrer les médicaments par famille
        ArrayList<Medicament> medicamentsFiltres = new ArrayList<>();
        for (Medicament m : tousMedicaments) {
            if (m.getLibellfamille() != null &&
                    m.getLibellfamille().equals(familleSelectionnee)) {
                medicamentsFiltres.add(m);
            }
        }

        // Remplir le tableau
        String[][] data = new String[medicamentsFiltres.size()][5];
        for (int i = 0; i < medicamentsFiltres.size(); i++) {
            Medicament m = medicamentsFiltres.get(i);
            data[i][0] = m.getDepotLegal();
            data[i][1] = m.getNomCommercial();
            data[i][2] = m.getComposition();
            data[i][3] = m.getEffets();
            data[i][4] = m.getContreIndications();
        }

        String[] columnNames = {"Dépôt Légal", "Nom commercial", "Composition", "Effets", "Contre indications"};
        table = new JTable(data, columnNames);

        scrollPane.setViewportView(table);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();

        if (source == JBrechercher || source == JCBfamille) {
            rechercherParFamille();
        } else if (source == JBfermer) {
            this.dispose();
        }
    }
}