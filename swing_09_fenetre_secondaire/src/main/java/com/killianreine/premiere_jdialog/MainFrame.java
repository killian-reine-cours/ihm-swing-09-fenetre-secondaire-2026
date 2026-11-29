package com.killianreine.premiere_jdialog;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Ma première boîte de dialogue");
		setSize(600, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		initMenu();
	}

	public void initMenu() {
		JMenuBar menu = new JMenuBar();

		JMenu aide = new JMenu("Aide");
		JMenuItem aPropos = new JMenuItem("À propos");
		aPropos.addActionListener(new ActionAPropos(this));
		aide.add(aPropos);

		menu.add(aide);
		setJMenuBar(menu);
	}
}
