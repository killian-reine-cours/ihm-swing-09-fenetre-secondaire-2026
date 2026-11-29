package com.killianreine.bonus_optionpane;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/**
 * Une icône dessinée : un disque coloré avec une coche blanche.
 * L'interface Icon demande seulement de savoir se dessiner et de donner sa taille.
 */
public class IconePastille implements Icon {
	private final Color couleur;
	private final int taille;

	public IconePastille(Color couleur, int taille) {
		this.couleur = couleur;
		this.taille = taille;
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		g2.setColor(couleur);
		g2.fillOval(x, y, taille, taille);

		g2.setColor(Color.WHITE);
		g2.setStroke(new BasicStroke(taille / 10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		g2.drawLine(x + taille * 28 / 100, y + taille * 52 / 100, x + taille * 44 / 100, y + taille * 68 / 100);
		g2.drawLine(x + taille * 44 / 100, y + taille * 68 / 100, x + taille * 72 / 100, y + taille * 36 / 100);

		g2.dispose();
	}

	@Override
	public int getIconWidth() {
		return taille;
	}

	@Override
	public int getIconHeight() {
		return taille;
	}
}
