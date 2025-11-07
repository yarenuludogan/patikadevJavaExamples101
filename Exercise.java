import java.util.Scanner;
public class Exercise {
    public static void main(String[] args){
        int n1, n2, select;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        n1= input.nextInt();
        System.out.print("Enter second number: ");
        n2= input.nextInt();

        System.out.print("İşlemi seç: ");
        select= input.nextInt();

        if(select==1){
            System.out.print(n1+n2);

        }else if (select ==2){
            System.out.print(n1-n2);
        } else if(select ==3){
            System.out.print(n1*n2);
        } else if(select ==4){
            System.out.print(n1/n2);
        } else{
            System.out.print("wrong input");
        }
    }
}