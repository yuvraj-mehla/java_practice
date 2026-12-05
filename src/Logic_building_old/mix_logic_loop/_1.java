package Logic_building_old.mix_logic_loop;

public class _1 {
    public static void main(String[] args) {
        System.out.println("Print all numbers between 1 and 100 whose sum of digits is even.");


        for (int i = 1; i <= 100 ; i++){
            int sum = 0;
            int num = i;

            while ( num > 0){
                int digit = num % 10;
                sum += digit;
                num = num/10;
            }

            if(sum % 2 == 0){
                System.out.print(i+ " ");
            }

        }
    }
}
