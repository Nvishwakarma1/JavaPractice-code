package D6A6;

import java.util.HashMap;
import java.util.Map;

public class bankaccmanagement {
    public static void main(String[] args) {
        HashMap<Integer, String> accounts = new HashMap<>();
        accounts.put(110,"Ravi");
        accounts.put(310,"Shan");
        accounts.put(410,"Ram");
        System.out.println("-- Account details -- ");
        for(Map.Entry<Integer, String> entry : accounts.entrySet()){
            System.out.println("Account No: "+ entry.getKey() + " | Name: " + entry.getValue());

        }
        System.out.println("\n --- Fetch Specific acc --");
        int searchId = 310;
        System.out.println("Account Holder For " + searchId + " : "+accounts.get(searchId));
    }
}
