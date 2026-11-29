# IHM & Ergonomie

Codes sources utilisés dans le cours 9 d'IHM SWING : Fenêtres secondaires et boîtes de dialogue.

## À propos

| | |
|---|---|
| **Matière** | IHM / Swing |
| **Cours** | n° 09 |
| **Thème** | Fenêtres secondaires |
| **Année universitaire** | 2026-2027 |
| **Langage** | Java |
| **Interface** | Swing |

## Objectif du projet

Ce dépôt présente plusieurs exemples d'utilisation des fenêtres secondaires en Java Swing afin d'illustrer les notions de :

- fenêtre principale et fenêtre secondaire ;
- propriétaire (*owner*) d'une boîte de dialogue ;
- boîte de dialogue modale et non modale ;
- fermeture d'une fenêtre secondaire (`dispose`, `HIDE_ON_CLOSE`...) ;
- échange de données entre une boîte de dialogue et la fenêtre principale ;
- boîtes de dialogue standard avec `JOptionPane`.

Une partie bonus montre comment personnaliser l'apparence des boîtes de dialogue.

## Structure du projet

Le projet Maven est contenu dans le dossier :

- `swing_09_fenetre_secondaire/`

Il contient plusieurs sous-packages Java correspondant à des exemples pédagogiques :

- `com.killianreine.deux_jframe`
  - ouverture d'une seconde fenêtre avec une `JFrame` ;
  - montre pourquoi il ne faut pas utiliser deux `JFrame` dans une application.

- `com.killianreine.premiere_jdialog`
  - création d'une première `JDialog` « À propos » ouverte depuis un menu ;
  - propriétaire, centrage, `pack()` et fermeture avec `dispose()`.

- `com.killianreine.modale_non_modale`
  - comparaison d'une boîte modale et d'une boîte non modale ;
  - affiche dans la console le moment où `setVisible(true)` rend la main.

- `com.killianreine.carnet_contacts`
  - exemple complet : un carnet de contacts ;
  - formulaire modal qui renvoie un résultat à la fenêtre principale ;
  - confirmation de suppression avec `JOptionPane` ;
  - fenêtre de recherche non modale qui agit en direct sur la fenêtre principale.

Bonus : personnalisation des boîtes de dialogue.

- `com.killianreine.bonus_optionpane`
  - icône, boutons, formulaire et couleurs d'une `JOptionPane`.

- `com.killianreine.bonus_dialogue_perso`
  - `JDialog` sans décoration : barre de titre faite maison, déplacement, coins arrondis, apparition en fondu.

- `com.killianreine.bonus_notification`
  - notification « toast » avec une `JWindow` qui disparaît toute seule.

## Prérequis

- Java JDK 8 ou supérieur ;
- Maven ;
- un environnement de développement Java compatible (VS Code, IntelliJ IDEA, Eclipse, etc.).

## Utilisation

### 1. Compiler le projet

Depuis le dossier du projet :

```bash
cd swing_09_fenetre_secondaire
mvn compile
```

### 2. Exécuter un exemple

```bash
cd swing_09_fenetre_secondaire
java -cp target/classes com.killianreine.carnet_contacts.Main
```

Autres classes disponibles :

```bash
java -cp target/classes com.killianreine.deux_jframe.Main
java -cp target/classes com.killianreine.premiere_jdialog.Main
java -cp target/classes com.killianreine.modale_non_modale.Main
java -cp target/classes com.killianreine.bonus_optionpane.Main
java -cp target/classes com.killianreine.bonus_dialogue_perso.Main
java -cp target/classes com.killianreine.bonus_notification.Main
```

## Points pédagogiques clés

- une application possède une seule `JFrame` : les autres fenêtres sont des `JDialog` ;
- une boîte de dialogue a toujours un propriétaire, elle reste au-dessus de lui et le suit ;
- avec une boîte modale, `setVisible(true)` bloque jusqu'à sa fermeture : on lit le résultat juste après ;
- une boîte non modale laisse l'utilisateur travailler dans la fenêtre principale ;
- `JOptionPane` suffit pour un message, une confirmation ou une saisie simple.

---

Dépôt de l'organisation [killian-reine-cours](https://github.com/killian-reine-cours) - Killian Reine.
