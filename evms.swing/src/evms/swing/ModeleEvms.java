package evms.swing;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import evms.Enseignant;
import evms.Evenement;
import evms.EvmsFactory;
import evms.EvmsPackage;
import evms.Inscription;
import evms.Lieu;
import evms.Participant;
import evms.SystemeEvenements;

/**
 * Acces au modele EVMS (code genere par EMF) : chargement / sauvegarde XMI
 * et regles metier appliquees par l'interface Swing.
 */
public class ModeleEvms {

	public static final String FORMAT_DATE = "yyyy-MM-dd HH:mm";

	public static final String[] STATUTS = { "EN_ATTENTE", "CONFIRMEE", "ANNULEE" };

	private final EvmsFactory factory = EvmsFactory.eINSTANCE;

	private final ResourceSet resourceSet = new ResourceSetImpl();

	private Resource resource;

	private SystemeEvenements systeme;

	private boolean modifie;

	public ModeleEvms() {
		EvmsPackage.eINSTANCE.eClass();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
		nouveau();
	}

	// ------------------------------------------------------------ fichiers

	public void nouveau() {
		resource = null;
		systeme = factory.createSystemeEvenements();
		systeme.setNom("Nouveau systeme");
		modifie = false;
	}

	public void ouvrir(File fichier) throws IOException {
		resourceSet.getResources().clear();
		Resource r = resourceSet.getResource(URI.createFileURI(fichier.getAbsolutePath()), true);
		if (r.getContents().isEmpty() || !(r.getContents().get(0) instanceof SystemeEvenements)) {
			throw new IOException("Le fichier ne contient pas de SystemeEvenements");
		}
		resource = r;
		systeme = (SystemeEvenements) r.getContents().get(0);
		modifie = false;
	}

	public void enregistrer(File fichier) throws IOException {
		URI uri = URI.createFileURI(fichier.getAbsolutePath());
		if (resource == null || !uri.equals(resource.getURI())) {
			resourceSet.getResources().clear();
			resource = resourceSet.createResource(uri);
			resource.getContents().add(systeme);
		}
		resource.save(Map.of(XMLResource.OPTION_ENCODING, "UTF-8"));
		modifie = false;
	}

	public File getFichier() {
		return resource == null ? null : new File(resource.getURI().toFileString());
	}

	public SystemeEvenements getSysteme() {
		return systeme;
	}

	public boolean isModifie() {
		return modifie;
	}

	public void marquerModifie() {
		modifie = true;
	}

	/** Remet l'indicateur de modification a une valeur memorisee (formulaire annule). */
	public void restaurerModifie(boolean valeur) {
		modifie = valeur;
	}

	// ------------------------------------------------------------ creation

	/**
	 * Les id servent d'identifiants XMI : ils doivent etre uniques dans tout le fichier,
	 * tous types confondus. On prend donc le plus grand id existant + 1.
	 */
	public int prochainId() {
		int max = 0;
		for (Iterator<EObject> it = systeme.eAllContents(); it.hasNext();) {
			EObject o = it.next();
			Object id = o.eGet(o.eClass().getEStructuralFeature("id"));
			if (id instanceof Integer) {
				max = Math.max(max, (Integer) id);
			}
		}
		return max + 1;
	}

	public Enseignant creerEnseignant() {
		Enseignant e = factory.createEnseignant();
		e.setId(prochainId());
		systeme.getEnseignants().add(e);
		modifie = true;
		return e;
	}

	public Lieu creerLieu() {
		Lieu l = factory.createLieu();
		l.setId(prochainId());
		systeme.getLieux().add(l);
		modifie = true;
		return l;
	}

	public Participant creerParticipant() {
		Participant p = factory.createParticipant();
		p.setId(prochainId());
		systeme.getParticipants().add(p);
		modifie = true;
		return p;
	}

	public Evenement creerEvenement() {
		Evenement e = factory.createEvenement();
		e.setId(prochainId());
		systeme.getEvenements().add(e);
		modifie = true;
		return e;
	}

	public Inscription creerInscription() {
		Inscription i = factory.createInscription();
		i.setId(prochainId());
		i.setDateInscription(new Date());
		i.setStatut("EN_ATTENTE");
		systeme.getInscriptions().add(i);
		modifie = true;
		return i;
	}

	// ------------------------------------------------------------ suppression

