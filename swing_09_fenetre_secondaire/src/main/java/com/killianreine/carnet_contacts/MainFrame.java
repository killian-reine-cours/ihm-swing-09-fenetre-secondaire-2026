package com.killianreine.carnet_contacts;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;

public class MainFrame extends JFrame {
	private DefaultListModel<Contact> modele;
	private JList<Contact> liste;
	private FenetreRecherche recherche; // créée une seule fois, à la demande

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Carnet de contacts");
		setSize(520, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initMenu();
		initListe();
		initBoutons();
	}

	public void initMenu() {
		JMenuBar menu = new JMenuBar();

		JMenu contacts = new JMenu("Contacts");
		JMenuItem ajouter = new JMenuItem("Ajouter...");
		ajouter.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
		ajouter.addActionListener(e -> ajouterContact());
		JMenuItem rechercher = new JMenuItem("Rechercher...");
		rechercher.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, ActionEvent.CTRL_MASK));
		rechercher.addActionListener(e -> ouvrirRecherche());
		contacts.add(ajouter);
		contacts.add(rechercher);

		JMenu aide = new JMenu("Aide");
		JMenuItem aPropos = new JMenuItem("À propos");
		aPropos.addActionListener(e -> new FenetreAPropos(this).setVisible(true));
		aide.add(aPropos);

		menu.add(contacts);
		menu.add(aide);
		setJMenuBar(menu);
	}

	public void initListe() {
		modele = new DefaultListModel<>();
		modele.addElement(new Contact("Ada Lovelace", "06 12 34 56 78", "ada@exemple.fr"));
		modele.addElement(new Contact("Alan Turing", "06 98 76 54 32", "alan@exemple.fr"));
		modele.addElement(new Contact("Grace Hopper", "07 11 22 33 44", "grace@exemple.fr"));

		liste = new JList<>(modele);
		liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		add(new JScrollPane(liste), BorderLayout.CENTER);
	}

	public void initBoutons() {
		JButton ajouter = new JButton("Ajouter");
		ajouter.addActionListener(e -> ajouterContact());
		JButton modifier = new JButton("Modifier");
		modifier.addActionListener(e -> modifierContact());
		JButton supprimer = new JButton("Supprimer");
		supprimer.addActionListener(e -> supprimerContact());

		JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		boutons.add(ajouter);
		boutons.add(modifier);
		boutons.add(supprimer);
		add(boutons, BorderLayout.SOUTH);
	}

	public void ajouterContact() {
		DialogueContact dialogue = new DialogueContact(this);
		dialogue.setVisible(true); // bloque ici tant que la boîte est ouverte

		Contact contact = dialogue.getContact();
		if (contact != null) { // null si l'utilisateur a annulé
			modele.addElement(contact);
			liste.setSelectedValue(contact, true);
		}
	}

	public void modifierContact() {
		int index = liste.getSelectedIndex();
		if (index == -1) {
			JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un contact.", "Aucun contact", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		DialogueContact dialogue = new DialogueContact(this, modele.get(index));
		dialogue.setVisible(true);

		Contact modifie = dialogue.getContact();
		if (modifie != null) {
			modele.set(index, modifie);
		}
	}

	public void supprimerContact() {
		Contact selection = liste.getSelectedValue();
		if (selection == null) {
			JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un contact.", "Aucun contact", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		int reponse = JOptionPane.showConfirmDialog(this,
				"Supprimer " + selection.getNom() + " ?",
				"Confirmation",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.WARNING_MESSAGE);
		if (reponse == JOptionPane.YES_OPTION) {
			modele.removeElement(selection);
		}
	}

	public void ouvrirRecherche() {
		if (recherche == null) {
			recherche = new FenetreRecherche(this);
		}
		recherche.setVisible(true); // non modale : le code continue tout de suite
	}

	/** Sélectionne le premier contact dont le nom contient le texte. Renvoie false si aucun ne correspond. */
	public boolean rechercher(String texte) {
		String cherche = texte.trim().toLowerCase();
		for (int i = 0; i < modele.size(); i++) {
			if (!cherche.isEmpty() && modele.get(i).getNom().toLowerCase().contains(cherche)) {
				liste.setSelectedIndex(i);
				liste.ensureIndexIsVisible(i);
				return true;
			}
		}
		liste.clearSelection();
		return false;
	}
}
