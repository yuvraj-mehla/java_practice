package Logic_building_old.mix_logic_loop;

public class _3 {
    public static void main(String[] args) {
        System.out.println("palindrome number between 1 to 500 are");
        for (int i = 1 ; i <= 500 ; i++){
            int num = i;
            int rev = 0;

            while (num > 0){
                int digit = num % 10;
                rev = rev * 10 + digit;
                num = num / 10;
            }
            if(i == rev){
                System.out.print(i+" ");
            }
        }
    }
}
