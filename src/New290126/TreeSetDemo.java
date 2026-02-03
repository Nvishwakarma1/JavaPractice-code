package New290126;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(40);
        ts.add(10);
        ts.add(30);
        ts.add(20);
        ts.add(50);

        System.out.println("TreeSet elements: " + ts);

        ts.remove(30);
        System.out.println("After removing 30: " + ts);

        System.out.println("Contains 20? " + ts.contains(20));

        System.out.println("Size of TreeSet: " + ts.size());

        System.out.println("First element: " + ts.first());
        System.out.println("Last element: " + ts.last());

        System.out.println("Higher than 20: " + ts.higher(20));
        System.out.println("Lower than 20: " + ts.lower(20));

        System.out.println("Ceiling of 25: " + ts.ceiling(25));
        System.out.println("Floor of 25: " + ts.floor(25));

        System.out.println("Poll First: " + ts.pollFirst());
        System.out.println("Poll Last: " + ts.pollLast());
        System.out.println("After polling: " + ts);

        System.out.println("Is TreeSet empty? " + ts.isEmpty());

        ts.clear();
        System.out.println("After clear(): " + ts);
    }
}

