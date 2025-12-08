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
        setSize(700, 500);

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
        JMenuItem mE1 = new JMenuItem("Consultation Médicament");
        mE1.addActionListener(this);
        mMedicaments.add(mE1);
        JMenuItem mE2 = new JMenuItem("Liste Médicaments");
        mE2.addActionListener(this);
        mMedicaments.add(mE2);

        // Menu Visiteurs
        mVisiteurs = new JMenu("Visiteurs");
        JMenuItem mV1 = new JMenuItem("Consultation Visiteur");
        mV1.addActionListener(this);
        mVisiteurs.add(mV1);
        JMenuItem mV2 = new JMenuItem("Liste Visiteurs");
        mV2.addActionListener(this);
        mVisiteurs.add(mV2);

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
            else if (choixOption.equals("Consultation Médicament")) {
                ouvrirFenetre(new JIFMedicamentCons());
            } else if (choixOption.equals("Liste Médicaments")) {
                // TODO: Créer JIFMedicamentListe
                System.out.println("Liste Médicaments - À implémenter");
            }

            // Menu Visiteurs
            else if (choixOption.equals("Consultation Visiteur")) {
                // TODO: Créer JIFVisiteurCons
                System.out.println("Consultation Visiteur - À implémenter");
            } else if (choixOption.equals("Liste Visiteurs")) {
                // TODO: Créer JIFVisiteurListe
                System.out.println("Liste Visiteurs - À implémenter");
            }

            // Menu Visites
            else if (choixOption.equals("Consultation Visite")) {
                // TODO: Créer JIFVisiteCons
                System.out.println("Consultation Visite - À implémenter");
            } else if (choixOption.equals("Liste Visites")) {
                // TODO: Créer JIFVisiteListe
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
        myJInternalFrame.setSize(650, 450);
        desktopPane.add(myJInternalFrame);
    }
}