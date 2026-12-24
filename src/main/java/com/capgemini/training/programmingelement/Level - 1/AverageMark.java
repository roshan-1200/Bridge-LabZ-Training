/**
 * Computes Sam's average in PCM. 
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */

public class AverageMark{
	public static void main (String[] args)
	{
		//Sam's marks:  maths - 94, Physics - 95, Chemistry - 96
		int maths = 94;
		int physics = 95;
		int chemistry = 96;
		double average = (maths + physics + chemistry) / 3.0;
		System.out.print("Sam's average mark in PCM is " + (average));
	}
}
