package ej05;

public class Main {
	
	public static void main(String[] args) {
		
		MesaFilosofos mesa = new MesaFilosofos(5);
		
		for(int i=1; i<=5; i++) {
			final int idFil = i;
			new Thread(() -> {
				try {
					while(true) {
						System.out.println(Thread.currentThread().getName() + " está pensando mucho. Podría ponerse a trabajar, pero no.");
						Thread.sleep((long)(Math.random()*1000));
						
						System.out.println(Thread.currentThread().getName() + " tiene hambre de pensar pensamientos superfilosóficos, busca tenedores.");
						mesa.cogerTenedor(idFil);
						Thread.sleep((long)(Math.random()*500));
						mesa.dejarTenedor(idFil);
						
					}
					
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}, "El filósofo " + idFil).start();
		}	
	}

}
