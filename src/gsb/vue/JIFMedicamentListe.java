package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JLabel;

/**
 * Liste des médicaments avec possibilité d'afficher la fiche détaillée
 */
public class JIFMedicamentListe extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private ArrayList<Medicament> lesMedicaments;

    protected JPanel p;
    protected JScrollPane scrollPane;
    protected JPanel pSaisie;
    protected JTable table;
    protected JTextField JTcodeMedicament;
    protected JButton JBafficherFiche;
    protected MenuPrincipal fenetreContainer;

    public JIFMedicamentListe(MenuPrincipal uneFenetreContainer) {

        fenetreContainer = uneFenetreContainer;

        // Récupération des médicaments
        lesMedicaments = MedicamentDao.retournerLesMedicaments();

        int nbLignes = lesMedicaments.size();

        p = new JPanel();

        // Création du tableau avec les données
        String[][] data = new String[nbLignes][3];
        int i = 0;
        for (Medicament unMedicament : lesMedicaments) {
            data[i][0] = unMedicament.getDepotLegal();
            data[i][1] = unMedicament.getNomCommercial();
            data[i][2] = unMedicament.getLibellfamille();
            i++;
        }

        String[] columnNames = {"Code", "Nom", "Famille"};
        table = new JTable(data, columnNames);

        // Double-clic pour remplir le champ code
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        String code = (String) table.getValueAt(row, 0);
                        JTcodeMedicament.setText(code);
                        // Afficher directement la fiche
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
        pSaisie.add(new JLabel("Code : "));
        JTcodeMedicament = new JTextField(20);
        JTcodeMedicament.setMaximumSize(JTcodeMedicament.getPreferredSize());
        JBafficherFiche = new JButton("Fiche médicament détaillée");
        JBafficherFiche.addActionListener(this);
        pSaisie.add(JTcodeMedicament);
        pSaisie.add(JBafficherFiche);
        p.add(pSaisie);

        // Mise en forme de la fenêtre
        Container contentPane = getContentPane();
        contentPane.add(p);

        setTitle("Liste des médicaments");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void afficherFiche() {
        String code = JTcodeMedicament.getText().trim();

        if (code.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez saisir ou sélectionner un code médicament !",
                    "Erreur",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        System.out.println("Recherche du médicament: " + code);
        Medicament unMedicament = MedicamentDao.rechercher(code);

        if (unMedicament != null) {
            System.out.println("Médicament trouvé: " + unMedicament.getNomCommercial());
            fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(unMedicament));
        } else {
            System.out.println("Médicament non trouvé: " + code);
            JOptionPane.showMessageDialog(this,
                    "Médicament non trouvé : " + code,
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