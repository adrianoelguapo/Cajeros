import java.util.List;

public class Cajero extends Thread {

    private String nombre;
    private List<Cliente> clientes;

    public Cajero(String nombre, List<Cliente> clientes) {

        this.nombre = nombre;
        this.clientes = clientes;

    }

    @Override
    public void run() {

        System.out.println(nombre + " ha comenzado a atender a sus clientes.");

        for (Cliente c : clientes) {

            System.out.println(nombre + " va a atender a " + c.getName());

            c.start();

            try {

                c.join();

            } catch (InterruptedException e) {

                e.printStackTrace();

            }

            System.out.println(nombre + " ha terminado con " + c.getName());

        }

        System.out.println(nombre + " ha atendido a todos sus clientes.");

    }

}
