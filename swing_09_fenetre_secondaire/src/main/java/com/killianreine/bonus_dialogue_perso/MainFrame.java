package com.killianreine.bonus_dialogue_perso;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Une boîte de dialogue personnalisée");
		setSize(600, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());

		JButton ouvrir = new JButton("Ouvrir la boîte");
		ouvrir.addActionListener(e -> new DialoguePerso(this).setVisible(true));
		add(ouvrir);
	}
}
