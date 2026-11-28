package ej10;

public class ControladorCoches {
	
	private int pesoPuente = 0;
	private int cochesPuente = 0;
	private int pesoTope = 15000;
	private int cochesTope = 10;
	private int ambulanciasEsperando = 0;
	
	public synchronized void entrarPuente(int peso, boolean ambulancia) throws InterruptedException {
		
		//CONDICIÓN DE ENTRADA
		while(peso > pesoTope || cochesPuente >= cochesTope) {
			wait();
		}
		
		
		
		
		
		
	}
	
	public synchronized void salirPuente(int peso) {
		
	}
	
	
}