	/** Retourne un message si l'objet ne peut pas etre supprime, sinon null. */
	public String verifierSuppression(EObject o) {
		if (o instanceof Enseignant && !((Enseignant) o).getEvenements().isEmpty()) {
			return "Cet enseignant anime encore " + ((Enseignant) o).getEvenements().size() + " evenement(s).";
		}
		if (o instanceof Lieu && !((Lieu) o).getEvenements().isEmpty()) {
			return "Ce lieu accueille encore " + ((Lieu) o).getEvenements().size() + " evenement(s).";
		}
		return null;
	}

	/** Supprime l'objet ; un evenement ou un participant entraine la suppression de ses inscriptions. */
	public void supprimer(EObject o) {
		List<Inscription> liees = new ArrayList<>();
		if (o instanceof Evenement) {
			liees.addAll(((Evenement) o).getInscriptions());
		} else if (o instanceof Participant) {
			liees.addAll(((Participant) o).getInscriptions());
		}
		for (Inscription i : liees) {
			EcoreUtil.delete(i, true);
		}
		EcoreUtil.delete(o, true);
		modifie = true;
	}

	// ------------------------------------------------------------ regles metier

	public static Date lireDate(String texte) throws ParseException {
		SimpleDateFormat f = new SimpleDateFormat(FORMAT_DATE);
		f.setLenient(false);
		return f.parse(texte.trim());
	}

	public static String ecrireDate(Date d) {
		return d == null ? "" : new SimpleDateFormat(FORMAT_DATE).format(d);
	}

	public static boolean emailValide(String email) {
		return email == null || email.isEmpty() || email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
	}

	/** Inscriptions qui occupent une place (toutes sauf ANNULEE). */
	public static long placesOccupees(Evenement e) {
		return e.getInscriptions().stream().filter(i -> !"ANNULEE".equals(i.getStatut())).count();
	}

	/**
	 * Verifie qu'une inscription (nouvelle ou modifiee) est possible.
	 * @param courante l'inscription modifiee, ou null pour une nouvelle inscription
	 * @return un message d'erreur, ou null si tout est correct
	 */
	public String verifierInscription(Inscription courante, Participant p, Evenement e, String statut) {
		if (p == null || e == null) {
			return "Choisissez un participant et un evenement.";
		}
		for (Inscription i : e.getInscriptions()) {
			if (i != courante && i.getParticipant() == p) {
				return p.getPrenom() + " " + p.getNom() + " est deja inscrit(e) a cet evenement.";
			}
		}
		if (!"ANNULEE".equals(statut) && e.getLieu() != null) {
			long occupees = placesOccupees(e);
			if (courante != null && courante.getEvenement() == e && !"ANNULEE".equals(courante.getStatut())) {
				occupees--;
			}
			if (occupees >= e.getLieu().getCapacite()) {
				return "L'evenement est complet (" + e.getLieu().getCapacite() + " places).";
			}
		}
		return null;
	}

	/** Verifie qu'un lieu peut accueillir l'evenement (capacite) et qu'il est libre sur le creneau. */
	public String verifierEvenement(Evenement courant, Date debut, Date fin, Enseignant ens, Lieu lieu) {
		if (debut == null || fin == null) {
			return "Les dates de debut et de fin sont obligatoires.";
		}
		if (fin.before(debut)) {
			return "La date de fin doit etre apres la date de debut.";
		}
		if (ens == null || lieu == null) {
			return "Un evenement doit avoir un enseignant et un lieu.";
		}
		if (courant != null && placesOccupees(courant) > lieu.getCapacite()) {
			return "Le lieu " + lieu.getNom() + " est trop petit pour les inscrits actuels.";
		}
		for (Evenement autre : systeme.getEvenements()) {
			if (autre == courant || autre.getDateDebut() == null || autre.getDateFin() == null) {
				continue;
			}
			boolean chevauche = debut.before(autre.getDateFin()) && autre.getDateDebut().before(fin);
			if (chevauche && autre.getLieu() == lieu) {
				return "Le lieu est deja occupe par \"" + autre.getTitre() + "\" sur ce creneau.";
			}
			if (chevauche && autre.getEnseignant() == ens) {
				return "L'enseignant anime deja \"" + autre.getTitre() + "\" sur ce creneau.";
			}
		}
		return null;
	}

	// ------------------------------------------------------------ libelles

	public static String libelle(Object o) {
		if (o instanceof Enseignant) {
			return ((Enseignant) o).getPrenom() + " " + ((Enseignant) o).getNom();
		}
		if (o instanceof Participant) {
			return ((Participant) o).getPrenom() + " " + ((Participant) o).getNom();
		}
		if (o instanceof Lieu) {
			return ((Lieu) o).getNom();
		}
		if (o instanceof Evenement) {
			return ((Evenement) o).getTitre();
		}
		return o == null ? "" : o.toString();
	}
}
