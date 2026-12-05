package Logic_building_old.math_series;

import java.util.Scanner;

public class _12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();

        long sum = 0;
        long fact = 1;

        for (int i = 1 ; i<= n; i++){
            fact *= i;
            System.out.println(fact+" ");
            sum += fact;
        }
        System.out.println("Sum of series = "+ sum);
    }
}
