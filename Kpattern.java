public class Kpattern {
    public static void main(String[] args) {
        int k = 5; 

        for (int i = 1; i <= k; i++) {
            
            for (int j = k - i; j > 0; j--) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
