/**
 * Computes the discount for the student fee
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;

public class DiscountFee{
	public static void main (String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Student Course Fee: ");
		double fee = sc.nextDouble();
		
		System.out.print("Discount Percentage: ");
		int discountPercent = sc.nextInt();
		
		double discount = ((double)discountPercent/100.0) * fee;
		double finalFee = fee - discount;		
		System.out.print(" The discount amount is INR " + (discount) + " and final discounted fee is INR " + (finalFee));
	}
}