package evms.dsl.resource;

import java.util.Iterator;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.xtext.linking.lazy.LazyLinkingResource;
import org.eclipse.xtext.util.CancelIndicator;

/**
 * Le metamodele EVMS utilise des references bidirectionnelles (eOpposite), par exemple
 * Evenement.enseignant / Enseignant.evenements. Le linking paresseux d'Xtext ne remplit
 * que le cote ecrit dans le texte (Evenement.enseignant) : apres resolution des references,
 * on complete ici le cote oppose (Enseignant.evenements, Lieu.evenements,
 * Evenement.inscriptions, Participant.inscriptions).
 */
public class EvmsDslResource extends LazyLinkingResource {

	@Override
	public void resolveLazyCrossReferences(CancelIndicator monitor) {
		super.resolveLazyCrossReferences(monitor);
		completerOpposites();
	}

	@SuppressWarnings("unchecked")
	public void completerOpposites() {
		for (Iterator<EObject> it = getAllContents(); it.hasNext();) {
			EObject objet = it.next();
			for (EReference ref : objet.eClass().getEAllReferences()) {
				EReference opposite = ref.getEOpposite();
				if (ref.isContainment() || ref.isMany() || opposite == null || !opposite.isMany()) {
					continue;
				}
				Object cible = objet.eGet(ref, true);
				if (cible instanceof EObject && !((EObject) cible).eIsProxy()) {
					InternalEList<EObject> liste = (InternalEList<EObject>) ((EObject) cible).eGet(opposite);
					if (!liste.basicContains(objet)) {
						liste.basicAdd(objet, null);
					}
				}
			}
		}
	}
}
