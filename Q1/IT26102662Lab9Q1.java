import java.util.Scanner;

public class IT26102662Lab9Q1 {
	
    public static void main(String[] args) {
		
        Scanner value = new Scanner(System.in);

        double a, b, c;
		
        double x, root1, root2;

        System.out.print("Enter value a: ");
        a = value.nextDouble();

        System.out.print("Enter value b: ");
        b = value.nextDouble();

        System.out.print("Enter value c: ");
        c = value.nextDouble();

        x = Math.pow(b, 2) - 4*a*c;

        if (x > 0) {
            System.out.println("\nRoots are Real and Different :");

            root1 = (-b + Math.sqrt(x)) / (2 * a);
            root2 = (-b - Math.sqrt(x)) / (2 * a);

            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);