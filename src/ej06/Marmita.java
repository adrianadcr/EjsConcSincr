package ej06;

public class Marmita {
	
	private int raciones;
	private int capacidad_max;
	private boolean cocineroAvisado;
	private String canibalAvisador;
	
	public Marmita(int capacidad) {
		this.capacidad_max = capacidad;
		this.raciones = capacidad;
	}
	
	public synchronized void comer(String nombreCanibal) throws InterruptedException{
		
		while(raciones == 0 || canibalAvisador == null && !canibalAvisador.equals(nombreCanibal) ) {
			if(!cocineroAvisado && raciones == 0) {
				System.out.println("El caníbal " + nombreCanibal + " ve la marmita vacía y avisa al cocinero");
				cocineroAvisado = true;
				canibalAvisador = nombreCanibal;
				notifyAll();
			}
			System.out.println("El caníbal " + nombreCanibal + " espera comida.");
			wait();
		}
		
		if(nombreCanibal.equals(canibalAvisador)) {
			canibalAvisador = null;
		}
		raciones--;
		System.out.println("El caníbal " + nombreCanibal + " empieza a comer.");
		notifyAll();
	}
	
	public void rellenar() throws InterruptedException {
		synchronized(this) {
			while(raciones > 0 || !cocineroAvisado) {
				wait();
			}
			System.out.println("El cocinero está cocinando...");
		}
		
		//Vale en la respuesta ponemos un synchronized this 
		//porque si no bloqueamos a los canibales que están comiendo
		Thread.sleep(1000); 
		
		synchronized(this) {
			raciones = capacidad_max;
			cocineroAvisado=false;
			System.out.println("El cocinero ha llenado el cuenco.");
			notifyAll();
		}
	}
}
