
import java.util.Scanner;

public class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        long n = sc.nextLong();

        n = Math.abs(n);
        long product = 1;

        if (n == 0) {
            product = 0;
        } else {
            while (n > 0) {
                long digit = n % 10;
                product = product * digit;
                n = n / 10;
            }
        }

        System.out.println("Product = " + product);
    }
}
