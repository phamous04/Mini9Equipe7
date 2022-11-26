package application;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

import dessinableschimie.Atome;

import dessinablesdivers.Eprouvette;

import dessinablesdivers.Bordure;

import dessinablesdivers.Etoile;

/**
 * Composant graphique qui crée et dessine un atome, lui-meme composé de
 * particules et d'orbites
 * 
 * @author Caroline Houle
 *
 */

public class Scene extends JPanel {
	private static final long serialVersionUID = 1L;
	private Atome atome = null;
	private Etoile etoileVerte;
	private Bordure bordure;
	private double diamExtEtoile = 15;

	private Eprouvette eprouvette1, eprouvette2, eprouvette3;

	private int nbNeutrons = 1;
	private int noAtomique = 1;
	private final double positionsBordureX = 10, positionsBordureY = 75;
	private final double dimentionsBordureX = 175, dimentionsBordureY = 35;
	private final int nbBordureRepetitions = 4;


	public Scene() {
		setBackground(Color.black);
		creerObjetsDessinables();
	}

	/**
	 * Creation des divers objets dessinables qui ne dépendent ni de getWidth ni de
	 * getHeight et qui sont prets au demarrage
	 */
	private void creerObjetsDessinables() {
		etoileVerte = new Etoile(10, 10, diamExtEtoile, diamExtEtoile / 2.0);
		
		eprouvette1 = new Eprouvette(250, 10, 20, 50, 0.4);
		
		eprouvette2 = new Eprouvette(250, 10, 20, 50, 1);
		
		eprouvette3 = new Eprouvette(250, 10, 20, 50, 0);

	}

	/**
	 * Methode de dessin du composant (redefinition)
	 * 
	 * @param g Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		g2d.setColor(Color.green);

		atome = new Atome(noAtomique, nbNeutrons, getWidth() / 2.0, getHeight() / 2.0);
		atome.dessiner(g2d);

		bordure = new Bordure(positionsBordureX, getHeight() - positionsBordureY, dimentionsBordureX,
				dimentionsBordureY, nbBordureRepetitions);
		bordure.dessiner(g2d);

		g2d.drawString("Ceci devrait être écrit en vert", 10, getHeight() - 10);
		etoileVerte.dessiner(g2d);
		g2d.translate(diamExtEtoile * 2.2, 0); // on espace un peu les etoiles
		etoileVerte.dessiner(g2d);

		g2d.translate(diamExtEtoile*2.2, 0);
		etoileVerte.dessiner(g2d);
		
		
		g2d.setColor(Color.blue);
		eprouvette1.dessiner(g2d);
		
		g2d.setColor(Color.orange);
		g2d.translate(30, 0);
		eprouvette2.dessiner(g2d);
	
		g2d.setColor(Color.pink);
		g2d.translate(30, 0);
		eprouvette3.setNiveau(0.2);
		eprouvette3.dessiner(g2d);

		
	

	}// fin paintComponent


	public int getNbNeutrons() {
		return nbNeutrons;
	}

	public void setNbNeutrons(int nbNeutrons) {
		this.nbNeutrons = nbNeutrons;
		repaint();
	}

	public int getNoAtomique() {
		return noAtomique;
	}

	public void setNoAtomique(int noAtomique) {
		this.noAtomique = noAtomique;
		repaint();
	}

}// fin classe
