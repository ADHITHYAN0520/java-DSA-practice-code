import java.util.Scanner;
import java.util.Arrays;

public class multiarray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] arr1 = new int[row][col];

        // Input
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }

        // Print matrix
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        // Print using Arrays
        System.out.println(Arrays.deepToString(arr1));
    }
}