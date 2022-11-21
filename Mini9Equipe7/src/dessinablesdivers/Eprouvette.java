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
		AffineTransform mat = new AffineTransform();
		
		g2d.draw(cercle);
		
		mat.translate(0, hauteur);
		g2d.draw(mat.createTransformedShape(cercle));
		
		g2d.draw(rect1);
		
		g2d.fill(rect2);
		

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
