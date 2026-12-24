/**
 * Computes Travel Distance and Average Speed.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class TravelDetails{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("name: ");
        String name = sc.nextLine();
        System.out.print("starting city: ");
        String fromCity = sc.nextLine();
        System.out.print("via city: ");
        String viaCity = sc.nextLine();
        System.out.print("destination city: ");
        String toCity = sc.nextLine();
        System.out.print("distance from starting city to via city in miles: ");
        double fromToVia = sc.nextDouble();
        System.out.print("distance from via city to destination in miles: ");
        double viaToFinalCity = sc.nextDouble();
        System.out.print("time taken in hours: ");
        double time = sc.nextDouble();
        double totalDistance = fromToVia + viaToFinalCity;
        System.out.print("The Total Distance travelled by " + name + " from " + 
                         fromCity + " to " + toCity + " via " + viaCity +
                         " is " + totalDistance + " km and " +
                         "the Total Time taken is " + totalTime + " minutes");
        
    }
}