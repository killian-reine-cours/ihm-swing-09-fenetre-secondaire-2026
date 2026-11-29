package com.killianreine.premiere_jdialog;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionAPropos implements ActionListener {
	private MainFrame frame;

	public ActionAPropos(MainFrame frame) {
		this.frame = frame;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		FenetreAPropos fenetre = new FenetreAPropos(frame);
		fenetre.setVisible(true);
	}
}
