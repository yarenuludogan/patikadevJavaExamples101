import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number ");
    int num = input.nextInt();
    int last=0, reverse=0;
    int tem =num;
    while(num!=0){
        last = num%10;
        reverse = reverse*10 + last;
        num = num/10;
    }
    if(tem==reverse){
        System.out.println(tem+" is a palindrom");
    } else System.out.println(tem+" is not a palindrom");


    }
    }