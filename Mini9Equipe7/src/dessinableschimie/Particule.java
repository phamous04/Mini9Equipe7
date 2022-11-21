package dessinableschimie;
import java.awt.Color;

/**
 * Represente une particule qui sera dessinee differemment selon
 * sa nature (proton, electron, neutron) 
 */
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import utilitaires.Dessinable;
import utilitaires.TypeParticule;

public class Particule implements Dessinable {
	//la position est definie par le centre de la particule que l'on doit donner
	private double diametre;
	private double centreX, centreY;
	private TypeParticule type;
	private final double DIAMETRE_DEFAUT = 50;
	private Ellipse2D.Double cercle;
	
	//proportions de la particule qu'occupera le plus/moins
	private final double PROPORTION_HAUT = 0.6; 
	private final double PROPORTION_LARG = 0.1; 
	
	//couleurs par defaut
	private Color couleurFond=Color.white;
	private Color couleurTraits=Color.black;
	private Rectangle2D.Double barre = null;


	/**
	 * Creer une particule 
	 * Note : on aurait pu choisir de specifier le coin superieur gauche
	 * ici le programmeur a choisi de specifier le centre
	 * 
	 * @param centreX La corodonnee en x du centre de la particule
	 * @param centreY La corodonnee en y du centre de la particule
	 * @param diametre Le diametre de la particule
	 * @param type La nature de la particule (proton electron neutron)
	 */
	public Particule(double centreX, double centreY, double diametre, TypeParticule type) {
		this.centreX = centreX;
		this.centreY = centreY;
		this.diametre = diametre;
		this.type = type;
		creerLaGeometrie();
	}
	
	/**
	 * Creer une particule d'un certain diametre par defaut
	 * @param centreX La corodonnee en x du centre de la particule
	 * @param centreY La corodonnee en y du centre de la particule
	 * @param type La nature de la particule (proton electron neutron)
	 */
	public Particule(double centreX, double centreY, TypeParticule type) {
		this.centreX = centreX;
		this.centreY = centreY;
		this.diametre = DIAMETRE_DEFAUT;
		this.type = type;
		creerLaGeometrie();
	}
	
	/**
	 * Méthode privée pour créer la forme de l aparticule
	 * Cette méthode doit être appelée de nouveau chaque fois que sa position ou dimension est modifiée
	 */
	private void creerLaGeometrie() {
		double largRect = diametre*PROPORTION_HAUT;
		double hautRect = diametre*PROPORTION_LARG;
		cercle = new Ellipse2D.Double(centreX-diametre/2, centreY-diametre/2, diametre, diametre); 
		barre =  new Rectangle2D.Double(centreX-largRect/2, centreY-hautRect/2, largRect, hautRect);
	}

	/**
	 * Dessiner la particule.
	 * Cette méthode doit garder le contexte graphique
	 * g2d intacte, car possiblement d'autres 
	 * objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		
		Graphics2D g2dCopy = (Graphics2D)g2d.create();
		//cercle plein	
		g2dCopy.setColor(couleurFond);
		g2dCopy.fill(cercle);
	
		//contour
		g2dCopy.setColor(couleurTraits);
		g2dCopy.draw(cercle);
	
		//dessin des symboles + et -
		if (type == TypeParticule.PROTON || type == TypeParticule.ELECTRON  ) {
			//on dessine le "moins"
			g2dCopy.fill(barre);
			
			if (type == TypeParticule.PROTON ) {
				//on dessine aussi la barre verticale du "plus"
				g2dCopy.rotate(Math.PI/2, centreX, centreY);
				g2dCopy.fill(barre);
			}
		} //fin dessin des symboles	
	}
	
	/**
	 * Retourner une chaine de caractères avec des caractéristiques de la particule
	 * Méthode utile pour débugger.
	 * 
	 * @return Une chaine contenant les caractéristiques de la particule
	 */
	@Override
	public String toString() {
		return ("Particule: Le CENTRE est à (" + centreX + ", " + centreY + "). Type = " + type);
	}

	public Color getCouleurFond() {
		return couleurFond;
	}

	public void setCouleurFond(Color couleurFond) {
		this.couleurFond = couleurFond;
	}

	public double getDiametre() {
		return diametre;
	}

	public void setDiametre(double diametre) {
		this.diametre = diametre;
		creerLaGeometrie();
	}

	public double getCentreX() {
		return centreX;
	}

	public void setCentreX(double centreX) {
		this.centreX = centreX;
		creerLaGeometrie();
	}

	public double getCentreY() {
		return centreY;
	}

	public void setCentreY(double centreY) {
		this.centreY = centreY;
		creerLaGeometrie();
	}
	
	public Color getCouleurTraits() {
		return couleurTraits;
	}

	public void setCouleurTraits(Color couleurTraits) {
		this.couleurTraits = couleurTraits;
	}
	
}
