public class Pascle {
    public static void main(String[] args) {
        int numRows = 5;
        printPascalTriangle(numRows);
    }

    public static void printPascalTriangle(int n) {
        for (int i = 0; i < n; i++) {
            int number = 1;  // first number in each row is always 1
            for (int j = 0; j <= i; j++) {
                System.out.print(number + " ");
                // Calculate next number using formula: number = number * (i - j) / (j + 1)
                number = number * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}
