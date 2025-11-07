import java.util.Scanner;
public class StudentSystem {
    public static void main(String[] args) {

    }
    public class Teacher{
        String name;
        String number;
        String branch;
//Constructor
        Teacher(String name, String number, String branch){
            //Dışarıdan gelen değeri kendi sınıf değerine atar dışarıdan gelen name this.name ile classa atanır
            this.name=name;
            this.number=number;
            this.branch=branch;

        }
        void print(){
            System.out.println(this.name);
            System.out.println(this.number);
            System.out.println(this.branch);

        }
    }
}