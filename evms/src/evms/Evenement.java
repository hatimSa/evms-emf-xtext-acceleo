/**
 */
package evms;

import java.util.Date;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Evenement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link evms.Evenement#getId <em>Id</em>}</li>
 *   <li>{@link evms.Evenement#getTitre <em>Titre</em>}</li>
 *   <li>{@link evms.Evenement#getDescription <em>Description</em>}</li>
 *   <li>{@link evms.Evenement#getDateDebut <em>Date Debut</em>}</li>
 *   <li>{@link evms.Evenement#getDateFin <em>Date Fin</em>}</li>
 *   <li>{@link evms.Evenement#getEnseignant <em>Enseignant</em>}</li>
 *   <li>{@link evms.Evenement#getInscriptions <em>Inscriptions</em>}</li>
 *   <li>{@link evms.Evenement#getLieu <em>Lieu</em>}</li>
 * </ul>
 *
 * @see evms.EvmsPackage#getEvenement()
 * @model
 * @generated
 */
public interface Evenement extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see evms.EvmsPackage#getEvenement_Id()
	 * @model id="true"
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link evms.Evenement#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Titre</em>' attribute.
	 * @see #setTitre(String)
	 * @see evms.EvmsPackage#getEvenement_Titre()
	 * @model
	 * @generated
	 */
	String getTitre();

	/**
	 * Sets the value of the '{@link evms.Evenement#getTitre <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Titre</em>' attribute.
	 * @see #getTitre()
	 * @generated
	 */
	void setTitre(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see evms.EvmsPackage#getEvenement_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link evms.Evenement#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Date Debut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Date Debut</em>' attribute.
	 * @see #setDateDebut(Date)
	 * @see evms.EvmsPackage#getEvenement_DateDebut()
	 * @model
	 * @generated
	 */
	Date getDateDebut();

	/**
	 * Sets the value of the '{@link evms.Evenement#getDateDebut <em>Date Debut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Date Debut</em>' attribute.
	 * @see #getDateDebut()
	 * @generated
	 */
	void setDateDebut(Date value);

	/**
	 * Returns the value of the '<em><b>Date Fin</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Date Fin</em>' attribute.
	 * @see #setDateFin(Date)
	 * @see evms.EvmsPackage#getEvenement_DateFin()
	 * @model
	 * @generated
	 */
	Date getDateFin();

	/**
	 * Sets the value of the '{@link evms.Evenement#getDateFin <em>Date Fin</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Date Fin</em>' attribute.
	 * @see #getDateFin()
	 * @generated
	 */
	void setDateFin(Date value);

	/**
	 * Returns the value of the '<em><b>Enseignant</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link evms.Enseignant#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Enseignant</em>' reference.
	 * @see #setEnseignant(Enseignant)
	 * @see evms.EvmsPackage#getEvenement_Enseignant()
	 * @see evms.Enseignant#getEvenements
	 * @model opposite="evenements" required="true"
	 * @generated
	 */
	Enseignant getEnseignant();

	/**
	 * Sets the value of the '{@link evms.Evenement#getEnseignant <em>Enseignant</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Enseignant</em>' reference.
	 * @see #getEnseignant()
	 * @generated
	 */
	void setEnseignant(Enseignant value);

	/**
	 * Returns the value of the '<em><b>Inscriptions</b></em>' reference list.
	 * The list contents are of type {@link evms.Inscription}.
	 * It is bidirectional and its opposite is '{@link evms.Inscription#getEvenement <em>Evenement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inscriptions</em>' reference list.
	 * @see evms.EvmsPackage#getEvenement_Inscriptions()
	 * @see evms.Inscription#getEvenement
	 * @model opposite="evenement"
	 * @generated
	 */
	EList<Inscription> getInscriptions();

	/**
	 * Returns the value of the '<em><b>Lieu</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link evms.Lieu#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lieu</em>' reference.
	 * @see #setLieu(Lieu)
	 * @see evms.EvmsPackage#getEvenement_Lieu()
	 * @see evms.Lieu#getEvenements
	 * @model opposite="evenements" required="true"
	 * @generated
	 */
	Lieu getLieu();

	/**
	 * Sets the value of the '{@link evms.Evenement#getLieu <em>Lieu</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lieu</em>' reference.
	 * @see #getLieu()
	 * @generated
	 */
	void setLieu(Lieu value);

} // Evenement
