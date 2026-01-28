package Day2;

import java.util.Scanner;

public class code4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

   
        int a, b, c;

        System.out.print("Enter three integer values: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        double x, y;
        System.out.print("Enter two double values: ");
        x = sc.nextDouble();
        y = sc.nextDouble();

        System.out.println("Integer values:");
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);

        System.out.println("Double values:");
        System.out.println("x = " + x + ", y = " + y);

        sc.close();
    }
}
