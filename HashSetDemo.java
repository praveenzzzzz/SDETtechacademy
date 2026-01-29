
package Collections;
import java.util.HashSet;

public class HashSetDemo {

    public static void main(String[] args) {

  HashSet<String> set = new HashSet<>();

        
        set.add("Praveen");
        set.add("Kumar");
        set.add("ST");
        set.add("Praveen"); 

      
     System.out.println(set);

       
        System.out.println(set.contains("Kumar"));

        set.remove("ST");
    }
}
