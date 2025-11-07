import java.util.Scanner;

public class Harmonic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        double sum =0;
        System.out.print("Enter a number: ");
        n=sc.nextInt();
        for(double i=1;i<=n;i++){

           sum+= (1/i);
        }
        System.out.println("The number is "+sum);





    }
}