package Array;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        int[][] a = new int[3][3];
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the elements");
        
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int sum = 0;
      
        for (int i = 0; i < 3; i++) {
            System.out.print(a[i][2 - i] + " ");
            sum += a[i][2 - i];
        }
        System.out.println("\nSum of secondary diagonal elements: " + sum);
        sc.close();
    }
}
