/**
 */
package evms;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see evms.EvmsFactory
 * @model kind="package"
 * @generated
 */
public interface EvmsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "evms";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/evms";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "evms";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EvmsPackage eINSTANCE = evms.impl.EvmsPackageImpl.init();

	/**
	 * The meta object id for the '{@link evms.impl.SystemeEvenementsImpl <em>Systeme Evenements</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see evms.impl.SystemeEvenementsImpl
	 * @see evms.impl.EvmsPackageImpl#getSystemeEvenements()
	 * @generated
	 */
	int SYSTEME_EVENEMENTS = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS__NOM = 0;

	/**
	 * The feature id for the '<em><b>Enseignants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS__ENSEIGNANTS = 1;

	/**
	 * The feature id for the '<em><b>Lieux</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS__LIEUX = 2;

	/**
	 * The feature id for the '<em><b>Evenements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS__EVENEMENTS = 3;

	/**
	 * The feature id for the '<em><b>Participants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS__PARTICIPANTS = 4;

	/**
	 * The feature id for the '<em><b>Inscriptions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS__INSCRIPTIONS = 5;

	/**
	 * The number of structural features of the '<em>Systeme Evenements</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Systeme Evenements</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SYSTEME_EVENEMENTS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link evms.impl.EnseignantImpl <em>Enseignant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see evms.impl.EnseignantImpl
	 * @see evms.impl.EvmsPackageImpl#getEnseignant()
	 * @generated
	 */
	int ENSEIGNANT = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__NOM = 1;

	/**
	 * The feature id for the '<em><b>Prenom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__PRENOM = 2;

	/**
	 * The feature id for the '<em><b>Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__EMAIL = 3;

	/**
	 * The feature id for the '<em><b>Evenements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__EVENEMENTS = 4;

	/**
	 * The feature id for the '<em><b>Telephone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__TELEPHONE = 5;

	/**
	 * The number of structural features of the '<em>Enseignant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Enseignant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link evms.impl.EvenementImpl <em>Evenement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see evms.impl.EvenementImpl
	 * @see evms.impl.EvmsPackageImpl#getEvenement()
	 * @generated
	 */
	int EVENEMENT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__ID = 0;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__TITRE = 1;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__DESCRIPTION = 2;

	/**
	 * The feature id for the '<em><b>Date Debut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__DATE_DEBUT = 3;

	/**
	 * The feature id for the '<em><b>Date Fin</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__DATE_FIN = 4;

	/**
	 * The feature id for the '<em><b>Enseignant</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__ENSEIGNANT = 5;

	/**
	 * The feature id for the '<em><b>Inscriptions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__INSCRIPTIONS = 6;

	/**
	 * The feature id for the '<em><b>Lieu</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__LIEU = 7;

	/**
	 * The number of structural features of the '<em>Evenement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Evenement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link evms.impl.ParticipantImpl <em>Participant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see evms.impl.ParticipantImpl
	 * @see evms.impl.EvmsPackageImpl#getParticipant()
	 * @generated
	 */
	int PARTICIPANT = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__NOM = 1;

	/**
	 * The feature id for the '<em><b>Prenom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__PRENOM = 2;

	/**
	 * The feature id for the '<em><b>Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__EMAIL = 3;

	/**
	 * The feature id for the '<em><b>Inscriptions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__INSCRIPTIONS = 4;

	/**
	 * The number of structural features of the '<em>Participant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Participant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link evms.impl.InscriptionImpl <em>Inscription</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see evms.impl.InscriptionImpl
	 * @see evms.impl.EvmsPackageImpl#getInscription()
	 * @generated
	 */
	int INSCRIPTION = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__ID = 0;

	/**
	 * The feature id for the '<em><b>Date Inscription</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__DATE_INSCRIPTION = 1;

	/**
	 * The feature id for the '<em><b>Statut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__STATUT = 2;

	/**
	 * The feature id for the '<em><b>Evenement</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__EVENEMENT = 3;

	/**
	 * The feature id for the '<em><b>Participant</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__PARTICIPANT = 4;

	/**
	 * The number of structural features of the '<em>Inscription</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Inscription</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link evms.impl.LieuImpl <em>Lieu</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see evms.impl.LieuImpl
	 * @see evms.impl.EvmsPackageImpl#getLieu()
	 * @generated
	 */
	int LIEU = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__NOM = 1;

	/**
	 * The feature id for the '<em><b>Adresse</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__ADRESSE = 2;

	/**
	 * The feature id for the '<em><b>Capacite</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__CAPACITE = 3;

	/**
	 * The feature id for the '<em><b>Evenements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__EVENEMENTS = 4;

	/**
	 * The number of structural features of the '<em>Lieu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Lieu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU_OPERATION_COUNT = 0;


	/**
	 * Returns the meta object for class '{@link evms.SystemeEvenements <em>Systeme Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Systeme Evenements</em>'.
	 * @see evms.SystemeEvenements
	 * @generated
	 */
	EClass getSystemeEvenements();

	/**
	 * Returns the meta object for the attribute '{@link evms.SystemeEvenements#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see evms.SystemeEvenements#getNom()
	 * @see #getSystemeEvenements()
	 * @generated
	 */
	EAttribute getSystemeEvenements_Nom();

	/**
	 * Returns the meta object for the containment reference list '{@link evms.SystemeEvenements#getEnseignants <em>Enseignants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Enseignants</em>'.
	 * @see evms.SystemeEvenements#getEnseignants()
	 * @see #getSystemeEvenements()
	 * @generated
	 */
	EReference getSystemeEvenements_Enseignants();

	/**
	 * Returns the meta object for the containment reference list '{@link evms.SystemeEvenements#getLieux <em>Lieux</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Lieux</em>'.
	 * @see evms.SystemeEvenements#getLieux()
	 * @see #getSystemeEvenements()
	 * @generated
	 */
	EReference getSystemeEvenements_Lieux();

	/**
	 * Returns the meta object for the containment reference list '{@link evms.SystemeEvenements#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Evenements</em>'.
	 * @see evms.SystemeEvenements#getEvenements()
	 * @see #getSystemeEvenements()
	 * @generated
	 */
	EReference getSystemeEvenements_Evenements();

	/**
	 * Returns the meta object for the containment reference list '{@link evms.SystemeEvenements#getParticipants <em>Participants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Participants</em>'.
	 * @see evms.SystemeEvenements#getParticipants()
	 * @see #getSystemeEvenements()
	 * @generated
	 */
	EReference getSystemeEvenements_Participants();

	/**
	 * Returns the meta object for the containment reference list '{@link evms.SystemeEvenements#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Inscriptions</em>'.
	 * @see evms.SystemeEvenements#getInscriptions()
	 * @see #getSystemeEvenements()
	 * @generated
	 */
	EReference getSystemeEvenements_Inscriptions();

	/**
	 * Returns the meta object for class '{@link evms.Enseignant <em>Enseignant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Enseignant</em>'.
	 * @see evms.Enseignant
	 * @generated
	 */
	EClass getEnseignant();

	/**
	 * Returns the meta object for the attribute '{@link evms.Enseignant#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see evms.Enseignant#getId()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Id();

	/**
	 * Returns the meta object for the attribute '{@link evms.Enseignant#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see evms.Enseignant#getNom()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Nom();

	/**
	 * Returns the meta object for the attribute '{@link evms.Enseignant#getPrenom <em>Prenom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Prenom</em>'.
	 * @see evms.Enseignant#getPrenom()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Prenom();

	/**
	 * Returns the meta object for the attribute '{@link evms.Enseignant#getEmail <em>Email</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Email</em>'.
	 * @see evms.Enseignant#getEmail()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Email();

	/**
	 * Returns the meta object for the reference list '{@link evms.Enseignant#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Evenements</em>'.
	 * @see evms.Enseignant#getEvenements()
	 * @see #getEnseignant()
	 * @generated
	 */
	EReference getEnseignant_Evenements();

	/**
	 * Returns the meta object for the attribute '{@link evms.Enseignant#getTelephone <em>Telephone</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Telephone</em>'.
	 * @see evms.Enseignant#getTelephone()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Telephone();

	/**
	 * Returns the meta object for class '{@link evms.Evenement <em>Evenement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Evenement</em>'.
	 * @see evms.Evenement
	 * @generated
	 */
	EClass getEvenement();

	/**
	 * Returns the meta object for the attribute '{@link evms.Evenement#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see evms.Evenement#getId()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_Id();

	/**
	 * Returns the meta object for the attribute '{@link evms.Evenement#getTitre <em>Titre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Titre</em>'.
	 * @see evms.Evenement#getTitre()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_Titre();

	/**
	 * Returns the meta object for the attribute '{@link evms.Evenement#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see evms.Evenement#getDescription()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_Description();

	/**
	 * Returns the meta object for the attribute '{@link evms.Evenement#getDateDebut <em>Date Debut</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date Debut</em>'.
	 * @see evms.Evenement#getDateDebut()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_DateDebut();

	/**
	 * Returns the meta object for the attribute '{@link evms.Evenement#getDateFin <em>Date Fin</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date Fin</em>'.
	 * @see evms.Evenement#getDateFin()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_DateFin();

	/**
	 * Returns the meta object for the reference '{@link evms.Evenement#getEnseignant <em>Enseignant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Enseignant</em>'.
	 * @see evms.Evenement#getEnseignant()
	 * @see #getEvenement()
	 * @generated
	 */
	EReference getEvenement_Enseignant();

	/**
	 * Returns the meta object for the reference list '{@link evms.Evenement#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Inscriptions</em>'.
	 * @see evms.Evenement#getInscriptions()
	 * @see #getEvenement()
	 * @generated
	 */
	EReference getEvenement_Inscriptions();

	/**
	 * Returns the meta object for the reference '{@link evms.Evenement#getLieu <em>Lieu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Lieu</em>'.
	 * @see evms.Evenement#getLieu()
	 * @see #getEvenement()
	 * @generated
	 */
	EReference getEvenement_Lieu();

	/**
	 * Returns the meta object for class '{@link evms.Participant <em>Participant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Participant</em>'.
	 * @see evms.Participant
	 * @generated
	 */
	EClass getParticipant();

	/**
	 * Returns the meta object for the attribute '{@link evms.Participant#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see evms.Participant#getId()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Id();

	/**
	 * Returns the meta object for the attribute '{@link evms.Participant#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see evms.Participant#getNom()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Nom();

	/**
	 * Returns the meta object for the attribute '{@link evms.Participant#getPrenom <em>Prenom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Prenom</em>'.
	 * @see evms.Participant#getPrenom()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Prenom();

	/**
	 * Returns the meta object for the attribute '{@link evms.Participant#getEmail <em>Email</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Email</em>'.
	 * @see evms.Participant#getEmail()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Email();

	/**
	 * Returns the meta object for the reference list '{@link evms.Participant#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Inscriptions</em>'.
	 * @see evms.Participant#getInscriptions()
	 * @see #getParticipant()
	 * @generated
	 */
	EReference getParticipant_Inscriptions();

	/**
	 * Returns the meta object for class '{@link evms.Inscription <em>Inscription</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Inscription</em>'.
	 * @see evms.Inscription
	 * @generated
	 */
	EClass getInscription();

	/**
	 * Returns the meta object for the attribute '{@link evms.Inscription#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see evms.Inscription#getId()
	 * @see #getInscription()
	 * @generated
	 */
	EAttribute getInscription_Id();

	/**
	 * Returns the meta object for the attribute '{@link evms.Inscription#getDateInscription <em>Date Inscription</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date Inscription</em>'.
	 * @see evms.Inscription#getDateInscription()
	 * @see #getInscription()
	 * @generated
	 */
	EAttribute getInscription_DateInscription();

	/**
	 * Returns the meta object for the attribute '{@link evms.Inscription#getStatut <em>Statut</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Statut</em>'.
	 * @see evms.Inscription#getStatut()
	 * @see #getInscription()
	 * @generated
	 */
	EAttribute getInscription_Statut();

	/**
	 * Returns the meta object for the reference '{@link evms.Inscription#getEvenement <em>Evenement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Evenement</em>'.
	 * @see evms.Inscription#getEvenement()
	 * @see #getInscription()
	 * @generated
	 */
	EReference getInscription_Evenement();

	/**
	 * Returns the meta object for the reference '{@link evms.Inscription#getParticipant <em>Participant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Participant</em>'.
	 * @see evms.Inscription#getParticipant()
	 * @see #getInscription()
	 * @generated
	 */
	EReference getInscription_Participant();

	/**
	 * Returns the meta object for class '{@link evms.Lieu <em>Lieu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lieu</em>'.
	 * @see evms.Lieu
	 * @generated
	 */
	EClass getLieu();

	/**
	 * Returns the meta object for the attribute '{@link evms.Lieu#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see evms.Lieu#getId()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Id();

	/**
	 * Returns the meta object for the attribute '{@link evms.Lieu#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see evms.Lieu#getNom()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Nom();

	/**
	 * Returns the meta object for the attribute '{@link evms.Lieu#getAdresse <em>Adresse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Adresse</em>'.
	 * @see evms.Lieu#getAdresse()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Adresse();

	/**
	 * Returns the meta object for the attribute '{@link evms.Lieu#getCapacite <em>Capacite</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capacite</em>'.
	 * @see evms.Lieu#getCapacite()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Capacite();

	/**
	 * Returns the meta object for the reference list '{@link evms.Lieu#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Evenements</em>'.
	 * @see evms.Lieu#getEvenements()
	 * @see #getLieu()
	 * @generated
	 */
	EReference getLieu_Evenements();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	EvmsFactory getEvmsFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link evms.impl.SystemeEvenementsImpl <em>Systeme Evenements</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see evms.impl.SystemeEvenementsImpl
		 * @see evms.impl.EvmsPackageImpl#getSystemeEvenements()
		 * @generated
		 */
		EClass SYSTEME_EVENEMENTS = eINSTANCE.getSystemeEvenements();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SYSTEME_EVENEMENTS__NOM = eINSTANCE.getSystemeEvenements_Nom();

		/**
		 * The meta object literal for the '<em><b>Enseignants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SYSTEME_EVENEMENTS__ENSEIGNANTS = eINSTANCE.getSystemeEvenements_Enseignants();

		/**
		 * The meta object literal for the '<em><b>Lieux</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SYSTEME_EVENEMENTS__LIEUX = eINSTANCE.getSystemeEvenements_Lieux();

		/**
		 * The meta object literal for the '<em><b>Evenements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SYSTEME_EVENEMENTS__EVENEMENTS = eINSTANCE.getSystemeEvenements_Evenements();

		/**
		 * The meta object literal for the '<em><b>Participants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SYSTEME_EVENEMENTS__PARTICIPANTS = eINSTANCE.getSystemeEvenements_Participants();

		/**
		 * The meta object literal for the '<em><b>Inscriptions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SYSTEME_EVENEMENTS__INSCRIPTIONS = eINSTANCE.getSystemeEvenements_Inscriptions();

		/**
		 * The meta object literal for the '{@link evms.impl.EnseignantImpl <em>Enseignant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see evms.impl.EnseignantImpl
		 * @see evms.impl.EvmsPackageImpl#getEnseignant()
		 * @generated
		 */
		EClass ENSEIGNANT = eINSTANCE.getEnseignant();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__ID = eINSTANCE.getEnseignant_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__NOM = eINSTANCE.getEnseignant_Nom();

		/**
		 * The meta object literal for the '<em><b>Prenom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__PRENOM = eINSTANCE.getEnseignant_Prenom();

		/**
		 * The meta object literal for the '<em><b>Email</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__EMAIL = eINSTANCE.getEnseignant_Email();

		/**
		 * The meta object literal for the '<em><b>Evenements</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENSEIGNANT__EVENEMENTS = eINSTANCE.getEnseignant_Evenements();

		/**
		 * The meta object literal for the '<em><b>Telephone</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__TELEPHONE = eINSTANCE.getEnseignant_Telephone();

		/**
		 * The meta object literal for the '{@link evms.impl.EvenementImpl <em>Evenement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see evms.impl.EvenementImpl
		 * @see evms.impl.EvmsPackageImpl#getEvenement()
		 * @generated
		 */
		EClass EVENEMENT = eINSTANCE.getEvenement();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__ID = eINSTANCE.getEvenement_Id();

		/**
		 * The meta object literal for the '<em><b>Titre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__TITRE = eINSTANCE.getEvenement_Titre();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__DESCRIPTION = eINSTANCE.getEvenement_Description();

		/**
		 * The meta object literal for the '<em><b>Date Debut</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__DATE_DEBUT = eINSTANCE.getEvenement_DateDebut();

		/**
		 * The meta object literal for the '<em><b>Date Fin</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__DATE_FIN = eINSTANCE.getEvenement_DateFin();

		/**
		 * The meta object literal for the '<em><b>Enseignant</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENEMENT__ENSEIGNANT = eINSTANCE.getEvenement_Enseignant();

		/**
		 * The meta object literal for the '<em><b>Inscriptions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENEMENT__INSCRIPTIONS = eINSTANCE.getEvenement_Inscriptions();

		/**
		 * The meta object literal for the '<em><b>Lieu</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENEMENT__LIEU = eINSTANCE.getEvenement_Lieu();

		/**
		 * The meta object literal for the '{@link evms.impl.ParticipantImpl <em>Participant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see evms.impl.ParticipantImpl
		 * @see evms.impl.EvmsPackageImpl#getParticipant()
		 * @generated
		 */
		EClass PARTICIPANT = eINSTANCE.getParticipant();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__ID = eINSTANCE.getParticipant_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__NOM = eINSTANCE.getParticipant_Nom();

		/**
		 * The meta object literal for the '<em><b>Prenom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__PRENOM = eINSTANCE.getParticipant_Prenom();

		/**
		 * The meta object literal for the '<em><b>Email</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__EMAIL = eINSTANCE.getParticipant_Email();

		/**
		 * The meta object literal for the '<em><b>Inscriptions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PARTICIPANT__INSCRIPTIONS = eINSTANCE.getParticipant_Inscriptions();

		/**
		 * The meta object literal for the '{@link evms.impl.InscriptionImpl <em>Inscription</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see evms.impl.InscriptionImpl
		 * @see evms.impl.EvmsPackageImpl#getInscription()
		 * @generated
		 */
		EClass INSCRIPTION = eINSTANCE.getInscription();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INSCRIPTION__ID = eINSTANCE.getInscription_Id();

		/**
		 * The meta object literal for the '<em><b>Date Inscription</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INSCRIPTION__DATE_INSCRIPTION = eINSTANCE.getInscription_DateInscription();

		/**
		 * The meta object literal for the '<em><b>Statut</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INSCRIPTION__STATUT = eINSTANCE.getInscription_Statut();

		/**
		 * The meta object literal for the '<em><b>Evenement</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INSCRIPTION__EVENEMENT = eINSTANCE.getInscription_Evenement();

		/**
		 * The meta object literal for the '<em><b>Participant</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INSCRIPTION__PARTICIPANT = eINSTANCE.getInscription_Participant();

		/**
		 * The meta object literal for the '{@link evms.impl.LieuImpl <em>Lieu</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see evms.impl.LieuImpl
		 * @see evms.impl.EvmsPackageImpl#getLieu()
		 * @generated
		 */
		EClass LIEU = eINSTANCE.getLieu();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__ID = eINSTANCE.getLieu_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__NOM = eINSTANCE.getLieu_Nom();

		/**
		 * The meta object literal for the '<em><b>Adresse</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__ADRESSE = eINSTANCE.getLieu_Adresse();

		/**
		 * The meta object literal for the '<em><b>Capacite</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__CAPACITE = eINSTANCE.getLieu_Capacite();

		/**
		 * The meta object literal for the '<em><b>Evenements</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LIEU__EVENEMENTS = eINSTANCE.getLieu_Evenements();

	}

} //EvmsPackage
