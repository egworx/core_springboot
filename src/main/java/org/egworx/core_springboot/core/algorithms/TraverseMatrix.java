package org.egworx.core_springboot.core.algorithms;

public class TraverseMatrix {
    public static void main(String[] args) {
        int R = 3, C = 6; 
        int a[][] = {{ 1, 2, 3, 4, 5, 6 },
                     { 7, 8, 9, 10, 11, 12 },
                     { 13, 14, 15, 16, 17, 18 }};
        
        spiralTraversal(R, C, a);
    }
    
    static void spiralTraversal(int ROWS, int COLUMNS, int a[][]) {
        int i, r = 0, c = 0; 
        // r = starting row index / ROWS = ending row index / c = starting column index / COLUMNS = ending column index

        while (r < ROWS && c < COLUMNS) {
            // Print the first row from the remaining rows
            for (i = c; i < COLUMNS; i++) {
                System.out.print(a[r][i] + " ");
            }
            r++;

            // Print the last column from the remaining columns
            for (i = r; i < ROWS; i++) {
                System.out.print(a[i][COLUMNS - 1] + " ");
            }
            COLUMNS--;

            // Print the last row from the remaining rows
            if (r < ROWS) {
                for (i = COLUMNS - 1; i >= c; i--) {
                    System.out.print(a[ROWS - 1][i] + " ");
                }
                ROWS--;
            }

            // Print the first column from the remaining columns
            if (c < COLUMNS) {
                for (i = ROWS - 1; i >= r; i--) {
                    System.out.print(a[i][c] + " ");
                }
                c++;
            }
        }
    }
}