package ej07;

public class Main {
	
	public static void main(String[] args) {
		
		MesaEstanco mesa = new MesaEstanco();
		
		//activo el hilo del tío del estanco
				new Thread(() -> {
					
					try {
						
						while(true) {
						int falta = (int)(Math.random()*3);
						int comp1 = (falta +1) %3;
						int comp2 = (falta +2)%3;
						
						mesa.dejarIngredientes(comp1, comp2);
						}
					} catch (InterruptedException e) {}			
				}, "Estanquero").start();

	
		//activamos los hilos de los fumadores
		for(int i=0; i<3; i++) {
			final int myIngred = (int)(Math.random()*3);
			new Thread(() -> {
				try {
					
					while(true) {
					mesa.cogerIngredientes(myIngred);
					Thread.sleep(500);
					}
				} catch (InterruptedException e) {}
				
			}, "Fumador " + i).start();
		}
	}
}
