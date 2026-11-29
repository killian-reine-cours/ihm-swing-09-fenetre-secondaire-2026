package com.killianreine.carnet_contacts;

import java.awt.BorderLayout;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Fenêtre de recherche NON modale : on peut taper un nom tout en continuant
 * à utiliser la fenêtre principale.
 */
public class FenetreRecherche extends JDialog {
	private final MainFrame frame;
	private JTextField champ;
	private JLabel resultat;

	public FenetreRecherche(MainFrame frame) {
		super(frame, "Rechercher", false); // false : non modale
		this.frame = frame;
		init();
	}

	public void init() {
		// On la cache au lieu de la détruire : elle est réutilisée à la prochaine ouverture
		setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
		setLayout(new BorderLayout(0, 8));
		getRootPane().setBorder(new EmptyBorder(12, 12, 12, 12));

		champ = new JTextField(18);
		champ.getDocument().addDocumentListener(new RechercheListener(this));
		resultat = new JLabel("Tapez un nom...");

		add(champ, BorderLayout.NORTH);
		add(resultat, BorderLayout.CENTER);

		pack();
		// À droite de la fenêtre principale, pour ne pas cacher la liste
		setLocation(frame.getX() + frame.getWidth() + 8, frame.getY());
	}

	/** Appelée par le RechercheListener à chaque modification du texte. */
	public void lancerRecherche() {
		String texte = champ.getText();
		if (texte.trim().isEmpty()) {
			frame.rechercher("");
			resultat.setText("Tapez un nom...");
		} else if (frame.rechercher(texte)) {
			resultat.setText("Contact trouvé.");
		} else {
			resultat.setText("Aucun contact ne correspond.");
		}
	}
}
