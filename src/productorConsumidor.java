package ejercicio1;

import java.util.LinkedList;
import java.util.Queue;

public class productorConsumidor {

    private static final int TAMANO_BUFFER = 10;
    private static final int NUM_NUMEROS = 20;
    private static Queue<Integer> buffer = new LinkedList<>();
    private static int sumaTotal = 0;
    private static int contador = 0;

    public static void main(String[] args) {
        Thread productor = new Thread(new Productor());
        Thread consumidorSuma = new Thread(new ConsumidorSuma());
        Thread consumidorMedia = new Thread(new ConsumidorMedia());

        productor.start();
        consumidorSuma.start();
        consumidorMedia.start();
    }

    static class Productor implements Runnable {
        public void run() {
            for (int i = 0; i < NUM_NUMEROS; i++) {
                synchronized (buffer) {
                    while (buffer.size() == TAMANO_BUFFER) {
                        try {
                            buffer.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    int numero = (int) (Math.random() * 100) + 1;
                    buffer.add(numero);
                    System.out.println("Productor generó: " + numero);
                    buffer.notifyAll();
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    static class ConsumidorSuma implements Runnable {
        public void run() {
            while (true) {
                synchronized (buffer) {
                    while (buffer.isEmpty()) {
                        try {
                            buffer.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    int numero = buffer.poll();
                    sumaTotal += numero;
                    contador++;
                    System.out.println("Consumidor suma: " + sumaTotal);
                    buffer.notifyAll();
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    static class ConsumidorMedia implements Runnable {
        public void run() {
            while (true) {
                synchronized (buffer) {
                    if (contador > 0) {
                        double media = (double) sumaTotal / contador;
                        System.out.println("Media actual: " + String.format("%.2f", media));
                    }
                }
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
