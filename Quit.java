import java.util.Arrays;

public class Quit {
    public static void main(String[] args) {
        int[][] grid = {
                {9, 8, 7},
                {6, 5, 4}
        };
        // the center value
        System.out.println(grid[0][1]);
        System.out.println(grid[1][1]);
        // the corner value
        System.out.println(grid[0][0]);
        System.out.println(grid[1][0]);
        System.out.println(grid[0][2]);
        System.out.println(grid[1][2]);
        // replace 4 by 99
        grid[1][2] = 99;
        System.out.println(grid[1][2]);
        System.out.println(grid[0][0]);
        System.out.println(grid[0][1]);
        System.out.println(grid[0][2]);
        System.out.println(grid[1][0]);
        System.out.println(grid[1][1]);
        System.out.println(grid[1][2]);



    }
}