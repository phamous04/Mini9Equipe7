
package dessinablesdivers;

import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import utilitaires.Dessinable;

/**
 * Représente un sapin dessinable et selectionnable
 * 
 * @author Caroline Houle pour le cours 420-SCC
 *
 */
public class Sapin implements Dessinable {
	private double x, y;
	private double largeur, hauteur;
	private Path2D.Double triangleFeuillage;
	private Rectangle2D.Double rectTronc;
	private final double PROPRTION_FEUILLAGE = 5/6.0; //proportion du feuillage par rapport au sapin entier. Donne un résultat satisfaisant.
	private final double PROPORTION_TRONC = 1/3.0; //proportion de la largeur du tronc par rapport à la largeur du sapin. Donne un résultat satisfaisant.
	
	/**
	 * Contruire un sapin en spécifiant sa position et les dimensions de son rectangle englobant imaginaire.
	 *  
	 * @param x Le x du coin supérieur-gauche du rectangle imaginaire qui englobe le sapin
	 * @param y Le y du coin supérieur-gauche du rectangle imaginaire qui englobe le sapin
	 * @param largeur La largeur du sapin
	 * @param hauteur La hauteur totale du sapin
	 */
	public Sapin(double x, double y, double largeur, double hauteur) {
		//on mémorise les caractéristique du sapin dans son ensemble
		this.x = x;
		this.y = y;
		this.largeur= largeur;
		this.hauteur = hauteur; //total feuillage + tronc
		
		creerLaGeometrie();
	} //fin constructeur

	
	/**
	 * Méthode privée pour créer les formes qui composent le sapin
	 * Cette méthode doit être appelée de nouveau chaque fois que sa position ou dimension est modifiée
	 */
	private void creerLaGeometrie() {
		
		//calculer les dimensions qui dépendent des caractéristiques données au sapin dans son ensemble
		//puis créer les formes
		
		//le triangle pour le feuillage (path)
		double hauteurFeuillage = hauteur * PROPRTION_FEUILLAGE;
		triangleFeuillage = new Path2D.Double();
		triangleFeuillage.moveTo(x, y + hauteurFeuillage);
		triangleFeuillage.lineTo(x+largeur, y + hauteurFeuillage);
		triangleFeuillage.lineTo(x+largeur/2, y );
		triangleFeuillage.closePath();
		
		//le rectangle pour le tronc
		double largeurTronc = largeur* PROPORTION_TRONC;
		double hauteurTronc = hauteur - hauteurFeuillage;
		rectTronc = new Rectangle2D.Double(x+largeurTronc, y+hauteurFeuillage, largeurTronc, hauteurTronc);	
	}

	/**
	 * Dessiner le sapin.
	 * Cette méthode doit garder le contexte graphique g2d intacte, car possiblement d'autres 
	 * objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	public void dessiner(Graphics2D g2d) {
		g2d.fill(triangleFeuillage);
		g2d.fill(rectTronc);
	}
	
	/**
	 * Retourner une chaine de caractères avec les caractéristiques du sapin.
	 * Méthode utile pour débugger. Méthode lente, à retirer de l'application finale.
	 * 
	 * @return Une chaine contenant la position et les dimensions du sapin
	 */
	@Override
	public String toString() {
		return ("Sapin: Le coin est à (" + x + ", " + y + "). Sa largeur est de " + largeur + " et sa hauteur est de " + hauteur);
	}

	/**
	 * Modifier les coordonnées du coin supérieur-gauche du sapin
	 * La géométrie sera recréée suite à ce changement.
	 * @param x La nouvelle coordonnée en X du coin supérieur-gauche du sapin
	 * @param y La nouvelle coordonnée en Y du coin supérieur-gauche du sapin
	 */
	public void setXY(double x, double y) {
		this.x = x;
		this.y = y;
		creerLaGeometrie();
	}

	/**
	 * Retourner la coordonnée en X du coin supérieur-gauche du sapin
	 * @return La corodonnée en X du coin supérieur-gauche du sapin
	 */
	public double getX() {
		return x;
	}

	/**
	 * Modifier la coordonnée en X du coin supérieur-gauche du sapin
	 * La géométrie sera recréée suite à ce changement.
	 * @param x La nouvelle coordonnée en X du coin supérieur-gauche du sapin
	 */
	public void setX(double x) {
		this.x = x;
		creerLaGeometrie();
	}

	/**
	 * Retourne la coordonnée en Y du coin supérieur-gauche du sapin
	 * @return La coordonnée en Y du coin supérieur-gauche du sapin
	 */
	public double getY() {
		return y;
	}

	/**
	 * Modifier la coordonnée en Y du coin supérieur-gauche du sapin
	 * La géométrie sera recréée suite à ce changement.
	 * @param y La nouvelle coordonnée en Y du coin supérieur-gauche du sapin
	 */
	public void setY(double y) {
		this.y = y;
		creerLaGeometrie();
	}

	/**
	 * Retourne la largeur du sapin
	 * @return La largeur du sapin
	 */
	public double getLargeur() {
		return largeur;
	}

	/**
	 * Modifier la largeur du sapin
	 * La géométrie sera recréée suite à ce changement.
	 * @param largeur La nouvelle largeur du sapin
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
		creerLaGeometrie();
	}

	/**
	 * Retourner la hauteur du sapin
	 * @return La hauteur du sapin
	 */
	public double getHauteur() {
		return hauteur;
	}

	/**
	 * Modifier la hauteur du sapin
	 * La géométrie sera recréée suite à ce changement.
	 * @param hauteur La nouvelle hauteur du sapin
	 */
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
		creerLaGeometrie();
	}

	
}
