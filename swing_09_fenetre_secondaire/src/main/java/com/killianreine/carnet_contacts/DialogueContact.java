package com.killianreine.carnet_contacts;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.border.EmptyBorder;

/**
 * Boîte de dialogue modale qui sert à créer OU à modifier un contact.
 * Le résultat est récupéré avec getContact() une fois la boîte fermée.
 */
public class DialogueContact extends JDialog {
	private JTextField champNom;
	private JTextField champTelephone;
	private JTextField champEmail;

	private Contact contact = null; // reste null si l'utilisateur annule

	/** Création d'un nouveau contact. */
	public DialogueContact(JFrame parent) {
		this(parent, null);
	}

	/** Modification d'un contact existant : le formulaire est prérempli. */
	public DialogueContact(JFrame parent, Contact aModifier) {
		super(parent, aModifier == null ? "Nouveau contact" : "Modifier le contact", true);
		init(aModifier);
	}

	public void init(Contact aModifier) {
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout());

		initFormulaire(aModifier);
		initBoutons();

		pack();
		setResizable(false);
		setLocationRelativeTo(getOwner());
	}

	public void initFormulaire(Contact aModifier) {
		champNom = new JTextField(20);
		champTelephone = new JTextField(20);
		champEmail = new JTextField(20);

		if (aModifier != null) {
			champNom.setText(aModifier.getNom());
			champTelephone.setText(aModifier.getTelephone());
			champEmail.setText(aModifier.getEmail());
		}

		JPanel formulaire = new JPanel(new GridLayout(3, 2, 8, 8));
		formulaire.setBorder(new EmptyBorder(16, 16, 8, 16));
		formulaire.add(new JLabel("Nom :"));
		formulaire.add(champNom);
		formulaire.add(new JLabel("Téléphone :"));
		formulaire.add(champTelephone);
		formulaire.add(new JLabel("E-mail :"));
		formulaire.add(champEmail);
		add(formulaire, BorderLayout.CENTER);
	}

	public void initBoutons() {
		JButton annuler = new JButton("Annuler");
		annuler.addActionListener(e -> dispose());
		JButton valider = new JButton("Valider");
		valider.addActionListener(e -> valider());

		JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		boutons.add(annuler);
		boutons.add(valider);
		add(boutons, BorderLayout.SOUTH);

		// Entrée déclenche « Valider », Échap ferme la boîte
		getRootPane().setDefaultButton(valider);
		getRootPane().registerKeyboardAction(e -> dispose(),
				KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
				JComponent.WHEN_IN_FOCUSED_WINDOW);
	}

	private void valider() {
		String nom = champNom.getText().trim();
		if (nom.isEmpty()) {
			// le parent est la boîte de dialogue : le message s'affiche par-dessus elle
			JOptionPane.showMessageDialog(this, "Le nom est obligatoire.", "Champ manquant", JOptionPane.WARNING_MESSAGE);
			champNom.requestFocusInWindow();
			return; // la boîte reste ouverte
		}

		contact = new Contact(nom, champTelephone.getText().trim(), champEmail.getText().trim());
		dispose(); // ferme la boîte : setVisible(true) rend la main à la fenêtre principale
	}

	public Contact getContact() {
		return contact;
	}
}
