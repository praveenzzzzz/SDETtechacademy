package Collections;
import java.util.*;
public class ListExample{
public static void main(String[]args)
{
 List<String> names=new ArrayList<>();
 names.add("praveen");
 names.add("kumar");
 names.add("praveen");
 System.out.println(names);
 
 System.out.println("1" +names.contains("you"));
 System.out.println("2" +names.add("hi"));
 System.out.println("3" +names.remove("Kumar"));
}
}
