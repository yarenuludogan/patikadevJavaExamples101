import java.util.Scanner;
public class secondexe{
    public static void main (String [] args){
      String username, password;
      Scanner input = new Scanner(System.in);
      System.out.print("username");
      username=input.nextLine();
      System.out.print("password");
      password= input.nextLine();

      if(username.equals("patika") && password.equals("java")){
          System.out.println("logged in");
      } else {
          System.out.print("Invalid username or password");
      }

    }
}