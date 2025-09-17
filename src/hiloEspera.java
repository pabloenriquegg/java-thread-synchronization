package ejercicio1;

public class hiloEspera {

	public static void main(String[] args) {
		
		 Thread hilo1 = new Thread(() -> {
	            try {
	                System.out.println("Ejecución Hilo 1");
	                Thread.sleep(500); 
	                System.out.println("Se ha creado el Hilo 1 tras esperar 500ms");
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        });
	        
	        Thread hilo2 = new Thread(() -> {
	            try {
	                System.out.println("Ejecución Hilo 2");
	                Thread.sleep(1500);
	                System.out.println("Se ha creado el Hilo 2 tras esperar 1500ms");
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        });

	        Thread hilo3 = new Thread(() -> {
	            try {
	                System.out.println("Ejecución Hilo 3");
	                Thread.sleep(10000); 
	                System.out.println("Se ha creado el Hilo 3 tras esperar 10000ms");
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        });

	        hilo1.start();
	        hilo2.start();
	        hilo3.start();
	}

}
