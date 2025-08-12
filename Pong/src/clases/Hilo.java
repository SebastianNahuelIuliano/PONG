package clases;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Hilo extends Thread{

	TableroJuego lamina;
	
	public Hilo(TableroJuego lamina) {
		
		this.lamina = lamina;
		
	}
	
	public void run() {
		
		while(!Pelota.finJuego) {
			
			lamina.repaint();
			
			try {
				Thread.sleep(3);
			} catch (InterruptedException ex) {
				
				Logger.getLogger(Hilo.class.getName()).log(Level.SEVERE, null, ex);
			}
			
			
		}	
		
	}
	
}
