package eleven;
import java.rmi.*;

public interface RemoteInterface extends Remote {
    String processRequest(String clientId, int duration)
            throws RemoteException;
}