/**
 * Converts Celsius to Fahrenheit.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class CelsiusToFahrenheit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("temperature in Celsius: ");
        double celsius = sc.nextDouble();
        double fahrenheitResult = (celsius * 9 / 5) + 32;
        System.out.print("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
    }
}