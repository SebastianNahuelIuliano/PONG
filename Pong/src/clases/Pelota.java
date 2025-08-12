package clases;

import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;

public class Pelota {

	private double x;
	private double y;
	private double dx=1,dy=1;
	private final int ANCHO=20, ALTO=20;
	
	private Integer puntaje1=0, puntaje2=0;
	public static boolean finJuego = false;
	
	private int contadorColisiones = 0;
	private double velocidad = 1;
	
	public Pelota(int x, int y) {
		
		this.x=x;
		this.y=y;
		
	}
	
	public Ellipse2D getPelota() {
		
	    return new Ellipse2D.Double(x - ANCHO/2, y, ANCHO, ALTO);
	
	}
	

	public void mover(Rectangle limites, boolean colisionR1, boolean colisionR2) {
		
		x+=dx*velocidad;
		y+=dy*velocidad;
		
		if(colisionR1) {
			
			dx=-dx;
			x=10+ANCHO;
			contadorColisiones++;
		}
		
		if(colisionR2) {
			
			dx=-dx;
			x=750;
			contadorColisiones++;
		}
		
		if (contadorColisiones == 1 && velocidad < 3) {
			
			velocidad+=0.1;
			contadorColisiones = 0;
		}
		
		
		if(x < limites.getMinX()) {
			
			puntaje2++;
			
			x = (int) limites.getCenterX();
			y = (int) limites.getCenterY();
			dx = -dx;
			velocidad = 1;
			contadorColisiones = 0;
		}
		
		if(x+ANCHO >= limites.getMaxX()) {
			
			puntaje1++;
			
			x = (int) limites.getCenterX();
			y = (int) limites.getCenterY();
			dx = -dx;
			velocidad = 1;
			contadorColisiones = 0;
		}
		
		if(y<limites.getMinY()) {
			
			y = (int) limites.getMinY();
			dy = -dy;
		}
		
		if(y+ALTO >= limites.getMaxY()) {
			
			y = (int) (limites.getMaxY() - ALTO);
			
			dy = -dy;
		}
	}

	
	

		public int getScore1() {
			
			return puntaje1;
			
		}
		
		public int getScore2() {
			
			return puntaje2;
			
		}
		
	}
	

