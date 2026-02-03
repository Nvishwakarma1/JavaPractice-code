package D9A9;
import java.io.*;

public class Filecopy {
    public static void main(String[] args) throws Exception {
        FileInputStream fis = new FileInputStream("C:\\Users\\nages\\Pictures\\Camera Roll\\WIN_20251218_16_10_25_Pro.jpg");
        FileOutputStream fos = new FileOutputStream("D:\\JavaF\\Javaaaaaa\\bhushan.jpg");

        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }

        fis.close();
        fos.close();

        System.out.println(" ⬆️⬆️File copied successfully!⬆️⬆️");
    }
}