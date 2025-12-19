package OOPS.Stream.Util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

class Demo
{
    public static void main(String[] args) {
        List<String> names = Arrays.asList("java","program","javascript","react","jdbc","spring");
        List<String> result = names.stream()
                                   .filter(name -> name.startsWith("j"))
                                   .map(String::toUpperCase)
                                   .collect(Collectors.toList());
        System.out.println(result);                           


    }
}
