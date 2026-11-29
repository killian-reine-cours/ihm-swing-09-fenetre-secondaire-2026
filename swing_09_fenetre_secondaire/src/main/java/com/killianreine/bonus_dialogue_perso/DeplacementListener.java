package com.killianreine.bonus_dialogue_perso;

import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JDialog;

public class DeplacementListener extends MouseAdapter {
	private final JDialog dialogue;
	private Point depart; // position du clic dans la barre de titre

	public DeplacementListener(JDialog dialogue) {
		this.dialogue = dialogue;
	}

	@Override
	public void mousePressed(MouseEvent e) {
		depart = e.getPoint();
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		// Position de la souris sur l'écran, moins le décalage du clic de départ
		Point ecran = e.getLocationOnScreen();
		dialogue.setLocation(ecran.x - depart.x, ecran.y - depart.y);
	}
}
