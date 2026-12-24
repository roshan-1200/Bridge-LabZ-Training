/**
 * Computes the area of Triangle..
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;

public class AreaTriangle{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		//Area of a Triangle is ½ * base * height
		System.out.print("Base value of Triangle: ");
		double base = sc.nextDouble();
		System.out.print("Height value of Triangle: ");
		double height = sc.nextDouble();
		double area = (0.5) * base * height;
		double cm = area * 6.45; 
		System.out.print("Area of the Triangle in cm^3: " + (cm) +"\nArea of the Triangle in inches^3: " + (area));
	}
}