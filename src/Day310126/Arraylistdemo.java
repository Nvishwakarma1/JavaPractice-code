package Day310126;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylistdemo {
    public static void main(String[] args) {
        ArrayList alist = new ArrayList();
        alist.add(10);
        alist.add(39);
        alist.add(43);
        alist.add(50);
        System.out.println(alist);
//        for (int i = 0; i < alist.size(); i++) {
//            System.out.println(alist.get(i));
//        }

        Iterator<String> it = alist.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
