package D6A6;
import java.util.*;

public class onlineLSM {
    public static void main(String[] args) {
        // List allows ordered data and duplicate values
        // ArrayList provides fast access using index
        List<String> coursesList = new ArrayList<>();
        coursesList.add("Java");
        coursesList.add("Python");
        coursesList.add("Spring");
        // Stores available courses in insertion order

        // Set does NOT allow duplicates
        // HashSet does NOT maintain insertion order
        Set<String> students = new HashSet<>();
        students.add("a@gmail.com");
        students.add("b@gmail.com");
        // Stores unique student email IDs

        // Maintains insertion order
        // Useful when order of insertion matters
        Set<String> recentCourses = new LinkedHashSet<>();
        recentCourses.add("Java");
        recentCourses.add("Python");
        // Tracks recently accessed courses in order

        // Queue follows FIFO, but PriorityQueue sorts elements
        // Natural ordering (alphabetical for Strings)
        Queue<String> doubts = new PriorityQueue<>();
        doubts.add("Premium Student doubt");
        doubts.add("Normal student doubt");
        // Higher priority items are served first (alphabetically here)

        // Double-ended queue
        // Can act as Stack or Queue
        Deque<String> history = new ArrayDeque<>();
        history.push("Enrolled Java");  // Push = add at front
        history.push("Enrolled Py");
        history.pop();                  // Pop = remove from front
        // Simulates recent activity history (LIFO behavior)

        // Stores key-value pairs
        // No order guaranteed
        Map<String, String> enrollment = new HashMap<>();
        enrollment.put("a@gmail.com", "Java");
        enrollment.put("b@gmail.com", "Py");
        // Maps students to enrolled courses

        // Automatically sorts keys in natural order
        Map<String, String> schedule = new TreeMap<>();
        schedule.put("2025-09-01", "Java Live");
        schedule.put("2025-09-03", "Python Live");
        // Stores class schedule sorted by date

        // Used to safely remove elements during iteration
        Iterator<String> itr = students.iterator();
        while (itr.hasNext()) {
            if (itr.next().equals("b@gmail.com")) {
                itr.remove();  // Safe removal
            }
        }

        // Allows modification of elements while iterating
        ListIterator<String> litr = coursesList.listIterator();
        while (litr.hasNext()) {
            if (litr.next().equals("Spring")) {
                litr.set("Spring Boot"); // Replaces element
            }
        }
        System.out.println("Courses: " + coursesList);
        System.out.println("Students: " + students);
        System.out.println("Enrollments: " + enrollment);
        System.out.println("Schedule: " + schedule);
    }
}
