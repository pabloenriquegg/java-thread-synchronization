package ejercicio1;

public class hiloRunnable {

	public static void main(String[] args) {
		Runnable runnable1 = () -> {
            long timestamp = System.currentTimeMillis();
            System.out.println("Hilo 1 creado. Timestamp: " + timestamp);
        };

        Runnable runnable2 = () -> {
            long timestamp = System.currentTimeMillis();
            System.out.println("Hilo 2 creado. Timestamp: " + timestamp);
        };

        Runnable runnable3 = () -> {
            long timestamp = System.currentTimeMillis();
            System.out.println("Hilo 3 creado. Timestamp: " + timestamp);
        };

        Thread hilo1 = new Thread(runnable1);
        Thread hilo2 = new Thread(runnable2);
        Thread hilo3 = new Thread(runnable3);

        hilo1.start();
        hilo2.start();
        hilo3.start();

	}

}
