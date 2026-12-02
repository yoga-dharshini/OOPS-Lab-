//NAME:YOGADHARSHINI S,REG.NO:2117250020524
package ten;

import java.net.*;
import java.io.*;
import java.util.Scanner;

class Client {
    public static void main(String[] args) {
    	System.out.println("----------------------------");
        System.out.println("Name: VIJAY J");
        System.out.println("Reg. no: 2117250020511");
        System.out.println("----------------------------");
        String host = "localhost";

        if (args.length > 0)
            host = args[0];

        try (Socket s = new Socket(host, 5000);
             PrintWriter out = new PrintWriter(
                 s.getOutputStream(), true);
             BufferedReader in = new BufferedReader(
                 new InputStreamReader(s.getInputStream()));
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Client: Connected Successfully");

            System.out.print("Enter message: ");
            String msg = sc.nextLine();

            out.println(msg);
            System.out.println("Client: " + msg);

            String reply = in.readLine();

            if (reply != null)
                System.out.println("Client: Reply: " + reply);

        } catch (UnknownHostException e) {
            System.out.println("Unable to connect to the server.");
        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");
        } catch (Exception e) {
            System.out.println("Connection Error.");
        }

        System.out.println("Client: Socket Closed");
    }
}