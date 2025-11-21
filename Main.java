import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        int size = 0;

        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            try {
                size = Integer.parseInt(inputScanner.nextLine());
                if (size <= 0) {
                    System.out.println("Enter a positive integer.");
                    continue;
                }
                break;
            } catch (Exception ex) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        int[][] matrix = new int[size][size];
        Random randomGen = new Random();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                matrix[row][col] = 2 * (randomGen.nextInt(10) + 1);
            }
        }

        System.out.println("\nGenerated 2D array:\n");
        drawHeader(size);
        drawMatrix(matrix, size, -1);

        int highlightNum = 0;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2–20): ");
            try {
                highlightNum = Integer.parseInt(inputScanner.nextLine());
                if (highlightNum >= 2 && highlightNum <= 20 && highlightNum % 2 == 0)
                    break;

            } catch (Exception ex) {
                System.out.println("Invalid entry. Try again.");
            }
        }

        System.out.println("\nArray with " + highlightNum + " highlighted:\n");
        drawHeader(size);
        int totalCount = drawMatrix(matrix, size, highlightNum);

        System.out.println("\nNumber " + highlightNum + " appeared " + totalCount + " time(s)");
    }

    public static void drawHeader(int size) {
        System.out.print("    ");
        for (int h = 0; h < size; h++)
            System.out.printf("%02d  ", h);
        System.out.println();

        System.out.print("    ");
        for (int h = 0; h < size; h++)
            System.out.print("+----");
        System.out.println("+");
    }

    public static int drawMatrix(int[][] matrix, int size, int highlight) {
        int freq = 0;

        for (int r = 0; r < size; r++) {
            System.out.printf("%02d  ", r);

            for (int c = 0; c < size; c++) {
                System.out.print("| ");

                if (matrix[r][c] == highlight) {
                    System.out.printf("[%d] ", matrix[r][c]);
                    freq++;
                } else {
                    System.out.printf("%2d  ", matrix[r][c]);
                }
            }

            System.out.println("|");

            System.out.print("    ");
            for (int j = 0; j < size; j++)
                System.out.print("+----");
            System.out.println("+");
        }

        return freq;
    }
}
