package Logic_building_old.mix_logic_loop;

import java.util.Scanner;

public class _7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int oddSum = 0, evenSum = 0;

        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 == 0) {
                evenSum += digit;
            } else {
                oddSum += digit;
            }
            n /= 10;
        }

        System.out.println("Sum of odd digits: " + oddSum);
        System.out.println("Sum of even digits: " + evenSum);
    }
}
