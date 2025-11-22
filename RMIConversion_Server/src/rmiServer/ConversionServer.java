package rmiServer;
import rmiService.ConversionImpl;
import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class ConversionServer {

    public static void main(String[] args) {
        try {
            // 1. Lancer l'annuaire RMI
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry ready on port 1099...");

            // 2. Créer l'objet de service
            IConversion obj = new ConversionImpl();

            // 3. Publier le service dans l’annuaire
            registry.rebind("ConversionService", obj);

            System.out.println("Service ConversionService is running...");

        } catch (Exception e) {
            System.out.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
