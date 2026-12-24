/**
 * Computes the distance in yards and miles from feet.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.*;
public class FeetToMiles{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Distance in feet = ");
		 double distanceInFeet = sc.nextDouble();

        double yards = distanceInFeet / 3;
        double miles = yards / 1760;

        System.out.println("Distance in yards is " + yards);
        System.out.println("Distance in miles is " + miles);
	}
}