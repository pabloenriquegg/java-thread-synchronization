package ejercicio1;

public class hiloBloqueo {

	private static final Object lock = new Object();

    public static void main(String[] args) {

        Thread hilo1 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Hilo 1 bloqueado. Esperando señal.");
                    lock.wait();
                    System.out.println("Señal recibida en el Hilo 1.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread hilo2 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Hilo 2 bloqueado. Esperando señal.");
                    lock.wait();
                    System.out.println("Señal recibida en el Hilo 2.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread hilo3 = new Thread(() -> {
            try {
                System.out.println("Hilo 3 preparando para enviar señal.");
                Thread.sleep(1000);
                synchronized (lock) {
                    lock.notifyAll();
                    System.out.println("El Hilo 3 envía señales a los hilos bloqueados.");
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }

}
