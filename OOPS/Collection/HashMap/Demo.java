package OOPS.Collection.HashMap;
import java.util.*;

public class Demo {
    public static void main(String[] args) {
        Map<Integer,String> a = new HashMap<>();

        a.put(101,"red");
        a.put(102, "violet");
        a.put(103, "yellow");
        a.put(104, "white");
        a.put(101, "blue"); // in key the value gets updated and gets printed

        System.out.println(a);
    }
}
