import java.util.Scanner;

public class PowerOf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number ");
        int b = input.nextInt();

        System.out.print("Enter a number ");
        int a = input.nextInt();
        int sum =1;

        for(int i = 1; i <= a; i++) {
             sum=sum *b;
        }
        System.out.print(sum);

    }}