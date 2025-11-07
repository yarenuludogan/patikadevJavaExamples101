import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {

        int sum =1;
        System.out.print("Enter the digit: ");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int first=0,second=1,temp;

        for(int i=0; i<n; i++) {
            temp = second;
            second = first + second;
            first = temp;
            System.out.print(first + " ");
        }

        }

    }
