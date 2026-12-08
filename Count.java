import java.util.Scanner;
public class Count {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        Long n=sc.nextLong();
        n = Math.abs(n);

        int count=0;
        if(n==0){
            count=1;
        }
        else{
            while(n>0){
                n=n/10;
                count++;
            }
        }
            System.out.println("No of Digits:"+count);
    }
    
}
