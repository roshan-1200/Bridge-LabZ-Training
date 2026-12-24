/**
 * Converts weight from Pounds to Kilograms.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class PoundsToKilograms{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weight in pounds: ");
        double weight = sc.nextDouble();
        double kilograms = weight / 2.2;
        System.out.print("The weight of the person in pound is " + weight + " and in kg is " + kilograms);
    }
}