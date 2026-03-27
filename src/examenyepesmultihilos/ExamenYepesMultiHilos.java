/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenyepesmultihilos;

/**
 *
 * @author dam2
 */
public class ExamenYepesMultiHilos {
public static void main(String[] args) {
        Parking parking = new Parking();
        ArrayList<Thread> hilos = new ArrayList<>();

        for (int i = 1; i <= 15; i++) {
            Thread t = new Thread(new Vehiculo(i, "coche", parking));
            hilos.add(t);
            t.start();
        }
        for (int i = 1; i <= 15; i++) {
            Thread t = new Thread(new Vehiculo(i, "moto", parking));
            hilos.add(t);
            t.start();
        }
        for (int i = 1; i <= 10; i++) {
            Thread t = new Thread(new Vehiculo(i, "electrico", parking));
            hilos.add(t);
            t.start();
        }

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
        }

        System.out.println("\n--- PARKING CERRADO ---");
        for (Thread t : hilos) {
            t.interrupt();
        }

        System.out.println("RECAUDACIÓN TOTAL: " + parking.getRecaudacion() + "€");
    }
}