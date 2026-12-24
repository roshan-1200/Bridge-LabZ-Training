/**
 * Computes the profit in numbers and percentage.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */

public class ProfitLoss{
	public static void main (String[] args)
	{
		//cost price - inr 129, selling price - inr 191
		int costPrice = 129;
        int sellingPrice = 191;
        int profit = sellingPrice - costPrice;
        double profitPercentage = ((double) profit / costPrice) * 100;

        System.out.println("The Cost Price is INR " + (costPrice) + " and Selling Price is INR " + (sellingPrice) +
            "\nThe Profit is INR " + (profit) + " and the Profit Percentage is " + (profitPercentage));
	}
}