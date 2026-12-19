/**
 */
package evms.impl;

import evms.Enseignant;
import evms.Evenement;
import evms.EvmsPackage;
import evms.Inscription;
import evms.Lieu;
import evms.Participant;
import evms.SystemeEvenements;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Systeme Evenements</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link evms.impl.SystemeEvenementsImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link evms.impl.SystemeEvenementsImpl#getEnseignants <em>Enseignants</em>}</li>
 *   <li>{@link evms.impl.SystemeEvenementsImpl#getLieux <em>Lieux</em>}</li>
 *   <li>{@link evms.impl.SystemeEvenementsImpl#getEvenements <em>Evenements</em>}</li>
 *   <li>{@link evms.impl.SystemeEvenementsImpl#getParticipants <em>Participants</em>}</li>
 *   <li>{@link evms.impl.SystemeEvenementsImpl#getInscriptions <em>Inscriptions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SystemeEvenementsImpl extends MinimalEObjectImpl.Container implements SystemeEvenements {
	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The cached value of the '{@link #getEnseignants() <em>Enseignants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnseignants()
	 * @generated
	 * @ordered
	 */
	protected EList<Enseignant> enseignants;

	/**
	 * The cached value of the '{@link #getLieux() <em>Lieux</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLieux()
	 * @generated
	 * @ordered
	 */
	protected EList<Lieu> lieux;

	/**
	 * The cached value of the '{@link #getEvenements() <em>Evenements</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEvenements()
	 * @generated
	 * @ordered
	 */
	protected EList<Evenement> evenements;

	/**
	 * The cached value of the '{@link #getParticipants() <em>Participants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParticipants()
	 * @generated
	 * @ordered
	 */
	protected EList<Participant> participants;

	/**
	 * The cached value of the '{@link #getInscriptions() <em>Inscriptions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInscriptions()
	 * @generated
	 * @ordered
	 */
	protected EList<Inscription> inscriptions;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SystemeEvenementsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EvmsPackage.Literals.SYSTEME_EVENEMENTS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.SYSTEME_EVENEMENTS__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Enseignant> getEnseignants() {
		if (enseignants == null) {
			enseignants = new EObjectContainmentEList<Enseignant>(Enseignant.class, this, EvmsPackage.SYSTEME_EVENEMENTS__ENSEIGNANTS);
		}
		return enseignants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Lieu> getLieux() {
		if (lieux == null) {
			lieux = new EObjectContainmentEList<Lieu>(Lieu.class, this, EvmsPackage.SYSTEME_EVENEMENTS__LIEUX);
		}
		return lieux;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Evenement> getEvenements() {
		if (evenements == null) {
			evenements = new EObjectContainmentEList<Evenement>(Evenement.class, this, EvmsPackage.SYSTEME_EVENEMENTS__EVENEMENTS);
		}
		return evenements;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Participant> getParticipants() {
		if (participants == null) {
			participants = new EObjectContainmentEList<Participant>(Participant.class, this, EvmsPackage.SYSTEME_EVENEMENTS__PARTICIPANTS);
		}
		return participants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Inscription> getInscriptions() {
		if (inscriptions == null) {
			inscriptions = new EObjectContainmentEList<Inscription>(Inscription.class, this, EvmsPackage.SYSTEME_EVENEMENTS__INSCRIPTIONS);
		}
		return inscriptions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EvmsPackage.SYSTEME_EVENEMENTS__ENSEIGNANTS:
				return ((InternalEList<?>)getEnseignants()).basicRemove(otherEnd, msgs);
			case EvmsPackage.SYSTEME_EVENEMENTS__LIEUX:
				return ((InternalEList<?>)getLieux()).basicRemove(otherEnd, msgs);
			case EvmsPackage.SYSTEME_EVENEMENTS__EVENEMENTS:
				return ((InternalEList<?>)getEvenements()).basicRemove(otherEnd, msgs);
			case EvmsPackage.SYSTEME_EVENEMENTS__PARTICIPANTS:
				return ((InternalEList<?>)getParticipants()).basicRemove(otherEnd, msgs);
			case EvmsPackage.SYSTEME_EVENEMENTS__INSCRIPTIONS:
				return ((InternalEList<?>)getInscriptions()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case EvmsPackage.SYSTEME_EVENEMENTS__NOM:
				return getNom();
			case EvmsPackage.SYSTEME_EVENEMENTS__ENSEIGNANTS:
				return getEnseignants();
			case EvmsPackage.SYSTEME_EVENEMENTS__LIEUX:
				return getLieux();
			case EvmsPackage.SYSTEME_EVENEMENTS__EVENEMENTS:
				return getEvenements();
			case EvmsPackage.SYSTEME_EVENEMENTS__PARTICIPANTS:
				return getParticipants();
			case EvmsPackage.SYSTEME_EVENEMENTS__INSCRIPTIONS:
				return getInscriptions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case EvmsPackage.SYSTEME_EVENEMENTS__NOM:
				setNom((String)newValue);
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__ENSEIGNANTS:
				getEnseignants().clear();
				getEnseignants().addAll((Collection<? extends Enseignant>)newValue);
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__LIEUX:
				getLieux().clear();
				getLieux().addAll((Collection<? extends Lieu>)newValue);
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__EVENEMENTS:
				getEvenements().clear();
				getEvenements().addAll((Collection<? extends Evenement>)newValue);
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__PARTICIPANTS:
				getParticipants().clear();
				getParticipants().addAll((Collection<? extends Participant>)newValue);
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__INSCRIPTIONS:
				getInscriptions().clear();
				getInscriptions().addAll((Collection<? extends Inscription>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case EvmsPackage.SYSTEME_EVENEMENTS__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__ENSEIGNANTS:
				getEnseignants().clear();
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__LIEUX:
				getLieux().clear();
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__EVENEMENTS:
				getEvenements().clear();
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__PARTICIPANTS:
				getParticipants().clear();
				return;
			case EvmsPackage.SYSTEME_EVENEMENTS__INSCRIPTIONS:
				getInscriptions().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case EvmsPackage.SYSTEME_EVENEMENTS__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case EvmsPackage.SYSTEME_EVENEMENTS__ENSEIGNANTS:
				return enseignants != null && !enseignants.isEmpty();
			case EvmsPackage.SYSTEME_EVENEMENTS__LIEUX:
				return lieux != null && !lieux.isEmpty();
			case EvmsPackage.SYSTEME_EVENEMENTS__EVENEMENTS:
				return evenements != null && !evenements.isEmpty();
			case EvmsPackage.SYSTEME_EVENEMENTS__PARTICIPANTS:
				return participants != null && !participants.isEmpty();
			case EvmsPackage.SYSTEME_EVENEMENTS__INSCRIPTIONS:
				return inscriptions != null && !inscriptions.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (nom: ");
		result.append(nom);
		result.append(')');
		return result.toString();
	}

} //SystemeEvenementsImpl
