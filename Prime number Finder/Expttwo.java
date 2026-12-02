package two;
import java.util.Scanner;
public class Expttwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String input = sc.nextLine().trim();
            String[] values = input.split("\\s+");
            if (values.length == 1) {
                int n = Integer.parseInt(values[0]);
                if (n <= 1) {
                    System.out.println(n + " is Not Prime");
                } else {
                    boolean primeN = true;
                    for (int i = 2; i <= n / 2; i++) {
                        if (n % i == 0) {
                            primeN = false;
                            break;
                        }
                    }
                    if (primeN) {
                        System.out.println(n + " is Prime");
                    } else {
                        System.out.println(n + " is Not Prime");
                    }
                }
            } else if (values.length == 2) {
                int start = Integer.parseInt(values[0]);
                int end = Integer.parseInt(values[1]);
                System.out.print("Prime numbers between " + start + " and " + end + ": ");
                for (int n = start; n <= end; n++) {
                    if (n <= 1) {
                        continue;
                    }
                    boolean primeN = true;
                    for (int i = 2; i * i <= n; i++) {
                        if (n % i == 0) {
                            primeN = false;
                            break;
                        }
                    }
                    if (primeN) {
                        System.out.print(n + " ");
                    }
                }
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }
    }
}
