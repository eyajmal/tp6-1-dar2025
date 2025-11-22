package rmiClient;
import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            // 1. Accéder à l’annuaire RMI
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // 2. Chercher le service distant
            IConversion stub = (IConversion) registry.lookup("ConversionService");

            // 3. Invocation distante
            double montant = 500;
            double resultat = stub.convertirMontant(montant);

            System.out.println("500 EUR = " + resultat + " TND");

        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
