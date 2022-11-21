
package application;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * Application permettant de dessiner un atome d'un numero atomique choisi
 * par l'utilisateur
 * 
 * @author Caroline Houle
 */

public class Application extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Scene scene;
	private JSpinner spnNoAtomique;
	private JSpinner spnNbNeutrons;
	private JCheckBox chckbxPermettreDeVarier;

	/**
	 * Demarrage de l'application
	 * @param args Parametres servant a l'echande d'information entre applications (ignoré)
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Application frame = new Application();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Creer l'interface graphique de l'application
	 * Ceci inclut l'ajout d'une instance d'une zone de dessin sur laquelle un
	 * atome est dessiné
	 */
	public Application() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 786, 599);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		scene = new Scene();
		scene.setBackground(new Color(128, 128, 128));
		scene.setBounds(329, 53, 419, 496);
		contentPane.add(scene);
		
		JLabel lblTitre = new JLabel("Dessin d'un atome (num\u00E9ro atomique <= 18)");
		lblTitre.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitre.setForeground(Color.BLACK);
		lblTitre.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitre.setBounds(244, 20, 553, 22);
		contentPane.add(lblTitre);
		
		spnNoAtomique = new JSpinner();
		spnNoAtomique.setModel(new SpinnerNumberModel(1, 0, 18, 1));
		spnNoAtomique.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent arg0) {
				//debut
				if (!chckbxPermettreDeVarier.isSelected()) {
					//on ajuste les neutrons pour qu'ils soient égaux aux protons et electrons
					spnNbNeutrons.setValue((int)spnNoAtomique.getValue());
				}
				scene.setNoAtomique((int)spnNoAtomique.getValue());
				//fin
			}
		});
		spnNoAtomique.setFont(new Font("Tahoma", Font.PLAIN, 14));
		spnNoAtomique.setBounds(188, 146, 77, 33);
		contentPane.add(spnNoAtomique);
		
		JLabel lblNombreDeProtons = new JLabel("Caract\u00E9ristiques de l'atome \u00E0 repr\u00E9senter:");
		lblNombreDeProtons.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNombreDeProtons.setBounds(25, 69, 282, 22);
		contentPane.add(lblNombreDeProtons);
		
		JLabel lblNewLabel = new JLabel("Nombre de neutrons:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel.setBounds(25, 229, 148, 22);
		contentPane.add(lblNewLabel);
		
		JLabel lblnumroAtomique = new JLabel("Num\u00E9ro atomique:");
		lblnumroAtomique.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblnumroAtomique.setBounds(25, 126, 196, 24);
		contentPane.add(lblnumroAtomique);
		
		JLabel lblnombreProtons = new JLabel("(=nombre de protons)");
		lblnombreProtons.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblnombreProtons.setBounds(25, 150, 196, 24);
		contentPane.add(lblnombreProtons);
		
		JLabel lblnombrelectrons = new JLabel("(=nombre d'\u00E9lectrons)");
		lblnombrelectrons.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblnombrelectrons.setBounds(25, 175, 196, 24);
		contentPane.add(lblnombrelectrons);
		
		spnNbNeutrons = new JSpinner();
		spnNbNeutrons.setEnabled(false);
		spnNbNeutrons.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				//debut
				scene.setNbNeutrons((int)spnNbNeutrons.getValue());
				//fin
			}
		});
		spnNbNeutrons.setModel(new SpinnerNumberModel(1, 0, 110, 1));
		spnNbNeutrons.setFont(new Font("Tahoma", Font.PLAIN, 14));
		spnNbNeutrons.setBounds(188, 224, 77, 33);
		contentPane.add(spnNbNeutrons);
		
		chckbxPermettreDeVarier = new JCheckBox("Permettre de changer le nb de neutrons");
		chckbxPermettreDeVarier.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				spnNbNeutrons.setEnabled(chckbxPermettreDeVarier.isSelected());
			}
		});
		chckbxPermettreDeVarier.setFont(new Font("Tahoma", Font.PLAIN, 12));
		chckbxPermettreDeVarier.setBounds(25, 264, 282, 23);
		contentPane.add(chckbxPermettreDeVarier);;

	}
	
}//fin classe
