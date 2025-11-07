import java.util.Scanner;

public class Minmax
{
    public static void main(String[] args) {
    int n;
    int b;
    int max=0;
    int min=0;
    Scanner input=new Scanner(System.in);
    System.out.print("How many number you want to enter? ");
    n=input.nextInt();

    for(int i=0;i<n;i++)
    {
        System.out.print("Enter a number ");
        b=input.nextInt();
        if(i==1){
            max=b;
            min=b;
        }
        else if(b>max){
        max=b;
        } else if(b<min){
            min=b;
    }
    }System.out.println(max);
    System.out.println(min);
    }




    }