import java.util.Scanner;

public class PowerOfNumber {
    public static void main(String[] args) {
    int i,k,m;
    int sum =1;
    Scanner input = new Scanner(System.in);
    System.out.print("Enter an integer: ");
    m = input.nextInt();
    System.out.print("Enter an integer: ");
    k = input.nextInt();
    for(i=1;i<=k;i++){
        sum *=m;
    }
    System.out.println(sum);

    }
}