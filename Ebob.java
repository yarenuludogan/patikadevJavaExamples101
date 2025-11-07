import java.util.Scanner;

public class Ebob {
    public static void main(String[] args) {

    int n, k, sum =1;
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the first number : ");
    n = input.nextInt();

    System.out.print("Enter the second number : ");
    k = input.nextInt();

    for (int i=1;i<=n;i++){

        if(n%i==0 && k%i==0 ){
            sum =i;

        }
    }System.out.println("Ebob is "+ sum);
    }
}