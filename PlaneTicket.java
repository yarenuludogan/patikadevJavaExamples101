import java.util.Scanner;

public class PlaneTicket {
    public static void main(String[] args) {
        int destination, age, length;
        int discountAge = 0;
        int sum;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter length in km: ");
        length = input.nextInt();

        System.out.print("Enter your age: ");
        age = input.nextInt();

        System.out.print("Enter destination type (1 = Tek Yön, 2 = Gidiş-Dönüş): ");
        destination = input.nextInt();

        sum = length / 10; // km başına 0.10 TL gibi düşünülebilir

        // Yaş indirimleri
        if (age < 12) {
            discountAge = (int)(sum * 0.5);
        } else if (age >= 12 && age < 24) {
            discountAge = (int)(sum * 0.1);
        } else if (age > 65) {
            discountAge = (int)(sum * 0.3);
        }

        // Hedefe göre fiyat hesapla
        if (destination == 1) {
            System.out.println("Bilet Fiyatı: " + (sum - discountAge));
        } else if (destination == 2) {
            int discounted = (int)((sum * 0.8) - discountAge); // gidiş-dönüş %20 indirim
            System.out.println("Bilet Fiyatı: " + discounted);
        } else {
            System.out.println("Hatalı seçim yaptınız.");
        }
    }
}
