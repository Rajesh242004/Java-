package Basics.String;



public class Demo2 {
    public static void main(String[] args) {
        
        String name1 = "java";
        String name2 = "program";

        System.out.println(name1+" "+name2);

        System.out.println(name1.concat(name2));

        String x="10";
        String y = "20";
        System.out.println(x+y);

        String a = "10";
        int b = 20;
        System.out.println(a+b);

        //Special Characters

        String userinput1 = "welcome to \"java\" program";
        String userinput2 = "It\'s java";

        System.out.println(userinput1);
        System.out.println(userinput2);

        //Escape sequence

        String txt1 = "hello";
        String txt2 = "world";
        System.out.println(txt1+"\n"+txt2);
        System.out.println(txt1+"\t"+txt2);

        String texts = "java\nprogram";
        String texts2 = "java\tprogram";
        String t3 = "ja\bva\tprogram";

        System.out.println(texts);
        System.out.println(texts2);
        System.out.println(t3);

        String s1 = "hello";
        String s2 = "java";


        System.out.println(s2.replace("java","world"));
        System.out.println(s1.concat(s2));

    }
}
