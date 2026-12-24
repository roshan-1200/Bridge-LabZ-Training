/**
 * Computes the discount for the student fee.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */

public class Discount{
	public static void main (String[] args)
	{
		//Given student fee - INR 125000, discount - 10%
		
		double fee = 125000.0;
		
		int discountPercent = 10;
		
		double discount = ((double)discountPercent/100.0) * fee;
		double finalFee = fee - discount;		
		System.out.print(" The discount amount is INR " + (discount) + " and final discounted fee is INR " + (finalFee));
	}
}
