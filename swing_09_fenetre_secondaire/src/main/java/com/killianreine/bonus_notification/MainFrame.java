package com.killianreine.bonus_notification;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Notifications");
		setSize(600, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());

		JButton enregistrer = new JButton("Enregistrer");
		enregistrer.addActionListener(e -> new Notification(this, "Contact enregistré !").afficher());
		add(enregistrer);
	}
}
