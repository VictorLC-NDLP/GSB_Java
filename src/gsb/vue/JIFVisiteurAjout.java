package gsb.vue;

import gsb.modele.Visiteur;
import gsb.modele.Localite;
import gsb.modele.dao.VisiteurDao;
import gsb.modele.dao.LocaliteDao;
import gsb.utils.ValidationUtils;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Formulaire d'ajout d'un nouveau visiteur
 */
public class JIFVisiteurAjout extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLmatricule;
    protected JLabel JLnom;
    protected JLabel JLprenom;
    protected JLabel JLlogin;
    protected JLabel JLmdp;
    protected JLabel JLtelephone;
    protected JLabel JLadresse;
    protected JLabel JLcodePostal;
    protected JLabel JLdateEntree;
    protected JLabel JLprime;
    protected JLabel JLcodeUnite;
    protected JLabel JLnomUnite;

    protected JTextField JTmatricule;
    protected JTextField JTnom;
    protected JTextField JTprenom;
    protected JTextField JTlogin;
    protected JPasswordField JTmdp;
    protected JTextField JTtelephone;
    protected JTextField JTadresse;
    protected JTextField JTcodePostal;
    protected JTextField JTdateEntree;
    protected JTextField JTprime;
    protected JTextField JTcodeUnite;
    protected JTextField JTnomUnite;

    protected JButton JBajouter;
    protected JButton JBannuler;

    public JIFVisiteurAjout() {
        p = new JPanel();
        pBoutons = new JPanel();
        pTexte = new JPanel(new GridLayout(12, 2, 5, 5));

        // Création des labels
        JLmatricule = new JLabel("Matricule *");
        JLnom = new JLabel("Nom *");
        JLprenom = new JLabel("Prénom *");
        JLlogin = new JLabel("Login");
        JLmdp = new JLabel("Mot de passe (min 8 car.)");
        JLtelephone = new JLabel("Téléphone");
        JLadresse = new JLabel("Adresse");
        JLcodePostal = new JLabel("Code Postal *");
        JLdateEntree = new JLabel("Date entrée (JJ/MM/AAAA)");
        JLprime = new JLabel("Prime");
        JLcodeUnite = new JLabel("Code Unité *");
        JLnomUnite = new JLabel("Nom Unité");

        // Création des champs de texte
        JTmatricule = new JTextField(20);
        JTnom = new JTextField();
        JTprenom = new JTextField();
        JTlogin = new JTextField();
        JTmdp = new JPasswordField();
        JTtelephone = new JTextField();
        JTadresse = new JTextField();
        JTcodePostal = new JTextField();

        // Date par défaut = aujourd'hui
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        JTdateEntree = new JTextField(sdf.format(new Date()));

        JTprime = new JTextField("0");
        JTcodeUnite = new JTextField();
        JTnomUnite = new JTextField();

        // Ajout des composants
        pTexte.add(JLmatricule);
        pTexte.add(JTmatricule);
        pTexte.add(JLnom);
        pTexte.add(JTnom);
        pTexte.add(JLprenom);
        pTexte.add(JTprenom);
        pTexte.add(JLlogin);
        pTexte.add(JTlogin);
        pTexte.add(JLmdp);
        pTexte.add(JTmdp);
        pTexte.add(JLtelephone);
        pTexte.add(JTtelephone);
        pTexte.add(JLadresse);
        pTexte.add(JTadresse);
        pTexte.add(JLcodePostal);
        pTexte.add(JTcodePostal);
        pTexte.add(JLdateEntree);
        pTexte.add(JTdateEntree);
        pTexte.add(JLprime);
        pTexte.add(JTprime);
        pTexte.add(JLcodeUnite);
        pTexte.add(JTcodeUnite);
        pTexte.add(JLnomUnite);
        pTexte.add(JTnomUnite);

        // Boutons
        JBajouter = new JButton("Ajouter");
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

        setTitle("Ajout d'un Visiteur");
        setDefaultCloseOperation(HIDE_ON_CLOSE);
    }

    private void viderChamps() {
        JTmatricule.setText("");
        JTnom.setText("");
        JTprenom.setText("");
        JTlogin.setText("");
        JTmdp.setText("");
        JTtelephone.setText("");
        JTadresse.setText("");
        JTcodePostal.setText("");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        JTdateEntree.setText(sdf.format(new Date()));
        JTprime.setText("0");
        JTcodeUnite.setText("");
        JTnomUnite.setText("");
    }

    private boolean validerChamps() {
        // Matricule obligatoire
        if (JTmatricule.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le matricule est obligatoire !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTmatricule.requestFocus();
            return false;
        }

        // Nom obligatoire
        if (JTnom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTnom.requestFocus();
            return false;
        }

        // Prénom obligatoire
        if (JTprenom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le prénom est obligatoire !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTprenom.requestFocus();
            return false;
        }

        // Code postal obligatoire et valide
        if (JTcodePostal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le code postal est obligatoire !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTcodePostal.requestFocus();
            return false;
        }

        if (!ValidationUtils.isCodePostalValide(JTcodePostal.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Le code postal doit contenir 5 chiffres !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTcodePostal.requestFocus();
            return false;
        }

        // Vérifier que la localité existe
        Localite loc = LocaliteDao.rechercher(JTcodePostal.getText().trim());
        if (loc == null) {
            JOptionPane.showMessageDialog(this,
                    "Code postal inconnu ! Créez d'abord cette localité.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Code Unité obligatoire
        if (JTcodeUnite.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le code unité est obligatoire !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTcodeUnite.requestFocus();
            return false;
        }

        // Validation mot de passe (min 8 caractères si renseigné)
        String mdp = new String(JTmdp.getPassword());
        if (!mdp.isEmpty() && mdp.length() < 8) {
            JOptionPane.showMessageDialog(this,
                    "Le mot de passe doit contenir au moins 8 caractères !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTmdp.requestFocus();
            return false;
        }

        // Validation téléphone si renseigné
        String tel = JTtelephone.getText().trim();
        if (!tel.isEmpty() && !ValidationUtils.isTelephoneValide(tel)) {
            JOptionPane.showMessageDialog(this,
                    "Format téléphone invalide ! (Ex: 0612345678)",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            JTtelephone.requestFocus();
            return false;
        }

        // Vérifier si le visiteur existe déjà
        Visiteur existe = VisiteurDao.rechercher(JTmatricule.getText().trim());
        if (existe != null) {
            JOptionPane.showMessageDialog(this,
                    "Ce matricule existe déjà : " + JTmatricule.getText().trim(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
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
                    // Récupérer la localité
                    Localite uneLocalite = LocaliteDao.rechercher(JTcodePostal.getText().trim());

                    // Parser la date
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    Date dateEntree = sdf.parse(JTdateEntree.getText().trim());

                    // Parser la prime
                    int prime = 0;
                    try {
                        prime = Integer.parseInt(JTprime.getText().trim());
                    } catch (Exception e) {
                        prime = 0;
                    }

                    // Créer l'objet Visiteur
                    Visiteur nouveau = new Visiteur(
                            JTmatricule.getText().trim(),
                            JTnom.getText().trim(),
                            JTprenom.getText().trim(),
                            JTlogin.getText().trim(),
                            new String(JTmdp.getPassword()),
                            JTadresse.getText().trim(),
                            uneLocalite,
                            JTtelephone.getText().trim(),
                            dateEntree,
                            prime,
                            JTcodeUnite.getText().trim().toUpperCase(),
                            JTnomUnite.getText().trim()
                    );

                    // Insertion
                    int result = VisiteurDao.creer(nouveau);

                    if (result == 1) {
                        JOptionPane.showMessageDialog(this,
                                "Visiteur ajouté avec succès !\n\nMatricule: " +
                                        JTmatricule.getText().trim(),
                                "Succès",
                                JOptionPane.INFORMATION_MESSAGE);
                        viderChamps();
                        JTmatricule.requestFocus();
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