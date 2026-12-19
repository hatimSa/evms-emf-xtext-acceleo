/**
 */
package evms.tests;

import evms.EvmsFactory;
import evms.SystemeEvenements;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Systeme Evenements</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class SystemeEvenementsTest extends TestCase {

	/**
	 * The fixture for this Systeme Evenements test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SystemeEvenements fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(SystemeEvenementsTest.class);
	}

	/**
	 * Constructs a new Systeme Evenements test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SystemeEvenementsTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Systeme Evenements test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(SystemeEvenements fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Systeme Evenements test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SystemeEvenements getFixture() {
		return fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(EvmsFactory.eINSTANCE.createSystemeEvenements());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#tearDown()
	 * @generated
	 */
	@Override
	protected void tearDown() throws Exception {
		setFixture(null);
	}

} //SystemeEvenementsTest
