import java.util.Scanner;

/** 
* Computes Bonus amount for employees based on their Salary and years of service
*
*@author S. Roshan Pranao
*@since 23-12-2026
*/

public class Bonus{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Salary : ");
		int salary = sc.nextInt();
		System.out.print("Years of Service : ");
		int service = sc.nextInt();
		double bonusAmount = 0.0;
		if (service >= 5)  bonusAmount = 0.05 * salary;
		System.out.print("Bonus Amount: " + bonusAmount);
	}
}