package dessinablesdivers;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import utilitaires.Dessinable;

public class Eprouvette implements Dessinable {
	private double x, y, largeur, hauteur, niveau;
	private Rectangle2D rect1, rect2;
	private Ellipse2D cercle;
	
	
	
	public Eprouvette(double x, double y, double largeur, double hauteur, double niveau) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.niveau = niveau;
		
		creerLaGeometrie();
	}
	
	private void creerLaGeometrie() {
		
		
		cercle = new Ellipse2D.Double(x, y, largeur, largeur);
		rect1 = new Rectangle2D.Double(x, y, largeur, hauteur);
		
		rect2 = new Rectangle2D.Double(x, y, largeur, hauteur*niveau);
		
	}

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopy = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		
		
		g2d.draw(cercle);
		
		mat.translate(0, hauteur);
		g2dCopy.fill(mat.createTransformedShape(cercle));		
		g2dCopy.fill(mat.createTransformedShape(rect2));
		
		g2dCopy.translate(0, largeur/2);
		g2dCopy.draw(rect1);
	}
	
	public String toString() {
		return ("Éprouvette : le coin est à (" +x+ " , " +y+ "). Sa largeur est de " + largeur + " et sa hauteur est de " + hauteur);
	}
	
	public void setNiveau(double niveau) {
		this.niveau = niveau;
		creerLaGeometrie();
	}
	
	public double getNiveau() {
		return this.niveau;
	}

}
