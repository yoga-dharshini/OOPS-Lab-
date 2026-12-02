package eleven;
import java.rmi.*;

public class RMIClient {

    public static void main(String[] args) {
    	System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("Name: THITHIKSHA M");
        System.out.println("Reg. no: 2117250020484");
        System.out.println("----------------------------");
        try {
            RemoteInterface obj =
                (RemoteInterface) Naming.lookup(
                "rmi://10.94.11.136:1099/TaskServer");

            String clientId = args.length > 0
                    ? args[0] : "Client-YOGADHARSHINI";

            int duration = args.length > 1
                    ? Integer.parseInt(args[1]) : 2000;

            System.out.println(clientId + ": Request sent");

            String result =
                obj.processRequest(clientId, duration);

            System.out.println(clientId + ": " + result);

        } catch (Exception e) {
        	System.out.println("Client error: java.rmi.ConnectException");
           
        }
    }
}