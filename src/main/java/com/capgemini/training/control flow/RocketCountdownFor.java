/**
 * Performs rocket countdown using for loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class RocketCountdownFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter countdown number: ");
        int counter = sc.nextInt();

        for(int i = counter; i >= 1; i--){
            System.out.println(i);
        }

        System.out.print("Rocket Launch!");
    }
}