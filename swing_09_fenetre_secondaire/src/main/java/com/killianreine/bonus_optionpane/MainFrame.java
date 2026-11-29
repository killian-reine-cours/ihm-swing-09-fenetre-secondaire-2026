package com.killianreine.bonus_optionpane;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Personnaliser JOptionPane");
		setSize(600, 200);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());

		JButton icone = new JButton("Icône personnalisée");
		icone.addActionListener(e -> iconePersonnalisee());
		JButton boutons = new JButton("Boutons personnalisés");
		boutons.addActionListener(e -> boutonsPersonnalises());
		JButton formulaire = new JButton("Formulaire");
		formulaire.addActionListener(e -> formulaire());
		JButton couleurs = new JButton("Couleurs (UIManager)");
		couleurs.addActionListener(e -> couleurs());

		add(icone);
		add(boutons);
		add(formulaire);
		add(couleurs);
	}

	/** 1. Remplacer l'icône standard par une icône dessinée. */
	public void iconePersonnalisee() {
		JOptionPane.showMessageDialog(this,
				"Votre contact a bien été enregistré.",
				"Succès",
				JOptionPane.PLAIN_MESSAGE,
				new IconePastille(new Color(46, 160, 67), 40));
	}

	/** 2. Remplacer « Oui / Non / Annuler » par des libellés explicites. */
	public void boutonsPersonnalises() {
		Object[] options = { "Enregistrer", "Ne pas enregistrer", "Annuler" };
		int choix = JOptionPane.showOptionDialog(this,
				"Le document a été modifié. Que voulez-vous faire ?",
				"Document modifié",
				JOptionPane.YES_NO_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null,
				options,
				options[0]); // bouton sélectionné par défaut

		if (choix == JOptionPane.CLOSED_OPTION) {
			System.out.println("Fenêtre fermée sans choisir");
		} else {
			System.out.println("Choix : " + options[choix]);
		}
	}

	/**
	 * 3. Le message peut être n'importe quel composant : ici un petit formulaire.
	 */
	public void formulaire() {
		JTextField identifiant = new JTextField(15);
		JPasswordField motDePasse = new JPasswordField(15);

		JPanel panneau = new JPanel(new GridLayout(2, 2, 8, 8));
		panneau.add(new JLabel("Identifiant :"));
		panneau.add(identifiant);
		panneau.add(new JLabel("Mot de passe :"));
		panneau.add(motDePasse);

		int reponse = JOptionPane.showConfirmDialog(this, panneau, "Connexion",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		if (reponse == JOptionPane.OK_OPTION) {
			System.out.println("Connexion de " + identifiant.getText());
		}
	}

	/** 4. Changer les couleurs de TOUTES les JOptionPane créées ensuite. */
	public void couleurs() {
		Color fond = new Color(30, 33, 41);
		Color texte = new Color(220, 223, 230);

		// On mémorise les valeurs d'origine pour les remettre ensuite
		Object ancienFondOption = UIManager.get("OptionPane.background");
		Object ancienFondPanel = UIManager.get("Panel.background");
		Object ancienTexte = UIManager.get("OptionPane.messageForeground");
		Object anciennePolice = UIManager.get("OptionPane.messageFont");

		UIManager.put("OptionPane.background", fond);
		UIManager.put("Panel.background", fond);
		UIManager.put("OptionPane.messageForeground", texte);
		UIManager.put("OptionPane.messageFont", new Font("SansSerif", Font.BOLD, 15));

		JOptionPane.showMessageDialog(this, "Une boîte de dialogue en thème sombre.", "Thème sombre",
				JOptionPane.INFORMATION_MESSAGE);

		UIManager.put("OptionPane.background", ancienFondOption);
		UIManager.put("Panel.background", ancienFondPanel);
		UIManager.put("OptionPane.messageForeground", ancienTexte);
		UIManager.put("OptionPane.messageFont", anciennePolice);
	}
}
