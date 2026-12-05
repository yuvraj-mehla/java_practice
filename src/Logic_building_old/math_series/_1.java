package Logic_building_old.math_series;

import java.util.Scanner;

public class _1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1 ; i <= n; i++ ){
            sum+= i;
        }
        System.out.println("Sum = "+ sum);
    }
}
