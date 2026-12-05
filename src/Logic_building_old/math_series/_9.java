package Logic_building_old.math_series;

import java.util.Scanner;

public class _9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();

        long sum = 0;

        for (int i = 1; i <= n ; i++){
            sum += (long) i*i*i;
        }
        System.out.println(sum);
    }
}
