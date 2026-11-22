package ej09;

public class Main {
	
	public static void main(String[] args) {
		
		Hacienda hacienda = new Hacienda();
		
		//Modelamos a Andrés
		new Thread (() -> {
			try {
				while(true) {
					hacienda.atenderCiudadano();
				}
			}catch (InterruptedException e) {}
			
		}, "Andrés").start();
		
		//Modelamos a los ciudadanos (hacemos 20 como en el ejercicio corregido.
		for(int i=0; i<20; i++) {
			final int id = i;
			new Thread (() -> {
					//para elegir ventanilla al azar hacemos lo siguiente
					if(Math.random() < 0.5) { 
						hacienda.esperarVentanilla1("C" + id);
					} else {
						hacienda.esperarVentanilla2("C" + id);
					}
			
			}).start();
			
			try {
				Thread.sleep(200);
			} catch(InterruptedException e) {}
		}
	}
}
