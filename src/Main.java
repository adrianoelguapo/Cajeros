import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Cliente> clientesCajero1 = Arrays.asList(
                new Cliente("Cliente 1"),
                new Cliente("Cliente 2"),
                new Cliente("Cliente 3"),
                new Cliente("Cliente 4")
        );

        List<Cliente> clientesCajero2 = Arrays.asList(
                new Cliente("Cliente 5"),
                new Cliente("Cliente 6"),
                new Cliente("Cliente 7"),
                new Cliente("Cliente 8")
        );

        Cajero cajero1 = new Cajero("Cajero 1", clientesCajero1);
        Cajero cajero2 = new Cajero("Cajero 2", clientesCajero2);

        cajero1.start();
        cajero2.start();
    }
}
