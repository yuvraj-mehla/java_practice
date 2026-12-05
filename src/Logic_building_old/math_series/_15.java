package Logic_building_old.math_series;

import java.util.Scanner;

public class _15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = sc.nextInt();

        int[] fact = new int[10];
        fact[0] = 1;
        for (int i = 1; i <= 9; i++) {
            fact[i] = fact[i -1] * i;
        }
        int temp = num;
        int sum = 0;

        while(temp > 0){
            int digit = temp % 10;
            sum += fact[digit];
            temp = temp/10;
        }
        if(sum == num ){
            System.out.println("Strong number ");
        }
        else{
            System.out.println("Not a strong number");
        }
    }
}
