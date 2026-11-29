package com.killianreine.modale_non_modale;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainFrame extends JFrame {
	private JLabel compteur;
	private int clics = 0;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Modale ou non modale ?");
		setSize(600, 300);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		// Un compteur pour vérifier si la fenêtre principale répond encore
		compteur = new JLabel("Clics : 0", JLabel.CENTER);
		JButton cliquer = new JButton("Cliquer");
		cliquer.addActionListener(e -> compteur.setText("Clics : " + (++clics)));

		JPanel centre = new JPanel(new FlowLayout());
		centre.add(cliquer);
		centre.add(compteur);
		add(centre, BorderLayout.CENTER);

		JButton modale = new JButton("Ouvrir une boîte modale");
		modale.addActionListener(e -> ouvrir(true));
		JButton nonModale = new JButton("Ouvrir une boîte non modale");
		nonModale.addActionListener(e -> ouvrir(false));

		JPanel boutons = new JPanel(new FlowLayout());
		boutons.add(modale);
		boutons.add(nonModale);
		add(boutons, BorderLayout.SOUTH);
	}

	public void ouvrir(boolean modale) {
		DialogueSimple dialogue = new DialogueSimple(this, modale);
		System.out.println("Avant setVisible(true)");
		dialogue.setVisible(true);
		System.out.println("Après setVisible(true)");
	}
}
