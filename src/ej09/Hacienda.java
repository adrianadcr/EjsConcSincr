package ej09;

import java.util.LinkedList;
import java.util.Queue;


//hay gente esperando en la ventanilla = ejercicio de COLAS (Queues)
public class Hacienda {
	
	private int atendiendoVentanilla = 0;
	private Queue<Thread> colaV1 = new LinkedList<>();
	private Queue<Thread> colaV2 = new LinkedList<>();
	private boolean servicioTerminado =  false;
	
	
	//Cuando ciudadano quiere esperar en la Ventanilla 1
	//Cada ciudadano que quiere acceder lo ejecuta 1 vez
	public synchronized void esperarVentanilla1(String id) {
		
		//El ciudadano llega y se pone a la cola
		Thread actual = Thread.currentThread();
		colaV1.add(actual);
		System.out.println("El ciudadano " + id + " se pone a la cola de la ventanilla 1.");
		notifyAll();
		
		try {
			
			while(colaV1.peek() != actual ||  atendiendoVentanilla != 1) {
				wait();
			}
			
			System.out.println("El ciudadano " + id + " está siendo atendido en la ventanilla 1.");
			
			while(!servicioTerminado) {
				wait();
			}
						
			colaV1.poll();
			atendiendoVentanilla = 0;
			servicioTerminado = false;
			
			System.out.println("El ciudadano " + id + " sale de la cola y de Hacienda.");
			notifyAll();
			
		} catch (InterruptedException e) {
			colaV1.remove(actual);
			notifyAll();
		}
		
	}
	
	//Cuando ciudadano quiere esperar en la Ventanilla 2
	//Cada ciudadano que quiere acceder lo ejecuta 1 vez
	public synchronized void esperarVentanilla2(String id) {
		
		//El ciudadano llega y se pone a la cola
		Thread actual = Thread.currentThread();
		colaV2.add(actual);
		System.out.println("El ciudadano " + id + " se pone a la cola de la ventanilla 2.");
		notifyAll();
		
		try {
			
			while(colaV2.peek() != actual || atendiendoVentanilla != 2) {
				wait();
			}
			
			System.out.println("El ciudadano " + id + " está siendo atendido en la ventanilla 2.");
			
			while(!servicioTerminado) {
				wait();
			}
			
			colaV2.poll();
			atendiendoVentanilla = 0;
			servicioTerminado=false;
			
			System.out.println("El ciudadano " + id + " sale de la cola y de Hacienda.");
			notifyAll();
			
			
		} catch (InterruptedException e) {
			colaV2.remove(actual);
			notifyAll();
		}
		
	}
	
	//Cuando Andrés Trozado va a atender a un ciudadano
	//Ejecutado continuamente
	public void atenderCiudadano() throws InterruptedException {
		
		synchronized(this) {
			while(colaV1.isEmpty() && colaV2.isEmpty()) {
			System.out.println("No hay nadie en la cola y Andrés se duerme");
			wait();
		}
		
		if((colaV1.size() >= colaV2.size())) {
			atendiendoVentanilla = 1;	
			System.out.println("Andrés atiende en la ventanilla 1.");
			
		} else {
			atendiendoVentanilla = 2;
			System.out.println("Andrés atiende en la ventanilla 2.");
		}
			notifyAll();
		}
		
		//Esto es el trabajo, pero fuera del monitor para no bloquear a todo el mundo
		Thread.sleep((long) (Math.random() * 500));
		
		synchronized(this) {
			servicioTerminado = true;
			//Aquí notificamos al ciudadano para que se vaya(porque antes
			//estaba esperando/dormido)
			notifyAll();
			
			//Aquí esperamos a que se vaya bien antes de terminar con el proceso.
			while(atendiendoVentanilla != 0) {
				wait();
			}
		}
	}
}
