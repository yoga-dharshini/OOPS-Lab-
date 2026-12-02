//NAME:YOGADHARSHINI S,REG.NO:2117250020524//
package seven;
import java.util.InputMismatchException;
import java.util.Scanner;
public class prep1 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in); 
	try{
   				int fn=sc.nextInt();
   				int sn=sc.nextInt();
   				if (sn==0) {
   					System.out.println("Cannot divide by zero");
   				}
   				else {
				System.out.println("Result="+fn/sn);
			}
	}
			catch(InputMismatchException e) {
				System.out.println("Invalid input");
			}
				catch(ArithmeticException e){
					System.out.println("Error:Division by zero is not allowed");
			}
				
				finally {
				System.out.println("Program execution completed");
			}
   				System.out.println("----------------------------");
   		        System.out.println("Name: YOGADHARSHINI S");
   		        System.out.println("Reg. no: 2117250020524");
   		        System.out.println("----------------------------");
		}
}
	


