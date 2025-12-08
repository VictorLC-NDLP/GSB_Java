package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 * Fenêtre principale de l'application GSB
 */
public class MenuPrincipal extends JFrame implements ActionListener {

    private static final long serialVersionUID = 2591453837113855452L;

    protected JInternalFrame myJInternalFrame;
    protected JDesktopPane desktopPane;
    protected JMenuBar mbar;
    protected JMenu mMedecins;
    protected JMenu mMedicaments;
    protected JMenu mVisites;
    protected JMenu mVisiteurs;

    public MenuPrincipal() {
        myJInternalFrame = new JInternalFrame();
        desktopPane = new JDesktopPane();
        desktopPane.setBackground(Color.gray);
        JPanel contentPane = (JPanel) this.getContentPane();
        contentPane.add(desktopPane, BorderLayout.CENTER);

        setTitle("GSB - Gestion des Visites");
        setSize(800, 600);

        // Ajout d'une barre de menus
        mbar = new JMenuBar();

        // Menu Médecins
        mMedecins = new JMenu("Médecins");
        JMenuItem mC1 = new JMenuItem("Consultation Médecin");
        mC1.addActionListener(this);
        mMedecins.add(mC1);
        JMenuItem mC2 = new JMenuItem("Liste Médecins");
        mC2.addActionListener(this);
        mMedecins.add(mC2);

        // Menu Médicaments
        mMedicaments = new JMenu("Médicaments");

        JMenuItem mE1 = new JMenuItem("Liste des médicaments");
        mE1.addActionListener(this);
        mMedicaments.add(mE1);

        JMenuItem mE2 = new JMenuItem("Ajout d'un médicament");
        mE2.addActionListener(this);
        mMedicaments.add(mE2);

        JMenuItem mE3 = new JMenuItem("Médicament par famille");
        mE3.addActionListener(this);
        mMedicaments.add(mE3);

        // Menu Visiteurs
        mVisiteurs = new JMenu("Visiteurs");

        JMenuItem mV1 = new JMenuItem("Liste des Visiteurs");
        mV1.addActionListener(this);
        mVisiteurs.add(mV1);

        JMenuItem mV2 = new JMenuItem("Ajout d'un Visiteur");
        mV2.addActionListener(this);
        mVisiteurs.add(mV2);

        JMenuItem mV3 = new JMenuItem("Stock échantillons visiteur");
        mV3.addActionListener(this);
        mVisiteurs.add(mV3);

        JMenuItem mV4 = new JMenuItem("Ajout échantillons visiteur");
        mV4.addActionListener(this);
        mVisiteurs.add(mV4);

        // Menu Visites
        mVisites = new JMenu("Visites");
        JMenuItem mA1 = new JMenuItem("Consultation Visite");
        mA1.addActionListener(this);
        mVisites.add(mA1);
        JMenuItem mA2 = new JMenuItem("Liste Visites");
        mA2.addActionListener(this);
        mVisites.add(mA2);

        mbar.add(mMedecins);
        mbar.add(mMedicaments);
        mbar.add(mVisiteurs);
        mbar.add(mVisites);

        setJMenuBar(mbar);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource() instanceof JMenuItem) {
            String choixOption = evt.getActionCommand();

            // Menu Médecins
            if (choixOption.equals("Consultation Médecin")) {
                ouvrirFenetre(new JIFMedecinCons());
            } else if (choixOption.equals("Liste Médecins")) {
                ouvrirFenetre(new JIFMedecinListeDic(this));
            }

            // Menu Médicaments
            else if (choixOption.equals("Liste des médicaments")) {
                ouvrirFenetre(new JIFMedicamentListe(this));
            } else if (choixOption.equals("Ajout d'un médicament")) {
                ouvrirFenetre(new JIFMedicamentAjout());
            } else if (choixOption.equals("Médicament par famille")) {
                ouvrirFenetre(new JIFMedicamentParFamille());
            }

            // Menu Visiteurs
            else if (choixOption.equals("Liste des Visiteurs")) {
                ouvrirFenetre(new JIFVisiteurListe(this));
            } else if (choixOption.equals("Ajout d'un Visiteur")) {
                ouvrirFenetre(new JIFVisiteurAjout());
            } else if (choixOption.equals("Stock échantillons visiteur")) {
                ouvrirFenetre(new JIFVisiteurStock());
            } else if (choixOption.equals("Ajout échantillons visiteur")) {
                ouvrirFenetre(new JIFVisiteurAjoutStock());
            }

            // Menu Visites
            else if (choixOption.equals("Consultation Visite")) {
                System.out.println("Consultation Visite - À implémenter");
            } else if (choixOption.equals("Liste Visites")) {
                System.out.println("Liste Visites - À implémenter");
            }
        }
    }

    public void ouvrirFenetre(JInternalFrame uneFenetre) {
        myJInternalFrame.dispose();
        myJInternalFrame = uneFenetre;
        myJInternalFrame.setVisible(true);
        myJInternalFrame.setResizable(true);
        myJInternalFrame.setMaximizable(true);
        myJInternalFrame.setClosable(true);
        myJInternalFrame.setSize(750, 500);
        desktopPane.add(myJInternalFrame);
    }
}