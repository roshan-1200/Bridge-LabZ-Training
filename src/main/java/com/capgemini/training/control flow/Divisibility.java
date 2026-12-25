import java.util.Scanner;

/** 
* Checks if a number is divisible by 5
*
*@author S. Roshan Pranao
*@since 23-12-2026
*/

public class Divisibility{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Number: ");
		int num = sc.nextInt();
		boolean status;
		if(num % 5 > 0)
		{
			status = false;
		}
		else
		{
			status = true;
		}
		System.out.print(" Is the number " + num + "divisible by 5 ? " + status);
		
	}
}