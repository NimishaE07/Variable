package Day2;

import java.util.Scanner;

public class code5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double length, breadth, area;

        System.out.print("Enter length of rectangle: ");
        length = sc.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        breadth = sc.nextDouble();

        area = length * breadth;

        System.out.println("Area of Rectangle = " + area);

        sc.close();
    }
}
