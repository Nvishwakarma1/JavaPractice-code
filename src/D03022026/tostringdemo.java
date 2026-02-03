package D03022026;


public class tostringdemo {
    String name;
    int age;
    tostringdemo(String name, int age) {
        this.name = name;
        this.age = age;
    }
//    public String getName() {
//        return name;
//    }
//    public void setName(String name) {
//        this.name = name;
//    }
//    public int getAge() {
//        return age;
//    }
//    public void setAge(int age) {
//        this.age = age;
//    }
    public String toString(){
        return "name: " + this.name + "\n age: " + this.age;
    }
    public static void main(String[] args)
    {
        tostringdemo g1 = new tostringdemo("Nagesh", 21);
        System.out.println(g1.toString());
    }
}