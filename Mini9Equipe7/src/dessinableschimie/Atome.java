package dessinableschimie;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import utilitaires.Dessinable;
import utilitaires.TypeParticule;

/**
 * Represente un atome, qui sera constitue de plusieurs particules et d'orbites
 */

public class Atome implements Dessinable {
	/* structures de donnees */
	private ArrayList<Particule> protons;
	private ArrayList<Particule> neutrons;
	private ArrayList<Particule> electrons;
	private ArrayList<Orbite> orbites;
	ArrayList<Dessinable> fourreTout = new ArrayList<Dessinable>();

	private int nbProtons, nbElectrons, nbNeutrons, noAtomique, nbOrbites = 3;
	private double centreX, centreY;
	private int nbElecParOrbite[]; // pour stocker le nombre d'electrons par orbite, max 3 orbites

	/* tailles pour le dessin */
	private double diametreNoyau = 50; // diametre du noyau, region centrale ou les protons et neutrons seront
	private static final double DIST_ENTRE_ORB_DEFAUT = 35;
	private double distEntreOrbites = DIST_ENTRE_ORB_DEFAUT; // distance entre les orbites

	private double diamPN = 40; // diametre des protons et neutrons
	private double diamE = 28; // diametre des electrons
	private double variationMaxProtons = 18; // variation de position maximale d'un proton par rapport au centre de
												// l'atome
	private double variationMaxNeutrons = 26; // variation de position maximale d'un proton par rapport au centre de
												// l'atome

	/**
	 * Creer un atome
	 * 
	 * @param noAtomique Le numero atomtique de l'atome
	 * @param nbNeutrons Le nombre de neutrons
	 * @param centreX    La coordonnee en x du centre de l'atome
	 * @param centreY    La coordonnee en y du centre de l'atome
	 */
	public Atome(int noAtomique, int nbNeutrons, double centreX, double centreY) {
		this.noAtomique = noAtomique;
		this.nbProtons = this.nbElectrons = noAtomique;
		this.nbNeutrons = nbNeutrons;
		this.centreX = centreX;
		this.centreY = centreY;

		calculerNbElectronsParOrbite();
		creerOrbitesEtElectrons();
		creerProtonsEtNeutrons();
		

	} // fin constructeur

	/**
	 * Calculer le nombre d'electrons par orbite Cette methode permet un maximum de
	 * 18 electrons
	 */
	private void calculerNbElectronsParOrbite() {
		nbElecParOrbite = new int[nbOrbites];
		/* cette classe ne supporte que des atomes avec un maximum de 18 electrons!!! */
		/*
		 * selon Bohr il y a maximum de 2 electrons dans le premier orbite, 8 dans le
		 * deuxieme, et 8 dans le troisieme
		 */
		nbElecParOrbite[0] = Math.min(2, nbElectrons);
		if (nbElectrons > 2)
			nbElecParOrbite[1] = Math.min(8, nbElectrons - 2);
		if (nbElectrons > 10)
			nbElecParOrbite[2] = nbElectrons - 10;
	} // fin calculerNbElectronsParOrbite

	/**
	 * Creer les protons et les neutrons et les placer dans deux collections
	 * distinctes
	 */
	private void creerProtonsEtNeutrons() {
		neutrons = new ArrayList<Particule>();
		for (int k = 0; k < nbNeutrons; k++) {
			// calcul d'un petit deplacement aleatoire pour positionner les neutrons en
			// "tas" autour du centre
			double aleatX = -variationMaxNeutrons + Math.random() * 2 * variationMaxNeutrons;
			double aleatY = -variationMaxNeutrons + Math.random() * 2 * variationMaxNeutrons;
			Particule p = new Particule(centreX + aleatX, centreY + aleatY, diamPN, TypeParticule.NEUTRON);
			p.setCouleurFond(Color.lightGray);
			fourreTout.add(p);
		}

		protons = new ArrayList<Particule>();
		for (int k = 0; k < nbProtons; k++) {
			// calcul d'un petit deplacement aleatoire pour positionner les protons en "tas"
			// autour du centre
			double aleatX = -variationMaxProtons + Math.random() * 2 * variationMaxProtons;
			double aleatY = -variationMaxProtons + Math.random() * 2 * variationMaxProtons;
			Particule p = new Particule(centreX + aleatX, centreY + aleatY, diamPN, TypeParticule.PROTON);
			p.setCouleurFond(Color.magenta);
			fourreTout.add(p);
		}
	}// fin creerProtonsEtNeutrons

	/**
	 * Creer les orbites et les electrons et les placer dans deux collections
	 * distinctes
	 */
	private void creerOrbitesEtElectrons() {
		fourreTout = new ArrayList<Dessinable>();
		orbites = new ArrayList<Orbite>();
		for (int k = 0; k < nbOrbites; k++) {
			double d = 2 * (diametreNoyau + (k + 1) * distEntreOrbites);
			fourreTout.add(new Orbite(centreX, centreY, d));
		}

		electrons = new ArrayList<Particule>();
		for (int k = 0; k < nbElecParOrbite.length; k++) {
			int nbPourCetOrbite = nbElecParOrbite[k];
			for (int j = 0; j < nbPourCetOrbite; j++) {
				// on doit calculer la rotation soi-même : g2d.rotate aurait tourné le "moins"
				// sur l'electron
				double posX = centreX
						+ (diametreNoyau + (k + 1) * (distEntreOrbites)) * Math.cos(j * 2 * Math.PI / nbPourCetOrbite);
				double posY = centreY
						+ (diametreNoyau + (k + 1) * (distEntreOrbites)) * Math.sin(j * 2 * Math.PI / nbPourCetOrbite);
				Particule p = new Particule(posX, posY, diamE, TypeParticule.ELECTRON);
				p.setCouleurFond(Color.yellow);
				fourreTout.add(p);
			}
		}
	}// fin creerOrbitesEtElectrons

	/**
	 * Dessiner l'atome. Cette méthode doit garder le contexte graphique g2d
	 * intacte, car possiblement d'autres objets l'utiliseront par la suite.
	 * 
	 * @param g2d Le contexte graphique du composant sur lequel on dessine
	 */
	@Override
	public void dessiner(Graphics2D g2d) {

		for (Dessinable d : fourreTout)
			d.dessiner(g2d);
		/*for (Orbite p : orbites) {
			p.dessiner(g2d);
		}

		for (Particule p : neutrons) {
			p.dessiner(g2d);
		}

		for (Particule p : protons) {
			p.dessiner(g2d);
		}

		for (Particule p : electrons) {
			p.dessiner(g2d);
		}*/

	}// fin dessiner

	/**
	 * Retourner une chaine de caractères avec des caractéristiques de l'atome
	 * Méthode utile pour débugger.
	 * 
	 * @return Une chaine contenant les caractéristiques de la particule
	 */
	@Override
	public String toString() {
		return ("Atome: son CENTRE est à (" + centreX + ", " + centreY + "). no atomique= " + noAtomique
				+ " nb neutrons = " + nbNeutrons);
	}

} // fin classe
