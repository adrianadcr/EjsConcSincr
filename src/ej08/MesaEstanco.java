package ej08;

public class MesaEstanco {
	
	private boolean pidiendoAyuda = false;
	private Integer ingredMesa = null;
	private Integer ingredPedido = null;
	private boolean ayudaDada = false;

	public synchronized void dejarIngrediente(int ingred) throws InterruptedException{
		while(ingredMesa != null || pidiendoAyuda) {
			wait();
		}
		
		ingredMesa = ingred;
		System.out.println("El estanquero deja " + nombreIngredientes(ingred) + " en la mesa");
		notifyAll();
		
	}
	
	public synchronized void quieroFumar(int myIngred) throws InterruptedException {
		
		while(ingredMesa == null || myIngred == ingredMesa || pidiendoAyuda ) {
			if(pidiendoAyuda && ingredPedido == myIngred && !ayudaDada) {
				System.out.println("El fumador con " + nombreIngredientes(myIngred) + " para de esperar un momento para prestar ayuda.");
				ayudaDada = true;
				notifyAll();
			}
			wait();
		}
		
		//Coger ingrediente de mesa
		int ingredCogido = ingredMesa;
		ingredMesa = null;
		
		int ingredFalta = 3 - myIngred - ingredCogido;
		System.out.println("El fumador con " + nombreIngredientes(myIngred) + " ha cogido " + nombreIngredientes(ingredCogido) + " de la mesa"
							+ " y pide " + nombreIngredientes(ingredFalta));
		
		
		//Pedir ayuda para el ingred que falta
		pidiendoAyuda = true;
		ingredPedido = ingredFalta;
		ayudaDada = false;
		notifyAll();
		
		while(!ayudaDada) {
			wait();
		}
		System.out.println("El fumador con " + nombreIngredientes(myIngred) + " coge el que le faltaba y fuma.");
		
		pidiendoAyuda = false;
		ingredPedido = null;
		ayudaDada = false;
		notifyAll();
	}
		
	public String nombreIngredientes(int numIngr) {
		if(numIngr == 0) {
			return "tabaco";
		
		} else if(numIngr==1) {
			return "papel";
		
		} else
			return "cerilla";
	}

}
