package clases;

import java.awt.geom.Rectangle2D;
import java.awt.Rectangle;


public class Raqueta {

	private double x, y;
    static final int ANCHO=10, ALTO=70;
	
	public Raqueta(double x, double y) {
		
		this.x=x;
		this.y=y;
		
	}
	
	public Rectangle2D getRaqueta() {
		
		return new Rectangle2D.Double(x, y, ANCHO, ALTO);
		
	}
	
	public void moverR1(Rectangle limites) {
		
		if(EventoTeclado.w && y>limites.getMinY()) {
			
			y-=1.5;
			
		}
		
		if(EventoTeclado.s && y<limites.getMaxY()-ALTO) {
			
			y+=1.5;
		
		}	
		
	}
	
	public void moverR2(Rectangle limites) {
		
		if(EventoTeclado.up && y>limites.getMinY()) {
			
			y-=1.5;
			
		}
		
		if(EventoTeclado.down && y<limites.getMaxY()-ALTO) {
			
			y+=1.5;
		
		}
		
	}
}
