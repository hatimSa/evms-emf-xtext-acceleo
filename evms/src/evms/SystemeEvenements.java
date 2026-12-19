/**
 */
package evms;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Systeme Evenements</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link evms.SystemeEvenements#getNom <em>Nom</em>}</li>
 *   <li>{@link evms.SystemeEvenements#getEnseignants <em>Enseignants</em>}</li>
 *   <li>{@link evms.SystemeEvenements#getLieux <em>Lieux</em>}</li>
 *   <li>{@link evms.SystemeEvenements#getEvenements <em>Evenements</em>}</li>
 *   <li>{@link evms.SystemeEvenements#getParticipants <em>Participants</em>}</li>
 *   <li>{@link evms.SystemeEvenements#getInscriptions <em>Inscriptions</em>}</li>
 * </ul>
 *
 * @see evms.EvmsPackage#getSystemeEvenements()
 * @model
 * @generated
 */
public interface SystemeEvenements extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see evms.EvmsPackage#getSystemeEvenements_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link evms.SystemeEvenements#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Enseignants</b></em>' containment reference list.
	 * The list contents are of type {@link evms.Enseignant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Enseignants</em>' containment reference list.
	 * @see evms.EvmsPackage#getSystemeEvenements_Enseignants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Enseignant> getEnseignants();

	/**
	 * Returns the value of the '<em><b>Lieux</b></em>' containment reference list.
	 * The list contents are of type {@link evms.Lieu}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lieux</em>' containment reference list.
	 * @see evms.EvmsPackage#getSystemeEvenements_Lieux()
	 * @model containment="true"
	 * @generated
	 */
	EList<Lieu> getLieux();

	/**
	 * Returns the value of the '<em><b>Evenements</b></em>' containment reference list.
	 * The list contents are of type {@link evms.Evenement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evenements</em>' containment reference list.
	 * @see evms.EvmsPackage#getSystemeEvenements_Evenements()
	 * @model containment="true"
	 * @generated
	 */
	EList<Evenement> getEvenements();

	/**
	 * Returns the value of the '<em><b>Participants</b></em>' containment reference list.
	 * The list contents are of type {@link evms.Participant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Participants</em>' containment reference list.
	 * @see evms.EvmsPackage#getSystemeEvenements_Participants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Participant> getParticipants();

	/**
	 * Returns the value of the '<em><b>Inscriptions</b></em>' containment reference list.
	 * The list contents are of type {@link evms.Inscription}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inscriptions</em>' containment reference list.
	 * @see evms.EvmsPackage#getSystemeEvenements_Inscriptions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Inscription> getInscriptions();

} // SystemeEvenements
