/**
 * Computes the convert cm to feet and inches.
 *
 * @author S. Roshan Pranao
 * @since 24-12-2026
 */
import java.util.Scanner;
public class CentimeterToFeet{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		//1 foot = 12 inches and 1 inch = 2.54 cm
		System.out.print("Height: ");
		
		int height = sc.nextInt();
	
		double inch = height/2.54;
	
        int feet = (int) (inch / 12);
        double inches = inch % 12;
		System.out.printf("Your Height in cm is " + (height) + " while in feet is " + (feet) + " and inches is " + (inches));
	}
}
