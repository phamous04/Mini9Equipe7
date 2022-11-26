package dessinablesdivers;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import utilitaires.Dessinable;

/**
 * Representation d'une bordure de sapin et de maison
 * 
 * @author Natael Lavoie
 */
public class Bordure implements Dessinable {
	/** la position et les dimensins de la bordure */
	private double xPos, yPos, width, height;
	/** le nombre de repetitions d'une maison et d'un sapin */
	private int nbRepetitions;
	/** un array des elements a dessiner */
	private ArrayList<Dessinable> elements;

	/**
	 * Construire une bordure avec la position, les dimensions et le nombre de
	 * répétitions d'une maison et d'un sapin
	 * 
	 * @param x             la position en x
	 * @param y             la position en y
	 * @param width         la largeur
	 * @param height        la heuteur
	 * @param nbRepetitions le nombres de répétitions
	 */
	public Bordure(double x, double y, double width, double height, int nbRepetitions) {
		this.xPos = x;
		this.yPos = y;
		this.width = width;
		this.height = height;
		this.nbRepetitions = nbRepetitions;
		creerLaGeometrie();
	}

	/**
	 * creer les elements a dessiner
	 */
	private void creerLaGeometrie() {
		elements = new ArrayList<Dessinable>();
		double elemetsWidth = width / nbRepetitions;
		for (int i = 0; i < nbRepetitions; i++) {
			elements.add(
					new Maison(xPos + elemetsWidth * (i * 2), yPos, elemetsWidth, height, Color.black, Color.black));
			elements.add(new Sapin(xPos + elemetsWidth * ((double) (i * 2) + 1.25), yPos, elemetsWidth / 2.0, height));
		}
	}

	/**
	 * Dessiner la bordure Cette méthode doit garder le contexte graphique g2d
	 * intacte, car possiblement d'autres objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopy = (Graphics2D) g2d.create();
		g2dCopy.setColor(Color.black);
		for (Dessinable d : elements)
			d.dessiner(g2dCopy);

	}

	/**
	 * Permet d'acceder au nombre de répétitions actuelle
	 * 
	 * @return le nombres de répétitions actuelle
	 */
	public int getNbRepetitions() {
		return nbRepetitions;
	}

	/**
	 * Permet de modifier le nombre de répétitions
	 * 
	 * @param nbRepetitions le nouveau nombre de répétitions
	 */
	public void setNbRepetitions(int nbRepetitions) {
		this.nbRepetitions = nbRepetitions;
		creerLaGeometrie();
	}

	/**
	 * Permet de former une chaine de character avec la position, la largeur et le
	 * nombre de répétitions
	 */
	@Override
	public String toString() {
		return "Bordure [xPos=" + xPos + ", yPos=" + yPos + ", largeur=" + width + ", hauteur=" + height
				+ ", repetitions=" + nbRepetitions + "]";
	}

}
