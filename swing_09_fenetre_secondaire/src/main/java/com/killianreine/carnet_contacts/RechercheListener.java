package com.killianreine.carnet_contacts;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class RechercheListener implements DocumentListener {
	private final FenetreRecherche fenetre;

	public RechercheListener(FenetreRecherche fenetre) {
		this.fenetre = fenetre;
	}

	@Override
	public void insertUpdate(DocumentEvent e) {
		fenetre.lancerRecherche();
	}

	@Override
	public void removeUpdate(DocumentEvent e) {
		fenetre.lancerRecherche();
	}

	@Override
	public void changedUpdate(DocumentEvent e) {
		fenetre.lancerRecherche();
	}
}
