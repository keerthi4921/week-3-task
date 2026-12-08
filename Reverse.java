import java.util.Scanner;
public class Reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        long reverse=0;
        while (n != 0) {
            long digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }
                System.out.println("Reverse:"+reverse);
        }
    }
    

