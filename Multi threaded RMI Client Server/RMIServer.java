package eleven;
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RMIServer extends UnicastRemoteObject
        implements RemoteInterface {

    static AtomicInteger count = new AtomicInteger(0);

    public RMIServer() throws RemoteException {
        super(1100);
    }

    public String processRequest(String clientId, int duration)
            throws RemoteException {

        int request = count.incrementAndGet();

        String threadName = "Thread-" + request;

        System.out.println(threadName +
                " processing request " + request +
                " from " + clientId);

        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RemoteException("Interrupted", e);
        }

        System.out.println(threadName + " completed");

        return "Request " + request + " completed";
    }

    public static void main(String[] args) {
    	System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("Name: THITHIKSHA M");
        System.out.println("Reg. no: 2117250020484");
        System.out.println("Name: YASHMITHA K");
        System.out.println("Reg. no: 2117250020521");
        System.out.println("----------------------------");
        
        try {
            
            System.setProperty(
                "java.rmi.server.hostname", "10.94.11.7");

            Registry registry =
                LocateRegistry.createRegistry(1099);

            RMIServer server = new RMIServer();

            registry.rebind("TaskServer", server);

            System.out.println("RMI Server started...");
            System.out.println("Waiting for remote clients...");

        } catch (Exception e) {
            System.out.println("java.rmi.server.ExportException Port already in use");
        }
    }
}