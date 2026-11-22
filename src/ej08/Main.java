package ej08;

public class Main {
	public static void main(String[] args) {
		
		MesaEstanco mesa = new MesaEstanco();
	
		new Thread(() -> {
					
			try {
				while(true) {
					int ingred = (int)(Math.random()*3);
					mesa.dejarIngrediente(ingred);
				}
			} catch (InterruptedException e) {}			
		}, "Estanquero").start();

	
		for(int i=0; i<3; i++) {
			final int myIngred = i;
			new Thread(() -> {
				try {
					while(true) {
					mesa.quieroFumar(myIngred);
					Thread.sleep(500);
					}
				} catch (InterruptedException e) {}
				
			}, "Fumador " + i).start();
		}
	}
}
