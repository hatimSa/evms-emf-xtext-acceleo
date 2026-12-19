package evms.dsl.scoping;

import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

/**
 * Les classes EVMS n'ont pas d'attribut "name" : on les nomme par leur id
 * pour pouvoir ecrire "enseignant 1", "lieu 101", etc. dans le DSL.
 */
public class EvmsDslQualifiedNameProvider extends IQualifiedNameProvider.AbstractImpl {

	@Override
	public QualifiedName getFullyQualifiedName(EObject obj) {
		EStructuralFeature id = obj.eClass().getEStructuralFeature("id");
		if (id == null) {
			return null;
		}
		Object valeur = obj.eGet(id);
		return valeur == null ? null : QualifiedName.create(String.valueOf(valeur));
	}
}
