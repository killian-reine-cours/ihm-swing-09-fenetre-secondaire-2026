package com.killianreine.deux_jframe;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Fenêtre principale");
		setSize(500, 300);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());

		JButton ouvrir = new JButton("Ouvrir une seconde fenêtre");
		ouvrir.addActionListener(e -> new SecondeFrame());
		add(ouvrir);
	}
}
