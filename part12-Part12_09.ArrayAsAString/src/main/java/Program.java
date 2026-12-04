
public class Program {

    public static void main(String[] args) {
        // Test your method here
        // Test 1: 2 rows, 3 columns
        int[][] matrix1 = new int[2][3];

        matrix1[0][1] = 5;
        matrix1[1][0] = 3;
        matrix1[1][2] = 7;

        System.out.println("Test 1:");
        System.out.println(arrayAsString(matrix1));

        // Test 2: 3 rows, 4 columns
        int[][] matrix2 = {
                { 3, 2, 7, 6 },
                { 2, 4, 1, 0 },
                { 3, 2, 1, 0 }
        };

        System.out.println("\nTest 2:");
        System.out.println(arrayAsString(matrix2));

        // Test 3: One row
        int[][] matrix3 = {
                { 1, 2, 3, 4, 5 }
        };

        System.out.println("\nTest 3:");
        System.out.println(arrayAsString(matrix3));

        // Test 4: One column
        int[][] matrix4 = {
                { 1 },
                { 2 },
                { 3 }
        };

        System.out.println("\nTest 4:");
        System.out.println(arrayAsString(matrix4));

        // Test 5: Empty array
        int[][] matrix5 = {};

        System.out.println("\nTest 5:");
        System.out.println("[" + arrayAsString(matrix5) + "]");
    }

    public static String arrayAsString(int[][] array) {
        StringBuilder builder = new StringBuilder();

        for (int row = 0; row < array.length; row++) {

            for (int column = 0; column < array[row].length; column++) {
                builder.append(array[row][column]);
            }

            builder.append("\n");
        }

        return builder.toString().trim();
    }

}
