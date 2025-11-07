import java.util.Scanner;

public class Palindrome {

            public static boolean isPalindrome(String word) {
                int left = 0;
                int right = word.length() - 1;

                while (left < right) {
                    if (word.charAt(left) != word.charAt(right)) {
                        return false;
                    }
                    left++;
                    right--;
                }

                return true;
            }

            public static void main(String[] args) {

                Scanner input = new Scanner(System.in);

                System.out.print("Bir kelime giriniz: ");
                String kelime = input.nextLine();

                if (isPalindrome(kelime)) {
                    System.out.println(kelime + " → Palindromik Kelime ✔");
                } else {
                    System.out.println(kelime + " → Palindromik Kelime Değil ✘");
                }

                input.close();
            }
        }
