import java.util.Arrays;

public class Naomi {
    public static void main(String[] args) {
        int[][] matrix = {
                {10, 20, 30},
                {40, 50, 60}
        };
        System.out.println(matrix[0][1]);
        System.out.println(matrix[1][2]);
        matrix[0][1] = 25;
        System.out.println(matrix[0][1]);
        System.out.println(matrix[0][0]);
        System.out.println(matrix[0][1]);
        System.out.println(matrix[0][2]);
        System.out.println(matrix[1][0]);
        System.out.println(matrix[1][1]);
        System.out.println(matrix[1][2]);

    }
}