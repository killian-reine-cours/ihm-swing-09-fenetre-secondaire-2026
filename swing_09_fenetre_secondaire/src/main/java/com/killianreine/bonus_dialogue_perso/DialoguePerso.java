package com.killianreine.bonus_dialogue_perso;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class DialoguePerso extends JDialog {
	public static final Color FOND = new Color(30, 33, 41);
	public static final Color BARRE = new Color(45, 49, 60);
	public static final Color TEXTE = new Color(220, 223, 230);
	public static final Color ACCENT = new Color(99, 132, 255);

	public DialoguePerso(JFrame parent) {
		super(parent, true);
		init();
	}

	public void init() {
		setUndecorated(true); // plus de barre de titre ni de bordure système
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

		JPanel contenu = new JPanel(new BorderLayout());
		contenu.setBackground(FOND);
		contenu.setBorder(new LineBorder(BARRE, 1));
		setContentPane(contenu);

		add(new BarreTitre(this, "Confirmer l'envoi"), BorderLayout.NORTH);
		initMessage();
		initBoutons();

		setSize(380, 180);
		setLocationRelativeTo(getOwner());
		// Coins arrondis : la forme de la fenêtre elle-même
		setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
		initApparition();
	}

	public void initMessage() {
		JLabel message = new JLabel("Envoyer le message à tous les contacts ?");
		message.setForeground(TEXTE);
		message.setFont(new Font("SansSerif", Font.PLAIN, 14));
		message.setBorder(new EmptyBorder(16, 20, 16, 20));
		add(message, BorderLayout.CENTER);
	}

	public void initBoutons() {
		JButton annuler = new JButton("Annuler");
		annuler.addActionListener(e -> dispose());
		JButton envoyer = new JButton("Envoyer");
		envoyer.setBackground(ACCENT);
		envoyer.setForeground(Color.WHITE);
		envoyer.addActionListener(e -> dispose());

		JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		boutons.setOpaque(false);
		boutons.add(annuler);
		boutons.add(envoyer);
		add(boutons, BorderLayout.SOUTH);
		getRootPane().setDefaultButton(envoyer);
	}

	/** Apparition en fondu : l'opacité passe de 0 à 1 grâce à un Timer. */
	public void initApparition() {
		GraphicsDevice ecran = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		if (!ecran.isWindowTranslucencySupported(GraphicsDevice.WindowTranslucency.TRANSLUCENT)) {
			return; // système qui ne gère pas la transparence : on affiche directement
		}
		setOpacity(0f);
		Timer fondu = new Timer(15, null);
		fondu.addActionListener(e -> {
			float opacite = Math.min(1f, getOpacity() + 0.08f);
			setOpacity(opacite);
			if (opacite >= 1f) {
				fondu.stop();
			}
		});
		fondu.start();
	}
}
