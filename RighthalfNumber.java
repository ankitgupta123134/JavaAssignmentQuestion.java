public class RighthalfNumber {
    public static void main(String[] args) {
        int rows = 5;
        int num = 1;

        for (int i = 1; i <= rows; i++) {
            // Print spaces to shift pyramid to the right
            for (int j = rows; j > i; j--) {
                System.out.print("  ");  // two spaces for better alignment
            }
            // Print increasing numbers
            for (int k = 1; k <= i; k++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}
