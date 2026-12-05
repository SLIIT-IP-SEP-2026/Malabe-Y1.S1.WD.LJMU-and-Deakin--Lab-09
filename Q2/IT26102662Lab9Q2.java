import java.util.Scanner;

public class IT26102662Lab9Q2 {
	
    public static void main(String[] args) {
		
        Scanner value = new Scanner(System.in);

        double radius, area;

        System.out.print("Enter the radius of the circle: ");
        circleRadius = value.nextDouble();

        area = circleArea(circleRadius);

        System.out.println("The area of the circle with radius " + circleRadius + " is : " + area);
    }

    public static double circleArea(double radius) {
		
        double area;

        area = Math.PI * Math.pow(circleRadius, 2);

        return area;
    }
}