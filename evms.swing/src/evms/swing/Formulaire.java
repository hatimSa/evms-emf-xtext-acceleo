package evms.swing;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Petit formulaire "libelle : champ" affiche dans une boite de dialogue.
 */
public class Formulaire extends JPanel {

	private static final long serialVersionUID = 1L;

	private int ligne;

	public Formulaire() {
		super(new GridBagLayout());
	}

	public <C extends JComponent> C ajouter(String libelle, C champ) {
		GridBagConstraints g = new GridBagConstraints();
		g.insets = new Insets(4, 4, 4, 4);
		g.gridy = ligne++;
		g.gridx = 0;
		g.anchor = GridBagConstraints.LINE_END;
		add(new JLabel(libelle), g);
		g.gridx = 1;
		g.fill = GridBagConstraints.HORIZONTAL;
		g.weightx = 1;
		add(champ, g);
		return champ;
	}

	/** Affiche le formulaire ; retourne true si l'utilisateur clique sur OK. */
	public boolean afficher(Component parent, String titre) {
		return JOptionPane.showConfirmDialog(parent, this, titre, JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION;
	}

	public static void erreur(Component parent, String message) {
		JOptionPane.showMessageDialog(parent, message, "Donnees invalides", JOptionPane.ERROR_MESSAGE);
	}
}
