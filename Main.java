
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        int size = getSize();

        int[][] arr = new int[size][size];

        generateArray(arr);

        System.out.println("\nGenerated 2D array:");
        printTable(arr, -1);

        int highlight = getHighlight();

        System.out.println("\nArray with " + highlight + " highlighted:");
        int count = printTable(arr, highlight);

        System.out.println("\nNumber " + highlight + " appeared " + count + " time(s)");
    }

    static int getSize() {
        while (true) {
            System.out.print("Enter array size (for PxP array):");

            try {
                int n = sc.nextInt();
                if (n > 0)
                    return n;
                else
                    System.out.println("Size must be greater than 0.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input.");
                sc.next();
            }
        }
    }

    static int getHighlight() {
        while (true) {
            System.out.print("Enter a number to highlight (even number 2-16):");

            try {
                int x = sc.nextInt();

                if (x >= 2 && x <= 16 && x % 2 == 0)
                    return x;

                System.out.println("Please enter an even number between 2 and 16.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input.");
                sc.next();
            }
        }
    }

    static void generateArray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = rand.nextInt(8) * 2 + 2; 
            }
        }
    }

    static int printTable(int[][] arr, int highlight) {

        int n = arr.length;
        int count = 0;

        System.out.print("    ");
        for (int j = 0; j < n; j++) {
            System.out.printf("%4s", String.format("%02d", j));
        }
        System.out.println();

        printBorder(n);

        for (int i = 0; i < n; i++) {

            System.out.printf("%02d ", i);

            for (int j = 0; j < n; j++) {

                if (highlight != -1 && arr[i][j] == highlight) {
                    System.out.printf("|[%2d]", arr[i][j]);
                    count++;
                } else {
                    System.out.printf("| %2d ", arr[i][j]);
                }
            }

            System.out.println("|");
            printBorder(n);
        }

        return count;
    }

    static void printBorder(int n) {
        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.print("+----");
        }
        System.out.println("+");
    }
}