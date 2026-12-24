/**
 * Computes the number of rounds required to complete 5 km.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class AthleteRounds{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("side1: ");
        double side1 = sc.nextDouble();
        System.out.print("side2: ");
        double side2 = sc.nextDouble();
        System.out.print("side3: ");
        double side3 = sc.nextDouble();
        double perimeter = side1 + side2 + side3;
        if(side1 <= 0 || side2 <= 0 || side3 <= 0 || side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1){
            System.out.print("Invalid triangle sides");
            return;
        }
        double rounds = 5000 / perimeter;
        System.out.print("The total number of rounds the athlete will run is " + rounds + " to complete 5 km");
    }
}