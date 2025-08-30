import java.io.*;
import java.util.*;

 class LCMCalculator {
    
    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

   
    public static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");
        long N = scanner.nextLong();
        System.out.print("Enter M: ");
        long M = scanner.nextLong();
        scanner.close();

        long result = lcm(N, M);
        System.out.printf("LCM of %d and %d is %d.%n", N, M, result);
    }
}
