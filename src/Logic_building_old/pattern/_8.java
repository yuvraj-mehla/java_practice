package Logic_building_old.pattern;

public class _8 {
    public static void main(String[] args) {
        for (int i = 1; i <= 9 ; i += 2){
            for (int j = 1; j <= i; j++) {     // inner loop: print i stars
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
