package Logic_building_old.mix_logic_loop;

public class _2 {

    public static void main(String[] args) {

        System.out.println("total number between 1 & 500 are divisible by 7 but not divisible by 5.");
        int count = 0;
        for(int i = 1; i <= 500 ; i++){


            if( i % 7 == 0 && i % 5 != 0){
                count++;
            }
        }
        System.out.println("total number : "+ count);
    }
}
