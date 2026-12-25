import java.util.Scanner;

/** 
* Prints the multiplication table of a number from 6 to 9
*
*@author S. Roshan Pranao
*@since 23-12-2026
*/

public class MultiplicationTable{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Number : ");
		int num = sc.nextInt();
		for(int i = 6; i <= 9; i++)
		{
			System.out.println(num + "*" + i + " = " + num*i);
		}				
	}
}