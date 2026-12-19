package evms.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;

import org.eclipse.emf.ecore.EObject;

/**
 * Onglet generique : un tableau d'objets du modele avec les boutons Ajouter / Modifier / Supprimer.
 */
public class PanneauListe<T extends EObject> extends JPanel {

	private static final long serialVersionUID = 1L;

	/** Ouvre le formulaire d'edition ; retourne true si l'utilisateur a valide. */
	public interface Editeur<T> {
		boolean editer(T objet, boolean nouveau);
	}

	private final ModeleEvms modele;
	private final Supplier<List<T>> source;
	private final String[] colonnes;
	private final Function<T, Object[]> ligne;
	private final Supplier<T> createur;
	private final Editeur<T> editeur;
	private final Runnable apresChangement;
	private final Modele tableModel;
	private final JTable table;

	public PanneauListe(ModeleEvms modele, Supplier<List<T>> source, String[] colonnes, Function<T, Object[]> ligne,
			Supplier<T> createur, Editeur<T> editeur, Runnable apresChangement) {
		super(new BorderLayout(5, 5));
		this.modele = modele;
		this.source = source;
		this.colonnes = colonnes;
		this.ligne = ligne;
		this.createur = createur;
		this.editeur = editeur;
		this.apresChangement = apresChangement;
		this.tableModel = new Modele();
		this.table = new JTable(tableModel);

		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setAutoCreateRowSorter(true);
		table.setFillsViewportHeight(true);
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					modifier();
				}
			}
		});
		add(new JScrollPane(table), BorderLayout.CENTER);

		JPanel boutons = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JButton ajouter = new JButton("Ajouter");
		JButton modifier = new JButton("Modifier");
		JButton supprimer = new JButton("Supprimer");
		ajouter.addActionListener(e -> ajouter());
		modifier.addActionListener(e -> modifier());
		supprimer.addActionListener(e -> supprimer());
		boutons.add(ajouter);
		boutons.add(modifier);
		boutons.add(supprimer);
		add(boutons, BorderLayout.SOUTH);
	}

	public void rafraichir() {
		tableModel.fireTableDataChanged();
	}

	private T selection() {
		int vue = table.getSelectedRow();
		if (vue < 0) {
			JOptionPane.showMessageDialog(this, "Selectionnez d'abord une ligne.");
			return null;
		}
		return source.get().get(table.convertRowIndexToModel(vue));
	}

	private void ajouter() {
		boolean dejaModifie = modele.isModifie();
		T objet = createur.get();
		if (editeur.editer(objet, true)) {
			modele.marquerModifie();
		} else {
			// formulaire annule : on retire l'objet cree et le fichier redevient "non modifie"
			org.eclipse.emf.ecore.util.EcoreUtil.delete(objet, true);
			modele.restaurerModifie(dejaModifie);
		}
		apresChangement.run();
	}

	private void modifier() {
		T objet = selection();
		if (objet != null && editeur.editer(objet, false)) {
			modele.marquerModifie();
			apresChangement.run();
		}
	}

	private void supprimer() {
		T objet = selection();
		if (objet == null) {
			return;
		}
		String refus = modele.verifierSuppression(objet);
		if (refus != null) {
			JOptionPane.showMessageDialog(this, refus, "Suppression impossible", JOptionPane.WARNING_MESSAGE);
			return;
		}
		int ok = JOptionPane.showConfirmDialog(this, "Supprimer \"" + ModeleEvms.libelle(objet) + "\" ?", "Confirmation",
				JOptionPane.YES_NO_OPTION);
		if (ok == JOptionPane.YES_OPTION) {
			modele.supprimer(objet);
			apresChangement.run();
		}
	}

	private class Modele extends AbstractTableModel {
		private static final long serialVersionUID = 1L;

		@Override
		public int getRowCount() {
			return source.get().size();
		}

		@Override
		public int getColumnCount() {
			return colonnes.length;
		}

		@Override
		public String getColumnName(int c) {
			return colonnes[c];
		}

		@Override
		public Class<?> getColumnClass(int c) {
			return getRowCount() > 0 && getValueAt(0, c) instanceof Integer ? Integer.class : Object.class;
		}

		@Override
		public Object getValueAt(int r, int c) {
			return ligne.apply(source.get().get(r))[c];
		}
	}
}
