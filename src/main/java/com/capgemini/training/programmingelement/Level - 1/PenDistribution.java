
/**
 * Computes the equal distribution of pen per student.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */

public class PenDistribution{
	public static void main (String[] args)
	{
		//Pens - 14, Students - 3
		int pen = 14;
		int student = 3;
		int distribution = pen / student;
		int remain = pen % student;
		System.out.print("The Pen Per Student is " + (distribution) + " and the remaining pen not distributed is " + (remain));

	}
}