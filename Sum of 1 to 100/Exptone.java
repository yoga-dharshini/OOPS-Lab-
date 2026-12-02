package one;

import java.util.Scanner;

public class Exptone {

	public static void main(String[] args) {

		Scanner fn=new Scanner(System.in);

		System.out.print("Enter number:");

		int n=fn.nextInt();

		if (n<0) {

			System.out.println("Invalid Input!N cannot be negative.");

		}

		else {

			int sum=(n*(n+1))/2;

			System.out.println("Sum from 1 to "+ n + "is :" +sum);

		}
		

                     }

}

