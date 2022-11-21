package dessinableschimie;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

import utilitaires.Dessinable;

/**
 * Represente une orbite (un simple cercle en realite)
 * A noter: Un setter permet de modifier la couleur de l'orbite, qui sera blanche par defaut
 * @author Caroline Houle
 *
 */
public class Orbite implements Dessinable {
	private double diametre;
	private double centreX;
	private double centreY;
	private Color couleur;

	/**
	 * Creer une orbite
	 * @param centreX La coordonnee en x du centre de l'orbite
	 * @param centreY La coordonnee en y du centre de l'orbite
	 * @param diametre Le diametre de l'orbite
	 */
	public Orbite(double centreX, double centreY, double diametre) {
		this.diametre = diametre;
		this.centreX = centreX;
		this.centreY = centreY;
		this.couleur=Color.white;
	}

	/**
	 * Dessiner l'orbite.
	 * Cette méthode doit garder le contexte graphique
	 * g2d intacte, car possiblement d'autres 
	 * objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D)g2d.create();
		g2dCopie.setColor(couleur);
		g2dCopie.draw(new Ellipse2D.Double(centreX-diametre/2, centreY-diametre/2, diametre, diametre));
	}
	
	/**
	 * Retourner une chaine de caractères avec des caractéristiques de l'orbite
	 * 
	 * @return Une chaine contenant les caractéristiques de l'orbite
	 */
	@Override
	public String toString() {
		return ("Orbite: Le CENTRE est à (" + centreX + ", " + centreY + "). Diametre = " + diametre);
	}
	
	public double getDiametre() {
		return diametre;
	}

	public void setDiametre(double diametre) {
		this.diametre = diametre;
	}

	public Color getCouleur() {
		return couleur;
	}

	public void setCouleur(Color couleur) {
		this.couleur = couleur;
	}

}
