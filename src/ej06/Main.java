package ej06;

public class Main {
	
	public static void main(String[] args) {
		
		Marmita marmita = new Marmita(5);
		
		new Thread(() -> {
			try {
				while(true) {
					marmita.rellenar();
				}
			} catch (InterruptedException e) {}
		}, "Cocinero").start();
		
		
		for(int i=1; i<=4; i++) {
			new Thread(() -> {
				try {
					while(true) {
						marmita.comer(Thread.currentThread().getName());
						Thread.sleep((long)(Math.random()*2000));
					}
				} catch (InterruptedException e) {}
			}, "Caníbal " + i).start();
		}
	}
}
