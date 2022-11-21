package dessinablesdivers;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

import utilitaires.Dessinable;


/**
 * Classe qui représente une étoile à 5 pointes.
 * On spécifie les rayons extérieur et intérieur imaginaires sur lesquels les pointes
 * de l'étoile seront placées.
 * 
 * @author Caroline Houle
 *
 */
public class Etoile implements Dessinable {
	
	private double x, y;
	private Path2D.Double pathEtoile; //le path qui trace l'étoile à cinq pointes
	private double rayonExterieur; //pointes extérieures diposées sur un cercle de ce rayon 
	private double rayonInterieur; //pointes intérieures disposées sur un cercle de ce rayon

	/**
	 * Construire une étoile à cinq pointes, en spécifiant les rayons extérieur et intérieur imaginaires
	 * sur lesquels les pointes seront placées.
	 * 
	 * @param x Le x du coin supérieur-gauche du rectangle englobant l'étoile
	 * @param y Le y du coin supérieur-gauche du rectangle englobant l'étoile
	 * @param rayonExterieur Rayon du cercle sur lequel les pointes extérieures seront disposées
	 * @param rayonInterieur Rayon du cercle sur lequel les pointes intérieures seront disposées
	 */
	public Etoile(double x, double y, double rayonExterieur, double rayonInterieur) {
		this.x = x;
		this.y = y;
		this.rayonExterieur = rayonExterieur;
		this.rayonInterieur = rayonInterieur;
		
		creerLaGeometrie();
	}

	/**
	 * Méthode privée pour créer la forme de l'étoile (un path2D)
	 * Cette méthode doit être appelée de nouveau chaque fois que sa position ou dimension est modifiée
	 */
	private void creerLaGeometrie() {

		//avec ces angles, on crée une étoile à cinq pointes 
		double angle1 = Math.PI/10;
		double angle2 = Math.PI*3/10;
		double ptX, ptY; //variables temporaires pour calculer les points à rejoindre entre eux
		
		pathEtoile = new Path2D.Double();
		
		ptX = x + rayonExterieur;
		ptY = y;
		pathEtoile.moveTo(ptX, ptY);

		ptX = x + rayonExterieur - rayonInterieur * Math.cos(angle2);
		ptY = y + rayonExterieur - rayonInterieur * Math.sin(angle2);
		pathEtoile.lineTo(ptX, ptY);

		ptX = x+rayonExterieur - rayonExterieur * Math.cos(angle1);
		ptY = y+rayonExterieur - rayonExterieur * Math.sin(angle1);
		pathEtoile.lineTo(ptX, ptY);
	
		ptX = x + rayonExterieur - rayonInterieur * Math.cos(angle1);
		ptY = y + rayonExterieur + rayonInterieur * Math.sin(angle1);
		pathEtoile.lineTo(ptX, ptY);

		ptX = x + rayonExterieur - rayonExterieur * Math.cos(angle2);
		ptY = y + rayonExterieur + rayonExterieur * Math.sin(angle2);
		pathEtoile.lineTo(ptX, ptY);

		ptX = x + rayonExterieur;
		ptY = y + rayonExterieur + rayonInterieur;
		pathEtoile.lineTo(ptX, ptY);

		ptX = x + rayonExterieur + rayonExterieur * Math.cos(angle2);
		ptY = y + rayonExterieur + rayonExterieur * Math.sin(angle2);
		pathEtoile.lineTo(ptX, ptY);

		ptX = x + rayonExterieur + rayonInterieur * Math.cos(angle1);
		ptY = y + rayonExterieur + rayonInterieur * Math.sin(angle1);
		pathEtoile.lineTo(ptX, ptY);

		ptX = x + rayonExterieur + rayonExterieur * Math.cos(angle1);
		ptY = y + rayonExterieur - rayonExterieur * Math.sin(angle1);
		pathEtoile.lineTo(ptX, ptY);

		ptX = x + rayonExterieur + rayonInterieur * Math.cos(angle2);
		ptY = y + rayonExterieur - rayonInterieur * Math.sin(angle2);
		pathEtoile.lineTo(ptX, ptY);
	
		pathEtoile.closePath();		
	}

	/**
	 * Dessiner l'étoile.
	 * Cette méthode doit garder le contexte graphique
	 *  g2d intacte, car possiblement d'autres 
	 * objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	public void dessiner(Graphics2D g2d) {
		g2d.draw(pathEtoile);
	}
	
	/**
	 * Retourner une chaine de caractères avec les caractéristiques de l'étoile
	 * Méthode utile pour débugger.
	 * 
	 * @return Une chaine contenant la position et les dimensions de l'étoile
	 */
	@Override
	public String toString() {
		return ("Étoile: Le coin est à (" + x + ", " + y + "). Rayon extérieur = " + rayonExterieur + " et rayon intérieur = " + rayonInterieur);
	}

	/**
	 * Modifier la coodonnée en X du coin supérieur-gauche du rectangle qui englobe l'étoile
	 * @param x La nouvelle coodonnée en X du coin supérieur-gauche du rectangle qui englobe l'étoile
	 */
	public double getX() {
		return x;
	}

	/**
	 * Modifier la coordonnée en X du coin supérieur-gauche du rectangle qui englobe l'étoile
	 * La géométrie sera recréée suite à ce changement.
	 * @param x La nouvelle coordonnée en X du coin supérieur-gauche du rectangle qui englobe l'étoile
	 */
	public void setX(double x) {
		this.x = x;
		creerLaGeometrie();
	}

	/**
	 * Retourne la coordonnée en Y du coin supérieur-gauche du rectangle qui englobe l'étoile
	 * @return La coordonnée en Y du coin supérieur-gauche du rectangle qui englobe l'étoile
	 */
	public double getY() {
		return y;
	}

	/**
	 * Modifier la coordonnée en Y du coin supérieur-gauche du rectangle qui englobe l'étoile
	 * La géométrie sera recréée suite à ce changement.
	 * @param y La nouvelle coordonnée en Y du coin supérieur-gauche du rectangle qui englobe l'étoile
	 */
	public void setY(double y) {
		this.y = y;
		creerLaGeometrie();
	}

	/**
	 * Retourner le rayon du cercle extérieur sur lequel les pointes de l'étoile sont disposées
	 * @return Le rayon du cercle extérieur sur lequel les pointes de l'étoile sont disposées
	 */
	public double getRayonExterieur() {
		return rayonExterieur;
	}

	/**
	 * Modifier le rayon du cercle extérieur sur lequel les pointes de l'étoile sont disposées
	 * La géométrie sera recréée suite à ce changement.
	 * @param rayonExterieur Le rayon du cercle extérieur sur lequel les pointes de l'étoile sont disposées
	 */
	public void setRayonExterieur(double rayonExterieur) {
		this.rayonExterieur = rayonExterieur;
		creerLaGeometrie();
	}

	/**
	 * Retourner le rayon du cercle intérieur sur lequel les pointes de l'étoile sont disposées
	 * @return Le rayon du cercle intérieur sur lequel les pointes de l'étoile sont disposées
	 */
	public double getRayonInterieur() {
		return rayonInterieur;
	}

	/**
	 * Modifier le rayon du cercle intérieur sur lequel les pointes de l'étoile sont disposées
	 * La géométrie sera recréée suite à ce changement.
	 * @param rayonExterieur Le rayon du cercle intérieur sur lequel les pointes de l'étoile sont disposées
	 */
	public void setRayonInterieur(double rayonInterieur) {
		this.rayonInterieur = rayonInterieur;
		creerLaGeometrie();
	}


}// fin classe
