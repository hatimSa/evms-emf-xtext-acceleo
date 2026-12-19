/**
 */
package evms.impl;

import evms.Enseignant;
import evms.Evenement;
import evms.EvmsPackage;
import evms.Inscription;
import evms.Lieu;

import java.util.Collection;
import java.util.Date;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectWithInverseResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Evenement</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link evms.impl.EvenementImpl#getId <em>Id</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getTitre <em>Titre</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getDateDebut <em>Date Debut</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getDateFin <em>Date Fin</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getEnseignant <em>Enseignant</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getInscriptions <em>Inscriptions</em>}</li>
 *   <li>{@link evms.impl.EvenementImpl#getLieu <em>Lieu</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EvenementImpl extends MinimalEObjectImpl.Container implements Evenement {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final int ID_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected int id = ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected static final String TITRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected String titre = TITRE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected static final String DESCRIPTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected String description = DESCRIPTION_EDEFAULT;

	/**
	 * The default value of the '{@link #getDateDebut() <em>Date Debut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDateDebut()
	 * @generated
	 * @ordered
	 */
	protected static final Date DATE_DEBUT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDateDebut() <em>Date Debut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDateDebut()
	 * @generated
	 * @ordered
	 */
	protected Date dateDebut = DATE_DEBUT_EDEFAULT;

	/**
	 * The default value of the '{@link #getDateFin() <em>Date Fin</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDateFin()
	 * @generated
	 * @ordered
	 */
	protected static final Date DATE_FIN_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDateFin() <em>Date Fin</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDateFin()
	 * @generated
	 * @ordered
	 */
	protected Date dateFin = DATE_FIN_EDEFAULT;

	/**
	 * The cached value of the '{@link #getEnseignant() <em>Enseignant</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnseignant()
	 * @generated
	 * @ordered
	 */
	protected Enseignant enseignant;

	/**
	 * The cached value of the '{@link #getInscriptions() <em>Inscriptions</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInscriptions()
	 * @generated
	 * @ordered
	 */
	protected EList<Inscription> inscriptions;

	/**
	 * The cached value of the '{@link #getLieu() <em>Lieu</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLieu()
	 * @generated
	 * @ordered
	 */
	protected Lieu lieu;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvenementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EvmsPackage.Literals.EVENEMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(int newId) {
		int oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTitre() {
		return titre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTitre(String newTitre) {
		String oldTitre = titre;
		titre = newTitre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__TITRE, oldTitre, titre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDescription() {
		return description;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDescription(String newDescription) {
		String oldDescription = description;
		description = newDescription;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Date getDateDebut() {
		return dateDebut;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDateDebut(Date newDateDebut) {
		Date oldDateDebut = dateDebut;
		dateDebut = newDateDebut;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__DATE_DEBUT, oldDateDebut, dateDebut));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Date getDateFin() {
		return dateFin;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDateFin(Date newDateFin) {
		Date oldDateFin = dateFin;
		dateFin = newDateFin;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__DATE_FIN, oldDateFin, dateFin));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Enseignant getEnseignant() {
		if (enseignant != null && enseignant.eIsProxy()) {
			InternalEObject oldEnseignant = (InternalEObject)enseignant;
			enseignant = (Enseignant)eResolveProxy(oldEnseignant);
			if (enseignant != oldEnseignant) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, EvmsPackage.EVENEMENT__ENSEIGNANT, oldEnseignant, enseignant));
			}
		}
		return enseignant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Enseignant basicGetEnseignant() {
		return enseignant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetEnseignant(Enseignant newEnseignant, NotificationChain msgs) {
		Enseignant oldEnseignant = enseignant;
		enseignant = newEnseignant;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__ENSEIGNANT, oldEnseignant, newEnseignant);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEnseignant(Enseignant newEnseignant) {
		if (newEnseignant != enseignant) {
			NotificationChain msgs = null;
			if (enseignant != null)
				msgs = ((InternalEObject)enseignant).eInverseRemove(this, EvmsPackage.ENSEIGNANT__EVENEMENTS, Enseignant.class, msgs);
			if (newEnseignant != null)
				msgs = ((InternalEObject)newEnseignant).eInverseAdd(this, EvmsPackage.ENSEIGNANT__EVENEMENTS, Enseignant.class, msgs);
			msgs = basicSetEnseignant(newEnseignant, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__ENSEIGNANT, newEnseignant, newEnseignant));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Inscription> getInscriptions() {
		if (inscriptions == null) {
			inscriptions = new EObjectWithInverseResolvingEList<Inscription>(Inscription.class, this, EvmsPackage.EVENEMENT__INSCRIPTIONS, EvmsPackage.INSCRIPTION__EVENEMENT);
		}
		return inscriptions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Lieu getLieu() {
		if (lieu != null && lieu.eIsProxy()) {
			InternalEObject oldLieu = (InternalEObject)lieu;
			lieu = (Lieu)eResolveProxy(oldLieu);
			if (lieu != oldLieu) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, EvmsPackage.EVENEMENT__LIEU, oldLieu, lieu));
			}
		}
		return lieu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Lieu basicGetLieu() {
		return lieu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetLieu(Lieu newLieu, NotificationChain msgs) {
		Lieu oldLieu = lieu;
		lieu = newLieu;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__LIEU, oldLieu, newLieu);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLieu(Lieu newLieu) {
		if (newLieu != lieu) {
			NotificationChain msgs = null;
			if (lieu != null)
				msgs = ((InternalEObject)lieu).eInverseRemove(this, EvmsPackage.LIEU__EVENEMENTS, Lieu.class, msgs);
			if (newLieu != null)
				msgs = ((InternalEObject)newLieu).eInverseAdd(this, EvmsPackage.LIEU__EVENEMENTS, Lieu.class, msgs);
			msgs = basicSetLieu(newLieu, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EvmsPackage.EVENEMENT__LIEU, newLieu, newLieu));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EvmsPackage.EVENEMENT__ENSEIGNANT:
				if (enseignant != null)
					msgs = ((InternalEObject)enseignant).eInverseRemove(this, EvmsPackage.ENSEIGNANT__EVENEMENTS, Enseignant.class, msgs);
				return basicSetEnseignant((Enseignant)otherEnd, msgs);
			case EvmsPackage.EVENEMENT__INSCRIPTIONS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getInscriptions()).basicAdd(otherEnd, msgs);
			case EvmsPackage.EVENEMENT__LIEU:
				if (lieu != null)
					msgs = ((InternalEObject)lieu).eInverseRemove(this, EvmsPackage.LIEU__EVENEMENTS, Lieu.class, msgs);
				return basicSetLieu((Lieu)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EvmsPackage.EVENEMENT__ENSEIGNANT:
				return basicSetEnseignant(null, msgs);
			case EvmsPackage.EVENEMENT__INSCRIPTIONS:
				return ((InternalEList<?>)getInscriptions()).basicRemove(otherEnd, msgs);
			case EvmsPackage.EVENEMENT__LIEU:
				return basicSetLieu(null, msgs);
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
			case EvmsPackage.EVENEMENT__ID:
				return getId();
			case EvmsPackage.EVENEMENT__TITRE:
				return getTitre();
			case EvmsPackage.EVENEMENT__DESCRIPTION:
				return getDescription();
			case EvmsPackage.EVENEMENT__DATE_DEBUT:
				return getDateDebut();
			case EvmsPackage.EVENEMENT__DATE_FIN:
				return getDateFin();
			case EvmsPackage.EVENEMENT__ENSEIGNANT:
				if (resolve) return getEnseignant();
				return basicGetEnseignant();
			case EvmsPackage.EVENEMENT__INSCRIPTIONS:
				return getInscriptions();
			case EvmsPackage.EVENEMENT__LIEU:
				if (resolve) return getLieu();
				return basicGetLieu();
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
			case EvmsPackage.EVENEMENT__ID:
				setId((Integer)newValue);
				return;
			case EvmsPackage.EVENEMENT__TITRE:
				setTitre((String)newValue);
				return;
			case EvmsPackage.EVENEMENT__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case EvmsPackage.EVENEMENT__DATE_DEBUT:
				setDateDebut((Date)newValue);
				return;
			case EvmsPackage.EVENEMENT__DATE_FIN:
				setDateFin((Date)newValue);
				return;
			case EvmsPackage.EVENEMENT__ENSEIGNANT:
				setEnseignant((Enseignant)newValue);
				return;
			case EvmsPackage.EVENEMENT__INSCRIPTIONS:
				getInscriptions().clear();
				getInscriptions().addAll((Collection<? extends Inscription>)newValue);
				return;
			case EvmsPackage.EVENEMENT__LIEU:
				setLieu((Lieu)newValue);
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
			case EvmsPackage.EVENEMENT__ID:
				setId(ID_EDEFAULT);
				return;
			case EvmsPackage.EVENEMENT__TITRE:
				setTitre(TITRE_EDEFAULT);
				return;
			case EvmsPackage.EVENEMENT__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case EvmsPackage.EVENEMENT__DATE_DEBUT:
				setDateDebut(DATE_DEBUT_EDEFAULT);
				return;
			case EvmsPackage.EVENEMENT__DATE_FIN:
				setDateFin(DATE_FIN_EDEFAULT);
				return;
			case EvmsPackage.EVENEMENT__ENSEIGNANT:
				setEnseignant((Enseignant)null);
				return;
			case EvmsPackage.EVENEMENT__INSCRIPTIONS:
				getInscriptions().clear();
				return;
			case EvmsPackage.EVENEMENT__LIEU:
				setLieu((Lieu)null);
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
			case EvmsPackage.EVENEMENT__ID:
				return id != ID_EDEFAULT;
			case EvmsPackage.EVENEMENT__TITRE:
				return TITRE_EDEFAULT == null ? titre != null : !TITRE_EDEFAULT.equals(titre);
			case EvmsPackage.EVENEMENT__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case EvmsPackage.EVENEMENT__DATE_DEBUT:
				return DATE_DEBUT_EDEFAULT == null ? dateDebut != null : !DATE_DEBUT_EDEFAULT.equals(dateDebut);
			case EvmsPackage.EVENEMENT__DATE_FIN:
				return DATE_FIN_EDEFAULT == null ? dateFin != null : !DATE_FIN_EDEFAULT.equals(dateFin);
			case EvmsPackage.EVENEMENT__ENSEIGNANT:
				return enseignant != null;
			case EvmsPackage.EVENEMENT__INSCRIPTIONS:
				return inscriptions != null && !inscriptions.isEmpty();
			case EvmsPackage.EVENEMENT__LIEU:
				return lieu != null;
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
		result.append(" (id: ");
		result.append(id);
		result.append(", titre: ");
		result.append(titre);
		result.append(", description: ");
		result.append(description);
		result.append(", dateDebut: ");
		result.append(dateDebut);
		result.append(", dateFin: ");
		result.append(dateFin);
		result.append(')');
		return result.toString();
	}

} //EvenementImpl
