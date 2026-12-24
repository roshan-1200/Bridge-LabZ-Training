/**
 * Computes the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
public class Volume{
	public static void main (String[] args)
	{
		//Volume of a Sphere is (4/3) * pi * r^3 
		double radius = 6378.0;
		
		double volume = (4.0/3.0) * 3.14 * (radius * radius * radius);
		//1 km^3 = 0.24 miles^3
		double miles = volume/ 0.24;
		System.out.print("The volume of earth in cubic kilometers is" + (volume) + " and cubic miles is " + (miles));

	}
}
