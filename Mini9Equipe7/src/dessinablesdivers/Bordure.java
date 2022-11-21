package dessinablesdivers;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import utilitaires.Dessinable;

public class Bordure implements Dessinable {
	private double xPos, yPos, width, height;
	private int nbRepetitions;
	

	private ArrayList<Dessinable> elements;
	
	public Bordure(double x, double y, double width, double height, int nbRepetitions) {
		this.xPos = x;
		this.yPos = y;
		this.width = width;
		this.height = height;
		this.nbRepetitions = nbRepetitions;
		creerLaGeometrie();
	}
	
	private void creerLaGeometrie() {
		elements = new ArrayList<Dessinable>();
		double elemetsWidth = width / nbRepetitions;
		for (int i = 0; i < nbRepetitions; i++) {
			elements.add(new Maison(xPos + elemetsWidth * (i * 2), yPos, elemetsWidth, height, Color.black, Color.black));
			elements.add(new Sapin(xPos + elemetsWidth * ((double)(i * 2) + 1.25), yPos, elemetsWidth / 2.0, height));
		}
	}
	
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopy = (Graphics2D)g2d.create();
		g2dCopy.setColor(Color.black);
		for (Dessinable d : elements)
			d.dessiner(g2dCopy);

	}
	
	public int getNbRepetitions() {
		return nbRepetitions;
	}

	public void setNbRepetitions(int nbRepetitions) {
		this.nbRepetitions = nbRepetitions;
	}
	
	@Override
	public String toString() {
		return "Bordure [xPos=" + xPos + ", yPos=" + yPos + ", width=" + width + ", height=" + height
				+ ", nbRepetitions=" + nbRepetitions + "]";
	}

}
