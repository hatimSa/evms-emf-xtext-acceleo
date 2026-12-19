/**
 */
package evms;

import java.util.Date;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Inscription</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link evms.Inscription#getId <em>Id</em>}</li>
 *   <li>{@link evms.Inscription#getDateInscription <em>Date Inscription</em>}</li>
 *   <li>{@link evms.Inscription#getStatut <em>Statut</em>}</li>
 *   <li>{@link evms.Inscription#getEvenement <em>Evenement</em>}</li>
 *   <li>{@link evms.Inscription#getParticipant <em>Participant</em>}</li>
 * </ul>
 *
 * @see evms.EvmsPackage#getInscription()
 * @model
 * @generated
 */
public interface Inscription extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see evms.EvmsPackage#getInscription_Id()
	 * @model id="true"
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link evms.Inscription#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>Date Inscription</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Date Inscription</em>' attribute.
	 * @see #setDateInscription(Date)
	 * @see evms.EvmsPackage#getInscription_DateInscription()
	 * @model
	 * @generated
	 */
	Date getDateInscription();

	/**
	 * Sets the value of the '{@link evms.Inscription#getDateInscription <em>Date Inscription</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Date Inscription</em>' attribute.
	 * @see #getDateInscription()
	 * @generated
	 */
	void setDateInscription(Date value);

	/**
	 * Returns the value of the '<em><b>Statut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Statut</em>' attribute.
	 * @see #setStatut(String)
	 * @see evms.EvmsPackage#getInscription_Statut()
	 * @model
	 * @generated
	 */
	String getStatut();

	/**
	 * Sets the value of the '{@link evms.Inscription#getStatut <em>Statut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Statut</em>' attribute.
	 * @see #getStatut()
	 * @generated
	 */
	void setStatut(String value);

	/**
	 * Returns the value of the '<em><b>Evenement</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link evms.Evenement#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evenement</em>' reference.
	 * @see #setEvenement(Evenement)
	 * @see evms.EvmsPackage#getInscription_Evenement()
	 * @see evms.Evenement#getInscriptions
	 * @model opposite="inscriptions" required="true"
	 * @generated
	 */
	Evenement getEvenement();

	/**
	 * Sets the value of the '{@link evms.Inscription#getEvenement <em>Evenement</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Evenement</em>' reference.
	 * @see #getEvenement()
	 * @generated
	 */
	void setEvenement(Evenement value);

	/**
	 * Returns the value of the '<em><b>Participant</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link evms.Participant#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Participant</em>' reference.
	 * @see #setParticipant(Participant)
	 * @see evms.EvmsPackage#getInscription_Participant()
	 * @see evms.Participant#getInscriptions
	 * @model opposite="inscriptions" required="true"
	 * @generated
	 */
	Participant getParticipant();

	/**
	 * Sets the value of the '{@link evms.Inscription#getParticipant <em>Participant</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Participant</em>' reference.
	 * @see #getParticipant()
	 * @generated
	 */
	void setParticipant(Participant value);

} // Inscription
