import java.util.Scanner;

public class ReverseTriangle {
    public static void main(String[] args) {

     System.out.print("Enter the digit: ");
     Scanner sc = new Scanner(System.in);
     int n=sc.nextInt();

        for(int i=0; i<n; i++) {
            for(int j=0; j<i; j++)
                System.out.print(" ");

            for(int j=1; j<=(2*(n-i)-1); j++)
                System.out.print("*");

            System.out.println();
        }


    }
    }