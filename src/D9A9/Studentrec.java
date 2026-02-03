package D9A9;
import java.io.*;

public class Studentrec {
    int id;
    int marks;
    String name;

    Studentrec(int id, int marks, String name) {
        this.id = id;
        this.marks = marks;
        this.name = name;
    }
}
    class RecManager {
        public static void main(String[] args) throws IOException {
            Studentrec s1 = new Studentrec(101, 85, "Amit");
            Studentrec s2 = new Studentrec(102, 92, "Priya");
            BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));
            bw.write(s1.id + "," + s1.name + "," + s1.marks);
            bw.newLine();
            bw.write(s2.id + "," + s2.name + "," + s2.marks);
            bw.newLine();
            bw.close();
            System.out.println("Records written to file.");
            System.out.println("\n--- Reading ---");
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        }
    }
