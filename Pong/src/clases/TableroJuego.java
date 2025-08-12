package clases;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.Font;
import java.util.jar.Attributes.Name;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.awt.BasicStroke;



public class TableroJuego extends JPanel{
	
	Pelota pelota = new Pelota(0, 0);
	Raqueta r1 = new Raqueta(10, 250 + 25);
	Raqueta r2 = new Raqueta(800-35, 250 + 25);
	
	public TableroJuego() {
		
		setBackground(Color.BLACK);
		
	}
	
	
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		g2.setColor(Color.white);
		dibujar(g2);
		dibujarPuntaje(g2);
		actualizar();
		
	}
	
	public void dibujar(Graphics2D g) {
		
		g.fill(pelota.getPelota());
		g.fill(r1.getRaqueta());
		g.fill(r2.getRaqueta());
		
	}
	
	public void actualizar() {
		
		pelota.mover(getBounds(), colision(r1.getRaqueta()), colision(r2.getRaqueta()));
		r1.moverR1(getBounds());
		r2.moverR2(getBounds());
		
	}
	
	public void iterarJuego() {
		
		while(true) {
			
			try {
				repaint();
				Thread.sleep(6); 
			} catch (InterruptedException ex) {
			
				Logger.getLogger(TableroJuego.class.getName()).log(Level.SEVERE, null, ex);
				
			}
		}
		
	}
	
	private boolean colision(Rectangle2D r) {
		
		return pelota.getPelota().intersects(r);
		
	}
	
	private void dibujarPuntaje(Graphics2D g) {
		
		Graphics2D g1=g, g2=g;
		
		Font puntaje = new Font("Arial", Font.BOLD, 30);
		g.setFont(puntaje);
		
		g1.drawString(Integer.toString(pelota.getScore1()), (float) getBounds().getCenterX() - 50, 30);
		g2.drawString(Integer.toString(pelota.getScore2()), (float) getBounds().getCenterX() + 25, 30);
		
		if(pelota.getScore1() == 5) {
			
			g.drawString("GANÓ EL JUGADOR 1", (float) getBounds().getCenterX() - 155, (float) getBounds().getCenterY() - 100 );            
			Pelota.finJuego = true;	
		}
		
		if(pelota.getScore2() == 5) {
			
			g.drawString("GANÓ EL JUGADOR 2", (float) getBounds().getCenterX() - 155, (float) getBounds().getCenterY() - 100 );            
			Pelota.finJuego = true;	
		}
		
		g.setStroke(new BasicStroke(2));
		int mitadX = (int) getBounds().getCenterX();
		g.drawLine(mitadX, 0, mitadX, getHeight());
	}
	
}
