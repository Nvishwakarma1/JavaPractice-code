package D5A5;
import java.util.HashSet;
import java.util.Set;

public class EmailRegistration {
    public static void main(String[] args) {
        Set<String> emails = new HashSet<>();
        emails.add("user1@gmail.com");
        emails.add("user4r@gmail.com");
        emails.add("user321@gmail.com");
        emails.add("user1233@gmail.com");
        System.out.println("--Registered Emails");
        for (String email : emails){
            System.out.println(email);
        }
    }
}
