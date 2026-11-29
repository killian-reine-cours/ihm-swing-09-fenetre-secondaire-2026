package com.killianreine.carnet_contacts;

/**
 * Les données d'un contact. Cette classe ne connaît rien de l'interface graphique.
 */
public class Contact {
	private final String nom;
	private final String telephone;
	private final String email;

	public Contact(String nom, String telephone, String email) {
		this.nom = nom;
		this.telephone = telephone;
		this.email = email;
	}

	public String getNom() {
		return nom;
	}

	public String getTelephone() {
		return telephone;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return nom; // c'est ce texte que la JList affiche
	}
}
