package dessinablesdivers;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;

import utilitaires.Dessinable;

/**
 * La classe Maison est un exemple d'objet dessinable composé de deux formes.
 * L'utilisateur specifie les couleurs des deux formes dans le constructeur.
 * 
 * @author Caroline Houle
 *
 */
public class Maison implements Dessinable {
	private double x, y;
	private double largeur, hauteur;
	private Rectangle2D.Double lesMurs;
	private Path2D.Double leToit;
	private Color couleurDesMurs, couleurDuToit;
	private final double PROPORTION_MURS = 2.0/3.0; //donne un bel effet, donc 1/3 de la hauteur sera pour le toit


	/**
	 * Contruire une maison en spécifiant les dimensions de son rectangle englobant imaginaire.
	 * On décide que le toit occupera 1/3 de la hauteur de la maison, les murs 2/3 (fixe)
	 *  
	 * @param x Le x du coin supérieur-gauche du rectangle qui englobe la maison
	 * @param y Le y du coin supérieur-gauche du rectangle qui englobe la maison
	 * @param largeur La largeur de la maison (et de la base du toit)
	 * @param hauteur La hauteur totale de la maison (incluant murs et toit) 
	 */
	public Maison(double x, double y, double largeur, double hauteur, Color couleurDesMurs, Color couleurDuToit) {
		//on mémorise les caractéristique de la maison dans son ensemble
		this.x = x;
		this.y = y;
		this.largeur= largeur;
		this.hauteur = hauteur; //ceci comprend les murs et le toit!
		
		this.couleurDesMurs = couleurDesMurs;
		this.couleurDuToit = couleurDuToit;
		
		creerLaGeometrie();
	} //fin constructeur

	
	/**
	 * Méthode privée pour créer les formes qui composent la maison
	 * Cette méthode doit être appelée de nouveau chaque fois que sa position ou dimension est modifiée
	 */
	private void creerLaGeometrie() {
		
		//calculer les dimensions qui dépendent des caractéristiques données à la maison dans son ensemble
		double hauteurMurs =  hauteur*PROPORTION_MURS; 
		double hauteurToit = hauteur - hauteurMurs;
		double posYMurs = y + hauteurToit; 
		double posXPignonToit = x + largeur/2; 
		
		//la maison est faite d'un rectangle surmonté d'un triangle
		lesMurs = new Rectangle2D.Double(x, posYMurs, largeur, hauteurMurs);
		leToit = new Path2D.Double();
		leToit.moveTo(x, posYMurs);
		leToit.lineTo(posXPignonToit, y);
		leToit.lineTo(x+largeur, posYMurs);
		leToit.closePath();
	}

	/**
	 * Dessiner la maison.
	 * Cette méthode doit garder le contexte graphique g2d intacte, car possiblement d'autres 
	 * objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	public void dessiner(Graphics2D g2d) {

		Graphics2D g2dPrive = (Graphics2D) g2d.create();

		g2dPrive.setColor(couleurDesMurs);
		g2dPrive.fill(lesMurs);
		g2dPrive.setColor(couleurDuToit);
		g2dPrive.fill(leToit);
		
	}
	
	/**
	 * Retourner une chaine de caractères avec les caractéristiques de la maison
	 * Méthode utile pour débugger.
	 * 
	 * @return Une chaine contenant la position et les dimensions de la maison
	 */
	@Override
	public String toString() {
		return ("Maison: Le coin est à (" + x + ", " + y + "). Sa largeur est de " + largeur + " et sa hauteur (incluant le toit) est de " + hauteur);
	}

	/**
	 * Modifier les coordonnées du coin supérieur-gauche du rectangle qui englobe la maison
	 * La géométrie sera recréée suite à ce changement.
	 * @param x La nouvelle coordonnée en X du coin supérieur-gauche du rectangle qui englobe la maison
	 * @param y La nouvelle coordonnée en Y du coin supérieur-gauche du rectangle qui englobe la maison
	 */
	public void setXY(double x, double y) {
		this.x = x;
		this.y = y;
		creerLaGeometrie();
	}

	/**
	 * Retourner la coordonnée en X du coin supérieur-gauche du rectangle qui entoure la maison
	 * @return La corodonnée en X du coin supérieur-gauche du rectangle qui entoure la maison
	 */
	public double getX() {
		return x;
	}

	/**
	 * Modifier la coordonnée en X du coin supérieur-gauche du rectangle qui englobe la maison
	 *  La géométrie sera recréée suite à ce changement.
	 * @param x La nouvelle coordonnée en X du coin supérieur-gauche du rectangle qui englobe la maison
	 */
	public void setX(double x) {
		this.x = x;
		creerLaGeometrie();
	}

	/**
	 * Retourne la coordonnée en Y du coin supérieur-gauche du rectangle qui englobe la maison
	 * @return La coordonnée en Y du coin supérieur-gauche du rectangle qui englobe la maison
	 */
	public double getY() {
		return y;
	}

	/**
	 * Modifier la coordonnée en Y du coin supérieur-gauche du rectangle qui englobe la maison
	 * La géométrie sera recréée suite à ce changement.
	 * @param y La nouvelle coordonnée en Y du coin supérieur-gauche du rectangle qui englobe la maison
	 */
	public void setY(double y) {
		this.y = y;
		creerLaGeometrie();
	}

	/**
	 * Retourne la largeur de la maison
	 * @return La largeur de la maison
	 */
	public double getLargeur() {
		return largeur;
	}

	/**
	 * Modifier la largeur de la maison
	 * La géométrie sera recréée suite à ce changement.
	 * @param largeur La nouvelle largeur de la maison
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
		creerLaGeometrie();
	}

	/**
	 * Retourner la hauteur de la maison
	 * @return La hauteur de la maison
	 */
	public double getHauteur() {
		return hauteur;
	}

	/**
	 * Modifier la hauteur de la maison
	 * La géométrie sera recréée suite à ce changement.
	 * @param hauteur La nouvelle hauteur de la maison
	 */
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
		creerLaGeometrie();
	}

	/**
	 * Retourner la couleur des murs
	 * @return La couleur des murs
	 */
	public Color getCouleurDesMurs() {
		return couleurDesMurs;
	}

	/**
	 * Modifier la couleur des murs
	 * @param couleurDesMurs La nouvelle couleur des murs
	 */
	public void setCouleurDesMurs(Color couleurDesMurs) {
		this.couleurDesMurs = couleurDesMurs;
	}

	/**
	 * Retourner la couleur du toit
	 * @return La couleur du toit
	 */
	public Color getCouleurDuToit() {
		return couleurDuToit;
	}

	/**
	 * Modifier la couleur du toit
	 * @param couleurDuToit La nouvelle couleur du toit
	 */
	public void setCouleurDuToit(Color couleurDuToit) {
		this.couleurDuToit = couleurDuToit;
	}

	/**
	 * Deplace la maison en x et recree sa gemetrie au nouvel emplacement
	 * @param deplacement Quantite de deplacement a appliquer en x
	 */
	public void avancerX(double deplacement) {
		this.x += 	deplacement;
		creerLaGeometrie();
	}


}
