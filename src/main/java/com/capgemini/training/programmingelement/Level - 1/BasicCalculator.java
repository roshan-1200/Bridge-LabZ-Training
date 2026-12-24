/**
 * Computes the basic calculation such as addition, subtraction, multiplication, division.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;

public class BasicCalculator{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Number 1: ");
		int num1 = sc.nextInt();
		System.out.print("Number 2: ");
		int num2 = sc.nextInt();
		
		int add = num1 + num2;
		
		int sub = (num1 > num2) ? num1 - num2 : num2 - num1;
		
		int mul = num1 * num2;
	
		double div = (num1 > num2) ? num1 / num2 : num2 / num1;
		System.out.print("The addition, subtraction, multiplication and division value of 2 numbers " + (num1) + " and " + (num2)+ " is " +
				(add) + " , " + (sub) + " , " + (mul) + " , and " + (div));
		
	}
}
