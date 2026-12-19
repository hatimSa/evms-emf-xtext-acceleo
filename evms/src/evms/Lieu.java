/**
 */
package evms;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Lieu</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link evms.Lieu#getId <em>Id</em>}</li>
 *   <li>{@link evms.Lieu#getNom <em>Nom</em>}</li>
 *   <li>{@link evms.Lieu#getAdresse <em>Adresse</em>}</li>
 *   <li>{@link evms.Lieu#getCapacite <em>Capacite</em>}</li>
 *   <li>{@link evms.Lieu#getEvenements <em>Evenements</em>}</li>
 * </ul>
 *
 * @see evms.EvmsPackage#getLieu()
 * @model
 * @generated
 */
public interface Lieu extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see evms.EvmsPackage#getLieu_Id()
	 * @model id="true"
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link evms.Lieu#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see evms.EvmsPackage#getLieu_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link evms.Lieu#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Adresse</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Adresse</em>' attribute.
	 * @see #setAdresse(String)
	 * @see evms.EvmsPackage#getLieu_Adresse()
	 * @model
	 * @generated
	 */
	String getAdresse();

	/**
	 * Sets the value of the '{@link evms.Lieu#getAdresse <em>Adresse</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Adresse</em>' attribute.
	 * @see #getAdresse()
	 * @generated
	 */
	void setAdresse(String value);

	/**
	 * Returns the value of the '<em><b>Capacite</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Capacite</em>' attribute.
	 * @see #setCapacite(int)
	 * @see evms.EvmsPackage#getLieu_Capacite()
	 * @model
	 * @generated
	 */
	int getCapacite();

	/**
	 * Sets the value of the '{@link evms.Lieu#getCapacite <em>Capacite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Capacite</em>' attribute.
	 * @see #getCapacite()
	 * @generated
	 */
	void setCapacite(int value);

	/**
	 * Returns the value of the '<em><b>Evenements</b></em>' reference list.
	 * The list contents are of type {@link evms.Evenement}.
	 * It is bidirectional and its opposite is '{@link evms.Evenement#getLieu <em>Lieu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evenements</em>' reference list.
	 * @see evms.EvmsPackage#getLieu_Evenements()
	 * @see evms.Evenement#getLieu
	 * @model opposite="lieu"
	 * @generated
	 */
	EList<Evenement> getEvenements();

} // Lieu
