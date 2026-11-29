package com.killianreine.modale_non_modale;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DialogueSimple extends JDialog {
	public DialogueSimple(JFrame parent, boolean modale) {
		super(parent, modale ? "Boîte modale" : "Boîte non modale", modale);
		init(modale);
	}

	public void init(boolean modale) {
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(320, 140);
		setLocationRelativeTo(getOwner());
		setLayout(new BorderLayout());

		String message = modale
				? "La fenêtre principale est bloquée."
				: "La fenêtre principale reste utilisable.";
		add(new JLabel(message, JLabel.CENTER), BorderLayout.CENTER);

		JButton fermer = new JButton("Fermer");
		fermer.addActionListener(e -> dispose());
		add(fermer, BorderLayout.SOUTH);
	}
}
