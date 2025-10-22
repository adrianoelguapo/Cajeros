public class Cliente extends Thread {

    private String nombre;

    public Cliente(String nombre) {

        super(nombre);
        this.nombre = nombre;

    }

    @Override
    public void run() {

        System.out.println(nombre + " está realizando una transacción...");

        try {

            int tiempo = (int) (Math.random() * 3000) + 1000;
            Thread.sleep(tiempo);

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

        System.out.println(nombre + " ha terminado su transacción.");

    }

}
