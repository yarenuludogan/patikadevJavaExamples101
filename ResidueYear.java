import java.util.Scanner;

public class ResidueYear {
    public static void main(String[] args) {
        int year;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the year: ");
        year = input.nextInt();

        if (year % 400 == 0) {
            System.out.println("It is a residue year");
        } else if (year % 100 == 0) {
            System.out.println("It is not a residue year");
        } else if (year % 4 == 0) {
            System.out.println("It is a residue year");
        } else {
            System.out.println("It is not a residue year");
        }
    }
}
