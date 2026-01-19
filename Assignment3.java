import java.util.Scanner;

public class Assignment3 {

    public static boolean equals(int[][] m1, int[][] m2) {
        if (m1.length != m2.length) return false;
        for (int i = 0; i < m1.length; i++) {
            if (m1[i].length != m2[i].length) return false;
        }

        // this loop will compare every element
        for (int row = 0; row < m1.length; row++) {
            for (int col = 0; col < m1[row].length; col++) {
                if (m1[row][col] != m2[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // the two multi-dimensional arrays
        int[][] m1 = new int[3][3];
        int[][] m2 = new int[3][3];

        System.out.print("Enter m1 (a 3 by 3 matrix) row by row: ");
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                m1[row][col] = input.nextInt();
            }
        }

        System.out.print("Enter m2 (a 3 by 3 matrix) row by row: ");
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                m2[row][col] = input.nextInt();
            }
        }

        if (equals(m1, m2)) {
            System.out.println("The two arrays are identical");
        } else {
            System.out.println("The two arrays are not identical");
        }

        input.close();
    }
}