package D8A8.Studentsmarksp;

import java.util.Arrays;
import java.util.List;

public class Student {
    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(30, 45, 60, 35, 80, 64, 74);

        int totalMarks = marks.stream()
                .filter(m -> m >= 40)
                .map(m -> m + 5)
                .reduce(0, Integer::sum);

        System.out.println("Total Marks of Passed Students = " + totalMarks);
    }
}
