//NAME:YOGADHARSHINI S,REG.NO:2117250020524
package ten;

import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
    	System.out.println("----------------------------");
        System.out.println("Name: VIJAY J");
        System.out.println("Reg. no: 2117250020511");
        System.out.println("----------------------------");

        try {
            ServerSocket ss = new ServerSocket(5000);

            System.out.println("Server started...");
            System.out.println("Server: Waiting for client...");

            while (true) {
                Socket s = ss.accept();

                System.out.println("Client Connected");

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

                PrintWriter out = new PrintWriter(
                    s.getOutputStream(), true);

                String msg = in.readLine();

                System.out.println("Server: Received: " + msg);

                out.println("Welcome Client");

                in.close();
                out.close();
                s.close();

                System.out.println("Server: Connection Closed");
                System.out.println("Server: Waiting for client...");
            }

        } catch (BindException e) {
            System.out.println("Port 5000 is already in use.");

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}