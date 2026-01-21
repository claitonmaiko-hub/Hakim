import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // reading the size of input
        int[] scores = {1, 2, 3, 4, 5};
        scores[1] = 80; // the value of 2 is replace by 80

        System.out.println(scores[0]);
        System.out.println(Arrays.toString(scores)); // the output is 80 instead of 2
        System.out.println(scores[0]);
        System.out.println(scores[1]);
        System.out.println(scores[2]);
        System.out.println(scores[3]);
        System.out.println(scores[4]);
    }
}