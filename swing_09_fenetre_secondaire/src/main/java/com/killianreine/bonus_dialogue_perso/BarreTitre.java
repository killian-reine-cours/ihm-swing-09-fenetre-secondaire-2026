package com.killianreine.bonus_dialogue_perso;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Barre de titre faite maison : un titre, un bouton de fermeture,
 * et la possibilité de déplacer la fenêtre en la faisant glisser.
 */
public class BarreTitre extends JPanel {
	public BarreTitre(JDialog dialogue, String titre) {
		setLayout(new BorderLayout());
		setBackground(DialoguePerso.BARRE);
		setBorder(new EmptyBorder(6, 12, 6, 6));

		JLabel label = new JLabel(titre);
		label.setForeground(DialoguePerso.TEXTE);
		label.setFont(new Font("SansSerif", Font.BOLD, 13));
		add(label, BorderLayout.CENTER);

		JButton fermer = new JButton("×");
		fermer.setForeground(DialoguePerso.TEXTE);
		fermer.setFont(new Font("SansSerif", Font.BOLD, 18));
		fermer.setContentAreaFilled(false);
		fermer.setBorderPainted(false);
		fermer.setFocusPainted(false);
		fermer.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		fermer.addActionListener(e -> dialogue.dispose());
		add(fermer, BorderLayout.EAST);

		// Sans barre de titre système, c'est à nous de gérer le déplacement
		DeplacementListener deplacement = new DeplacementListener(dialogue);
		addMouseListener(deplacement);
		addMouseMotionListener(deplacement);
	}
}
