/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenyepesmultihilos;

import java.util.Random;

/**
 *
 * @author dam2
 */
public class Vehiculo implements Runnable {
    private int id;
    private String tipo;
    private Parking parking;
    private Random random = new Random();

    public Vehiculo(int id, String tipo, Parking parking) {
        this.id = id;
        this.tipo = tipo;
        this.parking = parking;
    }

    @Override
    public void run() {
        try {
            if (tipo.equals("coche")) {
                int tiempo = random.nextInt(4) + 2;
                parking.entrarCoche(id);
                Thread.sleep(tiempo * 1000);
                parking.salirCoche(id, tiempo);
            } 
            else if (tipo.equals("moto")) {
                int tiempo = random.nextInt(3) + 1;
                parking.entrarMoto(id);
                Thread.sleep(tiempo * 1000);
                parking.salirMoto(id, tiempo);
            } 
            else if (tipo.equals("electrico")) {
                int tiempo = random.nextInt(4) + 3;
                int plazaOcupada = parking.entrarElectrico(id);
                Thread.sleep(tiempo * 1000);
                parking.salirElectrico(id, tiempo, plazaOcupada);
            }
        } catch (InterruptedException e) {
        }
    }
}