public class RecursivePrime {
    public static void main(String[] args) {
        System.out.println("Prime numbers between 1 and 100:");
        for (int i = 2; i <= 100; i++) {
            if (isPrime(i, 2)) {
                System.out.print(i + " ");
            }
        }
    }

    public static boolean isPrime(int num, int d) {
        if (num < 2) return false;
        if (d > num / 2) return true;
        if (num % d == 0) return false;
        return isPrime(num, d+ 1);
    }
}
