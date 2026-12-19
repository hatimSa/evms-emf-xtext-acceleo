package evms.swing;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;

import evms.Enseignant;
import evms.Evenement;
import evms.Inscription;
import evms.Lieu;
import evms.Participant;

/**
 * Application Swing de gestion des evenements, construite sur le code genere par EMF.
 * Les donnees sont lues et enregistrees au format .evms (XMI), le meme que l'editeur arborescent,
 * le diagramme Sirius et le DSL Xtext.
 */
public class EvmsApp extends JFrame {

	private static final long serialVersionUID = 1L;

	private final ModeleEvms modele = new ModeleEvms();
	private final JLabel statut = new JLabel(" ");
	private final JTabbedPane onglets = new JTabbedPane();

	private PanneauListe<Evenement> evenements;
	private PanneauListe<Enseignant> enseignants;
	private PanneauListe<Lieu> lieux;
	private PanneauListe<Participant> participants;
	private PanneauListe<Inscription> inscriptions;

	public EvmsApp() {
		super("EVMS - Gestion des evenements");
		setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				quitter();
			}
		});
		setJMenuBar(creerMenu());
		creerOnglets();
		add(onglets, BorderLayout.CENTER);
		statut.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
		add(statut, BorderLayout.SOUTH);
		setSize(1000, 600);
		setLocationRelativeTo(null);
		rafraichir();
	}

	// ------------------------------------------------------------ menus

	private JMenuBar creerMenu() {
		JMenuBar barre = new JMenuBar();
		JMenu fichier = new JMenu("Fichier");
		fichier.add(item("Nouveau", KeyEvent.VK_N, () -> {
			if (confirmerPerte()) {
				modele.nouveau();
				rafraichir();
			}
		}));
		fichier.add(item("Ouvrir...", KeyEvent.VK_O, this::ouvrir));
		fichier.add(item("Enregistrer", KeyEvent.VK_S, () -> enregistrer(false)));
		fichier.add(item("Enregistrer sous...", 0, () -> enregistrer(true)));
		fichier.addSeparator();
		fichier.add(item("Renommer le systeme...", 0, () -> {
			String nom = JOptionPane.showInputDialog(this, "Nom du systeme :", modele.getSysteme().getNom());
			if (nom != null) {
				modele.getSysteme().setNom(nom);
				modele.marquerModifie();
				rafraichir();
			}
		}));
		fichier.addSeparator();
		fichier.add(item("Quitter", KeyEvent.VK_Q, this::quitter));
		barre.add(fichier);
		return barre;
	}

	private JMenuItem item(String texte, int touche, Runnable action) {
		JMenuItem i = new JMenuItem(texte);
		if (touche != 0) {
			i.setAccelerator(KeyStroke.getKeyStroke(touche, java.awt.Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()));
		}
		i.addActionListener(e -> action.run());
		return i;
	}

	private JFileChooser choisisseur() {
		JFileChooser c = new JFileChooser(modele.getFichier() != null ? modele.getFichier().getParentFile() : new File("."));
		c.setFileFilter(new FileNameExtensionFilter("Modeles EVMS (*.evms)", "evms"));
		return c;
	}

	private void ouvrir() {
		if (!confirmerPerte()) {
			return;
		}
		JFileChooser c = choisisseur();
		if (c.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
			try {
				modele.ouvrir(c.getSelectedFile());
			} catch (Exception ex) {
				Formulaire.erreur(this, "Ouverture impossible : " + ex.getMessage());
			}
			rafraichir();
		}
	}

	private boolean enregistrer(boolean choisir) {
		File f = modele.getFichier();
		if (choisir || f == null) {
			JFileChooser c = choisisseur();
			if (c.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
				return false;
			}
			f = c.getSelectedFile();
			if (!f.getName().endsWith(".evms")) {
				f = new File(f.getParentFile(), f.getName() + ".evms");
			}
		}
		try {
			modele.enregistrer(f);
			rafraichir();
			return true;
		} catch (Exception ex) {
			Formulaire.erreur(this, "Enregistrement impossible : " + ex.getMessage());
			return false;
		}
	}

	private boolean confirmerPerte() {
		if (!modele.isModifie()) {
			return true;
		}
		int r = JOptionPane.showConfirmDialog(this, "Enregistrer les modifications ?", "EVMS",
				JOptionPane.YES_NO_CANCEL_OPTION);
		return r == JOptionPane.NO_OPTION || (r == JOptionPane.YES_OPTION && enregistrer(false));
	}

	private void quitter() {
		if (confirmerPerte()) {
			dispose();
			System.exit(0);
		}
	}

	// ------------------------------------------------------------ onglets

	private void creerOnglets() {
		evenements = new PanneauListe<>(modele, () -> modele.getSysteme().getEvenements(),
				new String[] { "Id", "Titre", "Debut", "Fin", "Enseignant", "Lieu", "Places" },
				e -> new Object[] { e.getId(), e.getTitre(), ModeleEvms.ecrireDate(e.getDateDebut()),
						ModeleEvms.ecrireDate(e.getDateFin()), ModeleEvms.libelle(e.getEnseignant()),
						ModeleEvms.libelle(e.getLieu()),
						ModeleEvms.placesOccupees(e) + " / " + (e.getLieu() == null ? "?" : e.getLieu().getCapacite()) },
				modele::creerEvenement, this::editerEvenement, this::rafraichir);
		enseignants = new PanneauListe<>(modele, () -> modele.getSysteme().getEnseignants(),
				new String[] { "Id", "Nom", "Prenom", "Email", "Evenements" },
				e -> new Object[] { e.getId(), e.getNom(), e.getPrenom(), e.getEmail(), e.getEvenements().size() },
				modele::creerEnseignant, this::editerEnseignant, this::rafraichir);
		lieux = new PanneauListe<>(modele, () -> modele.getSysteme().getLieux(),
				new String[] { "Id", "Nom", "Adresse", "Capacite", "Evenements" },
				l -> new Object[] { l.getId(), l.getNom(), l.getAdresse(), l.getCapacite(), l.getEvenements().size() },
				modele::creerLieu, this::editerLieu, this::rafraichir);
		participants = new PanneauListe<>(modele, () -> modele.getSysteme().getParticipants(),
				new String[] { "Id", "Nom", "Prenom", "Email", "Inscriptions" },
				p -> new Object[] { p.getId(), p.getNom(), p.getPrenom(), p.getEmail(), p.getInscriptions().size() },
				modele::creerParticipant, this::editerParticipant, this::rafraichir);
		inscriptions = new PanneauListe<>(modele, () -> modele.getSysteme().getInscriptions(),
				new String[] { "Id", "Participant", "Evenement", "Date", "Statut" },
				i -> new Object[] { i.getId(), ModeleEvms.libelle(i.getParticipant()),
						ModeleEvms.libelle(i.getEvenement()), ModeleEvms.ecrireDate(i.getDateInscription()),
						i.getStatut() },
				modele::creerInscription, this::editerInscription, this::rafraichir);

		onglets.addTab("Evenements", evenements);
		onglets.addTab("Inscriptions", inscriptions);
		onglets.addTab("Participants", participants);
		onglets.addTab("Enseignants", enseignants);
		onglets.addTab("Lieux", lieux);
	}

	private void rafraichir() {
		for (Component c : onglets.getComponents()) {
			((PanneauListe<?>) c).rafraichir();
		}
		File f = modele.getFichier();
		setTitle("EVMS - " + modele.getSysteme().getNom() + (f != null ? " [" + f.getName() + "]" : "")
				+ (modele.isModifie() ? " *" : ""));
		statut.setText(modele.getSysteme().getEvenements().size() + " evenement(s), "
				+ modele.getSysteme().getParticipants().size() + " participant(s), "
				+ modele.getSysteme().getInscriptions().size() + " inscription(s)");
	}

	// ------------------------------------------------------------ formulaires

	private boolean editerEnseignant(Enseignant e, boolean nouveau) {
		Formulaire f = new Formulaire();
		JTextField nom = f.ajouter("Nom :", new JTextField(e.getNom(), 20));
		JTextField prenom = f.ajouter("Prenom :", new JTextField(e.getPrenom(), 20));
		JTextField email = f.ajouter("Email :", new JTextField(e.getEmail(), 20));
		while (f.afficher(this, nouveau ? "Nouvel enseignant" : "Modifier l'enseignant")) {
			if (nom.getText().isBlank()) {
				Formulaire.erreur(this, "Le nom est obligatoire.");
			} else if (!ModeleEvms.emailValide(email.getText().trim())) {
				Formulaire.erreur(this, "Adresse email invalide.");
			} else {
				e.setNom(nom.getText().trim());
				e.setPrenom(prenom.getText().trim());
				e.setEmail(email.getText().trim());
				return true;
			}
		}
		return false;
	}

	private boolean editerParticipant(Participant p, boolean nouveau) {
		Formulaire f = new Formulaire();
		JTextField nom = f.ajouter("Nom :", new JTextField(p.getNom(), 20));
		JTextField prenom = f.ajouter("Prenom :", new JTextField(p.getPrenom(), 20));
		JTextField email = f.ajouter("Email :", new JTextField(p.getEmail(), 20));
		while (f.afficher(this, nouveau ? "Nouveau participant" : "Modifier le participant")) {
			if (nom.getText().isBlank()) {
				Formulaire.erreur(this, "Le nom est obligatoire.");
			} else if (!ModeleEvms.emailValide(email.getText().trim())) {
				Formulaire.erreur(this, "Adresse email invalide.");
			} else {
				p.setNom(nom.getText().trim());
				p.setPrenom(prenom.getText().trim());
				p.setEmail(email.getText().trim());
				return true;
			}
		}
		return false;
	}

	private boolean editerLieu(Lieu l, boolean nouveau) {
		Formulaire f = new Formulaire();
		JTextField nom = f.ajouter("Nom :", new JTextField(l.getNom(), 20));
		JTextField adresse = f.ajouter("Adresse :", new JTextField(l.getAdresse(), 20));
		JSpinner capacite = f.ajouter("Capacite :",
				new JSpinner(new SpinnerNumberModel(Math.max(1, l.getCapacite()), 1, 100000, 1)));
		while (f.afficher(this, nouveau ? "Nouveau lieu" : "Modifier le lieu")) {
			int cap = (Integer) capacite.getValue();
			long maxInscrits = l.getEvenements().stream().mapToLong(ModeleEvms::placesOccupees).max().orElse(0);
			if (nom.getText().isBlank()) {
				Formulaire.erreur(this, "Le nom est obligatoire.");
			} else if (cap < maxInscrits) {
				Formulaire.erreur(this, "Un evenement de ce lieu a deja " + maxInscrits + " inscrits.");
			} else {
				l.setNom(nom.getText().trim());
				l.setAdresse(adresse.getText().trim());
				l.setCapacite(cap);
				return true;
			}
		}
		return false;
	}

	private boolean editerEvenement(Evenement e, boolean nouveau) {
		List<Enseignant> listeEns = modele.getSysteme().getEnseignants();
		List<Lieu> listeLieux = modele.getSysteme().getLieux();
		if (listeEns.isEmpty() || listeLieux.isEmpty()) {
			Formulaire.erreur(this, "Creez d'abord au moins un enseignant et un lieu.");
			return false;
		}
		Formulaire f = new Formulaire();
		JTextField titre = f.ajouter("Titre :", new JTextField(e.getTitre(), 25));
		JTextArea description = new JTextArea(e.getDescription(), 3, 25);
		description.setLineWrap(true);
		f.ajouter("Description :", new JScrollPane(description));
		JTextField debut = f.ajouter("Debut (" + ModeleEvms.FORMAT_DATE + ") :",
				new JTextField(ModeleEvms.ecrireDate(e.getDateDebut()), 16));
		JTextField fin = f.ajouter("Fin (" + ModeleEvms.FORMAT_DATE + ") :",
				new JTextField(ModeleEvms.ecrireDate(e.getDateFin()), 16));
		JComboBox<Enseignant> ens = f.ajouter("Enseignant :", combo(listeEns.toArray(new Enseignant[0]), e.getEnseignant()));
		JComboBox<Lieu> lieu = f.ajouter("Lieu :", combo(listeLieux.toArray(new Lieu[0]), e.getLieu()));
		while (f.afficher(this, nouveau ? "Nouvel evenement" : "Modifier l'evenement")) {
			try {
				if (titre.getText().isBlank()) {
					Formulaire.erreur(this, "Le titre est obligatoire.");
					continue;
				}
				Date d = ModeleEvms.lireDate(debut.getText());
				Date df = ModeleEvms.lireDate(fin.getText());
				Enseignant en = (Enseignant) ens.getSelectedItem();
				Lieu li = (Lieu) lieu.getSelectedItem();
				String erreur = modele.verifierEvenement(e, d, df, en, li);
				if (erreur != null) {
					Formulaire.erreur(this, erreur);
					continue;
				}
				e.setTitre(titre.getText().trim());
				e.setDescription(description.getText().trim());
				e.setDateDebut(d);
				e.setDateFin(df);
				e.setEnseignant(en);
				e.setLieu(li);
				return true;
			} catch (ParseException ex) {
				Formulaire.erreur(this, "Date invalide, format attendu : " + ModeleEvms.FORMAT_DATE);
			}
		}
		return false;
	}

	private boolean editerInscription(Inscription i, boolean nouveau) {
		List<Participant> listeP = modele.getSysteme().getParticipants();
		List<Evenement> listeE = modele.getSysteme().getEvenements();
		if (listeP.isEmpty() || listeE.isEmpty()) {
			Formulaire.erreur(this, "Creez d'abord au moins un participant et un evenement.");
			return false;
		}
		Formulaire f = new Formulaire();
		JComboBox<Participant> part = f.ajouter("Participant :", combo(listeP.toArray(new Participant[0]), i.getParticipant()));
		JComboBox<Evenement> evt = f.ajouter("Evenement :", combo(listeE.toArray(new Evenement[0]), i.getEvenement()));
		JTextField date = f.ajouter("Date (" + ModeleEvms.FORMAT_DATE + ") :",
				new JTextField(ModeleEvms.ecrireDate(i.getDateInscription()), 16));
		JComboBox<String> stat = f.ajouter("Statut :", new JComboBox<>(ModeleEvms.STATUTS));
		stat.setSelectedItem(i.getStatut());
		Inscription courante = nouveau ? null : i;
		while (f.afficher(this, nouveau ? "Nouvelle inscription" : "Modifier l'inscription")) {
			try {
				Participant p = (Participant) part.getSelectedItem();
				Evenement e = (Evenement) evt.getSelectedItem();
				String s = (String) stat.getSelectedItem();
				Date d = ModeleEvms.lireDate(date.getText());
				String erreur = modele.verifierInscription(courante, p, e, s);
				if (erreur != null) {
					Formulaire.erreur(this, erreur);
					continue;
				}
				i.setParticipant(p);
				i.setEvenement(e);
				i.setDateInscription(d);
				i.setStatut(s);
				return true;
			} catch (ParseException ex) {
				Formulaire.erreur(this, "Date invalide, format attendu : " + ModeleEvms.FORMAT_DATE);
			}
		}
		return false;
	}

	private <T> JComboBox<T> combo(T[] valeurs, T selection) {
		JComboBox<T> c = new JComboBox<>(valeurs);
		c.setRenderer(new javax.swing.DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {
				return super.getListCellRendererComponent(list, ModeleEvms.libelle(value), index, isSelected, cellHasFocus);
			}
		});
		if (selection != null) {
			c.setSelectedItem(selection);
		}
		return c;
	}

	// ------------------------------------------------------------ lancement

	/** Argument optionnel : chemin d'un fichier .evms a ouvrir au demarrage. */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			} catch (Exception ignore) {
				// look and feel par defaut
			}
			EvmsApp app = new EvmsApp();
			if (args.length > 0) {
				try {
					app.modele.ouvrir(new File(args[0]));
					app.rafraichir();
				} catch (Exception ex) {
					Formulaire.erreur(app, "Ouverture impossible : " + ex.getMessage());
				}
			}
			app.setVisible(true);
		});
	}
}
