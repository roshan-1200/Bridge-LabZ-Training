import java.util.Scanner;

/** 
* Checks if the first number is smallest of the 3 numbers
*
*@author S. Roshan Pranao
*@since 23-12-2026
*/

public class CheckSmallest{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Number 1: ");
		int num1 = sc.nextInt();
		System.out.print("Number 2: ");
		int num2 = sc.nextInt();
		System.out.print("Number 3: ");
		int num3 = sc.nextInt();
		System.out.print("Is the first number the smallest?");
		if(num1 < num2 && num1 < num3) System.out.print("Yes");
		else System.out.print("No");
	}
}