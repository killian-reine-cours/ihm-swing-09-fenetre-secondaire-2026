package com.killianreine.deux_jframe;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Une seconde fenêtre créée avec JFrame : c'est justement ce qu'il faut éviter.
 */
public class SecondeFrame extends JFrame {
	public SecondeFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Seconde fenêtre");
		setSize(300, 150);
		setLocationRelativeTo(null);
		// Copié-collé de la fenêtre principale... fermer cette fenêtre ferme TOUTE l'application !
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		add(new JLabel("Je suis une seconde JFrame", JLabel.CENTER), BorderLayout.CENTER);
	}
}
