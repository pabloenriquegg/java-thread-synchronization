package ejercicio1;

public class hilosTimestamp {

	 public static void main(String[] args) {
	        
	        for (int i = 1; i <= 10; i++) {
	            final int idHilo = i; 
	            Thread thread = new Thread(() -> {
	                long timestamp = System.currentTimeMillis();
	                System.out.println("Hilo " + idHilo + " creado en timestamp: " + timestamp);
	            });
	            thread.start(); 
	        }
	}

}
