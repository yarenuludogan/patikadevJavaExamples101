import java.util.Scanner;
import java.util.Arrays;

public class ArrayListing {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter size of array: ");
    int n = input.nextInt();
    int[]arr = new int[n];

    for(int i=0;i<n;i++){
        System.out.print("Enter array element "+(i+1)+": ");
        arr[i]=input.nextInt();
    }
    Arrays.sort(arr);
    for(int num :arr){
        System.out.print(num+" ");
    }





    }
    }