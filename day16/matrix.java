public class matrix {

    public static void main(String[] args) {

        int a[][] = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int b[][] = {
                {1, 1},
                {2, 2},
                {3, 3}
        };

        int m = a.length;        // rows of a
        int n = a[0].length;    // cols of a
        int p = b[0].length;    // cols of b

        // Result matrix
        int c[][] = new int[m][p];

        // Matrix multiplication condition
        if (n == b.length) {

            for (int i = 0; i < m; i++) {

                for (int j = 0; j < p; j++) {

                    for (int k = 0; k < n; k++) {

                        c[i][j] = c[i][j] + a[i][k] * b[k][j];
                    }
                }
            }

            // Print result matrix
            for (int i = 0; i < m; i++) {

                for (int j = 0; j < p; j++) {

                    System.out.print(c[i][j] + " ");
                }

                System.out.println();
            }

        } else {

            System.out.println("INVALID");
        }
    }
}