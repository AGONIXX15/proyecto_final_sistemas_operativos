import java.util.LinkedList;
import java.util.Queue;

public class ControladorTrafico {

    private final Queue<Integer> colaNorte = new LinkedList<>();
    private final Queue<Integer> colaSur = new LinkedList<>();

    private Direccion direccionActual = Direccion.NORTE;
    private int dronesCruzando = 0;

    public synchronized void solicitarPaso(int id, Direccion dir)
            throws InterruptedException {

        Queue<Integer> cola = (dir == Direccion.NORTE) ? colaNorte : colaSur;
        cola.add(id);
        System.out.printf("cola sur: %s, cola norte: %s\n", colaNorte, colaSur);
        while (dir != direccionActual || cola.peek() != id) {
            System.out.printf("Drone %d esperando (%s)\n", id, dir);
            wait();
        }

        cola.poll();
        dronesCruzando++;
        System.out.printf("Drone %d cruzando (%s)\n",id, dir);
    }

    public synchronized void salir(int id,Direccion dir) {

        dronesCruzando--;
        System.out.printf("Drone %d salio (%s)\n", id, dir);

        if (dronesCruzando == 0) {
            decidirSiguienteDireccion();
            notifyAll();
        }
    }

    private void decidirSiguienteDireccion() {

        int norte = colaNorte.size();
        int sur   = colaSur.size();

        if (norte > 0 && sur == 0) {
            direccionActual = Direccion.NORTE;
        }
        else if (sur > 0 && norte == 0) {
            direccionActual = Direccion.SUR;
        }
        else if (norte > sur) {
            direccionActual = Direccion.NORTE;
        }
        else if (sur > norte) {
            direccionActual = Direccion.SUR;
        }
        else {
            // empate → alternar (se realiza aqui round robin)
            direccionActual = (direccionActual == Direccion.NORTE)
                    ? Direccion.SUR
                    : Direccion.NORTE;
        }
    }


}
