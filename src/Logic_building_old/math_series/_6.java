package Logic_building_old.math_series;

import java.util.Scanner;

public class _6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        for (int i =0 ;i < n ; i++){
            System.out.print(a+ " ");
            int next = a+b;
            a=b;
            b=next;
        }
    }
}
