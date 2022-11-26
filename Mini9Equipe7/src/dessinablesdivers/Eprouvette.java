package dessinablesdivers;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import utilitaires.Dessinable;

/**
 * Classe qui représente un éprouvette construit à partir d'un cercle et deux rectangles.
 * 
 * @author Tin Pham
 *
 */
public class Eprouvette implements Dessinable {
	
	/**	Positions et dimensions de l'éprouvette **/
	private double x, y, largeur, hauteur, niveau;
	/** Deux rectangles **/
	private Rectangle2D rect1, rect2;
	/** Un cercle **/
	private Ellipse2D cercle;
	
	
	
	/**
	 * Construire une éprouvette avec sa position, ses dimensions et son niveau.
	 * 
	 * @param x		Position x de l'éprouvette
	 * @param y 	Position y de l'éprouvette
	 * @param largeur		Largeur de l'éprouvette
	 * @param hauteur		Hauteur de l'éprouvette
	 * @param niveau		Niveau de l'éprouvette
	 */
	public Eprouvette(double x, double y, double largeur, double hauteur, double niveau) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.niveau = niveau;
		
		creerLaGeometrie();
	}
	
	/** Créer les formes à dessiner **/
	private void creerLaGeometrie() {
		
		cercle = new Ellipse2D.Double(x, y, largeur, largeur);
		rect1 = new Rectangle2D.Double(x, y, largeur, hauteur);
		rect2 = new Rectangle2D.Double(x, y, largeur, (hauteur - largeur) * niveau + largeur / 2);
		
	}

	/**
	 * Dessiner l'éprouvette.
	 * Cette méthode doit garder le contexte graphique
	 *  g2d intacte, car possiblement d'autres 
	 * objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopy = (Graphics2D) g2d.create();
        AffineTransform mat = new AffineTransform();


        g2dCopy.draw(cercle);

        mat.translate(0, hauteur);
        g2dCopy.fill(mat.createTransformedShape(cercle));
        mat.translate(0, -(hauteur - largeur) * niveau);
        g2dCopy.fill(mat.createTransformedShape(rect2));

        g2dCopy.translate(0, largeur/2);
        g2dCopy.draw(rect1);
    }
	
	/**
	 * Retourner une chaine de caractères avec les caractéristiques de l'éprouvette
	 * Méthode utile pour débugger.
	 * 
	 * @return Une chaine contenant la position et les dimensions de l'éprouvette
	 */
	public String toString() {
		return ("Éprouvette : le coin est à (" +x+ " , " +y+ "). Sa largeur est de " + largeur + " et sa hauteur est de " + hauteur);
	}
	
	/**
	 * Permet de modifier le niveau
	 * 
	 * @param niveau 	Le niveau de l'éprouvette
	 */
	public void setNiveau(double niveau) {
		this.niveau = niveau;
		creerLaGeometrie();
	}
	
	/**
	 * Permet d'acceder au niveau de liquide actuel 
	 * 
	 * @return le niveau de l'éprouvette actuel
	 */
	public double getNiveau() {
		return this.niveau;
	}

}
