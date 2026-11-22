package ej07;

public class MesaEstanco {
	
	private boolean tabaco = false;
	private boolean papel= false;
	private boolean cerilla = false;
	private boolean mesaOcupada = false;
	
	
	//ACCIÓN 1. El estanquero deja en la mesa dos de los tres componentes
	//dependiendo de los que le falten al fumador que entra
	public synchronized void dejarIngredientes(int Ingred1, int Ingred2) throws InterruptedException{
		
		//si la mesa está ocupada con el fumador liándose un cigarro nos esperamos
		while(mesaOcupada) {
			wait();
		}
		
		if(Ingred1 == 0 || Ingred2 == 0) tabaco = true;
		
		if(Ingred1 == 1 || Ingred2 == 1) papel = true;
		
		if(Ingred1 == 2 || Ingred2 == 2) cerilla = true;
		
		mesaOcupada = true;
		System.out.println(">> El estanquero deja en la mesa " + nombreIngredientes(Ingred1) + " y " + nombreIngredientes(Ingred2));
		notifyAll();
	}
	
	public synchronized void cogerIngredientes(int myIngred) throws InterruptedException {
		
		while(!puedoFumar(myIngred)) {
			wait();
		}

		tabaco = false;
		cerilla = false;
		papel= false;
		mesaOcupada = false;
		
		System.out.println("El fumador con " + nombreIngredientes(myIngred) + " coge los que le faltan y fuma");
		notifyAll();
	}
		
	public boolean puedoFumar(int myIngred) {
		if(!mesaOcupada)
		return false;
		//luego en el main haremos que a cada ingrediente se le asocie un número del 
		//0 al 2 porque haremos un Math.random multiplicado por tres para que el programa genere los que tienen
		//cada ingrediente cada aleatoriamente sin orden alguno y de forma infinita
		if(myIngred == 0) //tabaco
		return papel&&cerilla;
		
		if(myIngred==1) //papel
		return tabaco&&cerilla;
		
		if(myIngred==2)//Cerilla
		return tabaco&&papel; 
		
		return false;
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
