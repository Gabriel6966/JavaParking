/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenyepesmultihilos;

/**
 *
 * @author dam2
 */
public class Parking {
    private int plazasCoche = 10;
    private int plazasMoto = 10;
    private int plazasElectrico = 5;
    private double recaudacionTotal = 0;

    public synchronized void entrarCoche(int id) throws InterruptedException {
        while (plazasCoche == 0) { wait(); }
        plazasCoche--;
        System.out.println("Coche " + id + " entra en plaza COCHE. Disponibles: " + plazasCoche);
    }

    public synchronized void salirCoche(int id, int tiempo) {
        plazasCoche++;
        double coste = tiempo * 2;
        recaudacionTotal += coste;
        System.out.println("Coche " + id + " sale. Pagó: " + coste + "€. Plazas coche: " + plazasCoche);
        notifyAll();
    }

    public synchronized void entrarMoto(int id) throws InterruptedException {
        while (plazasMoto == 0) { wait(); }
        plazasMoto--;
        System.out.println("Moto " + id + " entra en plaza MOTO. Disponibles: " + plazasMoto);
    }

    public synchronized void salirMoto(int id, int tiempo) {
        plazasMoto++;
        double coste = tiempo * 1;
        recaudacionTotal += coste;
        System.out.println("Moto " + id + " sale. Pagó: " + coste + "€. Plazas moto: " + plazasMoto);
        notifyAll();
    }

    public synchronized int entrarElectrico(int id) throws InterruptedException {
        while (plazasElectrico == 0 && plazasCoche == 0) { wait(); }
        if (plazasElectrico > 0) {
            plazasElectrico--;
            System.out.println("Vehículo Eléctrico " + id + " ocupa plaza ELÉCTRICA. Quedan: " + plazasElectrico);
            return 1;
        } else {
            plazasCoche--;
            System.out.println("Vehículo Eléctrico " + id + " ocupa plaza COCHE (sin carga). Quedan: " + plazasCoche);
            return 2;
        }
    }

    public synchronized void salirElectrico(int id, int tiempo, int tipoPlaza) {
        double coste;
        if (tipoPlaza == 1) {
            plazasElectrico++;
            coste = tiempo * 3;
        } else {
            plazasCoche++;
            coste = tiempo * 2;
        }
        recaudacionTotal += coste;
        System.out.println("Vehículo Eléctrico " + id + " sale. Pagó: " + coste + "€. Plazas EV: " + plazasElectrico);
        notifyAll();
    }

    public synchronized double getRecaudacion() {
        return recaudacionTotal;
    }
}