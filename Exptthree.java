
package two;
import java.util.Scanner;

public class Exptthree{
	    static int callCount;

	    static int fibonacci(int n) {
	        callCount++;

	        if (n == 0) {
	            return 0;
	        }

	        if (n == 1) {
	            return 1;
	        }

	        return fibonacci(n - 1) + fibonacci(n - 2);
	    }

	    static void generateSequence(int n) {
	        for (int i = 0; i < n; i++) {
	    
	            callCount = 0;
	            System.out.print(fibonacci(i));

	            if (i < n - 1) {
	                System.out.print(" ");
	            }
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        if (n <= 0) {
	            System.out.println("Invalid input");
	           
	            return;
	        }
	        generateSequence(n);
	       
	    }
}
