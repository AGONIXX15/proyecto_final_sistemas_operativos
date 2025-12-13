//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.lang.Thread;
public class Main {
    class Writer {

        synchronized static void write(String message) {
            System.out.println(message);
        }

    }
    public static void main(String[] args) throws InterruptedException {

        ControladorTrafico controlador = new ControladorTrafico();

        for (int i = 1; i <= 10; i++) {
            Direccion dir = (i % 2 == 0)
                    ? Direccion.NORTE
                    : Direccion.SUR;

            new Drone(i, dir, controlador).start();
        }

    }
}