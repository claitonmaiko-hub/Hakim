import java.util.Arrays;

public class Ramson {
    public static void main(String[] args) {
        int[][][] cube = {
                {{1, 2},
                        {3, 4}
                },
                {
                        {5, 6},
                        {7, 8}
                }
        };
        System.out.println(cube[1][0][1]);
        cube[0][1][1] = 40;
        System.out.println(Arrays.deepToString(cube));
        System.out.println(cube[0][0][0]);
        System.out.println(cube[0][0][1]);
        System.out.println(cube[0][1][0]);
        System.out.println(cube[0][1][1]);
        // deepTostring is used when >= 2D
    }


}