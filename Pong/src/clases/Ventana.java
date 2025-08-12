package clases;

import javax.swing.JFrame;	

public class Ventana extends JFrame{

	private final int ANCHO=800, ALTO=500;
	private TableroJuego lamina;
	private Hilo hilo;
	public Ventana () {
		
		setTitle("Pong AGIL");
		setSize(ANCHO, ALTO);
		setLocationRelativeTo(null);
		setResizable(false);
		lamina = new TableroJuego();
		add(lamina);
		addKeyListener(new EventoTeclado());
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		hilo = new Hilo(lamina);
		hilo.start();

	}

}
