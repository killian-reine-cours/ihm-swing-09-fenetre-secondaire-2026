package com.killianreine.premiere_jdialog;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class FenetreAPropos extends JDialog {
	public FenetreAPropos(JFrame parent) {
		super(parent, "À propos", true); // propriétaire, titre, modale
		init();
	}

	public void init() {
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout());

		JPanel texte = new JPanel(new GridLayout(3, 1, 0, 4));
		texte.setBorder(new EmptyBorder(16, 24, 16, 24));
		texte.add(new JLabel("Ma première boîte de dialogue"));
		texte.add(new JLabel("Version 1.0"));
		texte.add(new JLabel("Cours IHM Java Swing"));
		add(texte, BorderLayout.CENTER);

		JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton fermer = new JButton("Fermer");
		fermer.addActionListener(e -> dispose());
		boutons.add(fermer);
		add(boutons, BorderLayout.SOUTH);

		pack();                             // taille calculée à partir du contenu
		setResizable(false);
		setLocationRelativeTo(getOwner());  // centrée sur la fenêtre principale
	}
}
