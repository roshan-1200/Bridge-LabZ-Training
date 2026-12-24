/**
 * Computes the average of 3 numbers.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.*;
public class Average{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Number 1 = ");
		int a = sc.nextInt();
		System.out.print("Number 2 = ");
		int b = sc.nextInt();
		System.out.print("Number 3 = ");
		int c = sc.nextInt();
		System.out.print("Average of 3 Numbers = " + ((a + b + c) / 3));
	}
}