/**
 * Computes distance in miles from km.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;

public class KiloToMiles{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Distance in km: "); 
		double km = sc.nextDouble();
		//1 mile = 1.6 km
		double mile = km * 1.6;
		System.out.print("The total miles is " + (mile) + " mile for the given " + (km) + " km");

		
	}
}