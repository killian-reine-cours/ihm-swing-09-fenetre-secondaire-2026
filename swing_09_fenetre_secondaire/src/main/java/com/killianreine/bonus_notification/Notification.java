package com.killianreine.bonus_notification;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JWindow;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

/**
 * Une notification « toast » : une petite fenêtre sans décoration qui
 * apparaît en bas à droite de la fenêtre principale puis disparaît seule.
 */
public class Notification extends JWindow {
	private static final int DUREE = 2500; // en millisecondes

	public Notification(JFrame parent, String message) {
		super(parent); // le propriétaire : la notification suit la fenêtre principale
		init(parent, message);
	}

	public void init(JFrame parent, String message) {
		JLabel texte = new JLabel(message);
		texte.setForeground(Color.WHITE);
		texte.setFont(new Font("SansSerif", Font.BOLD, 14));
		texte.setBorder(new EmptyBorder(12, 20, 12, 20));

		getContentPane().setBackground(new Color(30, 33, 41));
		getContentPane().add(texte, BorderLayout.CENTER);
		pack();
		setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 14, 14));

		// En bas à droite de la fenêtre principale, avec une marge de 20 pixels
		int x = parent.getX() + parent.getWidth() - getWidth() - 20;
		int y = parent.getY() + parent.getHeight() - getHeight() - 20;
		setLocation(x, y);
	}

	public void afficher() {
		setVisible(true);
		// Un seul « tic » : le Timer ferme la notification au bout de DUREE ms
		Timer fermeture = new Timer(DUREE, e -> dispose());
		fermeture.setRepeats(false);
		fermeture.start();
	}
}
