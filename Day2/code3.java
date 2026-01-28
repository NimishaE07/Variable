package Day2;


import java.util.Scanner;

	public class code3 {

	    public static void main(String[] args) {

	        int a, b;

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        a = sc.nextInt();

	        System.out.print("Enter second number: ");
	        b = sc.nextInt();

	        System.out.println("Before swapping:");
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);

	        a = a + b;
	        b = a - b;
	        a = a - b;

	        System.out.println("After swapping:");
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);

	        sc.close();
	    }
	}

