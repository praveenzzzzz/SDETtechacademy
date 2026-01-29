package Collections;
import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {

        TreeSet<String> set = new TreeSet<>();

      
        set.add("Praveen");
        set.add("Kumar");
        set.add("S");
        set.add("T");


        System.out.println(set);
        System.out.println(set.contains("Praveen"));

        set.remove("Kumar");
    }
}  