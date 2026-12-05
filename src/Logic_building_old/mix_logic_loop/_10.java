package Logic_building_old.mix_logic_loop;

import java.util.Scanner;

public class _10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int maxNum = 1, maxSum = 1;

        for (int i = 1; i <= n; i++) {
            int s = digitSum(i);
            if (s > maxSum) {
                maxSum = s;
                maxNum = i;
            }
        }

        System.out.println("Number with maximum digit sum: " + maxNum);
        System.out.println("Digit sum: " + maxSum);
    }
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
