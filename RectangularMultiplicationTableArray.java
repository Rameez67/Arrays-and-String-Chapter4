//Write a program to create a rectangular array containing a multiplication table from 1x1 up to 12x12.Output
//the table as 13 columns with the numeric values right aligned in the columns.(The first line of the output will be
// the column headings. the first column with no heading . then the number 1 to 12 for the remaining columns. 
//The first item in each of the succeeding lines is the row heading which ranges from 1 to 12).
public class RectangularMultiplicationTableArray {

    public static void main(String[] args) {
        // int rows = 5;
        // int col = 5;
        // int[][] table = new int[rows][col];
        // for (int i = 0; i < rows; i++) {
        // for (int j = 0; j < col; col++) {
        // table[i][j] = (i + 1) * (j + 1);
        // }
        // }

        // // Displaying the array

        // for (int i = 0; i < rows; i++) {
        // for (int j = 0; j < col; j++) {
        // System.out.print(table[i][j] + "\t");
        // }
        // System.out.println();
        // }

        int size = 12;
        int[][] table = new int[size + 1][size + 1];

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                table[i][j] = i * j;
            }
        }
        System.out.printf("%4s", "");
        // displaying the columns
        for (int i = 1; i <= size; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();
        for (int i = 1; i <= size; i++) {
            System.out.printf("%4d", i);
            for (int j = 1; j <= size; j++) {
                System.out.printf("%4d", table[i][j]);
            }
            System.out.println();
        }

    }
}
