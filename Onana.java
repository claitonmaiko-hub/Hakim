import java.util.Arrays;

public class Onana {
    public static void main(String[] args) {
        String[][] students = {
                {"Alice", "Bob"},
                {"Carol", "David"}
        };
        System.out.println(students[0][1]);

        students[0][0] = "Eve";

        System.out.println(Arrays.deepToString(students));
        System.out.println(students[0][0]);
        System.out.println(students[0][1]);
        System.out.println(students[1][0]);
        System.out.println(students[1][1]);
    }
}