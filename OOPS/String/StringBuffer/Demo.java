package OOPS.String.StringBuffer;

public class Demo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("java");
        sb.append("program");
        System.out.println(sb);

        sb.insert(1, "hello");
        System.out.println(sb);

        sb.replace(1,3, "code");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
}
