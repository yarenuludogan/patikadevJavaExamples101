import java.util.Scanner;

public class CinZodyagi{
    public static void main(String[] args) {

       int year;
       String cinYılı ="";
       Scanner input = new Scanner(System.in);
       System.out.print("Enter birth year:");
       year = input.nextInt();


       if(year%12 == 0){
           cinYılı = "Maymun";
       } else if(year%12 == 1){
           cinYılı = "Horoz";
       } else if(year%12 == 2){
           cinYılı = "Köpek";
       }else if(year%12 == 3){
           cinYılı = "Domuz";
       }else if(year%12 == 4){
           cinYılı = "Fare";
       }else if(year%12 == 5){
           cinYılı = "Öküz";
       }else if(year%12 == 6){
           cinYılı = "Kaplan";
       }else if(year%12 == 7){
           cinYılı = "Tavşan";
       }else if(year%12 == 8){
           cinYılı = "Ejderha";
       }else if(year%12 == 9){
           cinYılı = "Yılan";
       }else if(year%12 == 10){
           cinYılı = "At";
       }else if(year%12 == 11){
           cinYılı = "Koyun";
       }
      System.out.print(cinYılı);

    }
}